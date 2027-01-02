package dev.akarah.kt2df.compiler.extension

import org.jetbrains.kotlin.backend.common.IrElementTransformerVoidWithContext
import org.jetbrains.kotlin.backend.common.descriptors.synthesizedName
import org.jetbrains.kotlin.backend.common.extensions.IrPluginContext
import org.jetbrains.kotlin.backend.common.ir.moveBodyTo
import org.jetbrains.kotlin.backend.common.lower.DeclarationIrBuilder
import org.jetbrains.kotlin.descriptors.Modality
import org.jetbrains.kotlin.ir.IrElement
import org.jetbrains.kotlin.ir.builders.declarations.addConstructor
import org.jetbrains.kotlin.ir.builders.declarations.addField
import org.jetbrains.kotlin.ir.builders.declarations.addFunction
import org.jetbrains.kotlin.ir.builders.declarations.addValueParameter
import org.jetbrains.kotlin.ir.builders.declarations.buildClass
import org.jetbrains.kotlin.ir.builders.irCall
import org.jetbrains.kotlin.ir.builders.irDelegatingConstructorCall
import org.jetbrains.kotlin.ir.builders.irGet
import org.jetbrains.kotlin.ir.builders.irSetField
import org.jetbrains.kotlin.ir.declarations.IrClass
import org.jetbrains.kotlin.ir.declarations.IrConstructor
import org.jetbrains.kotlin.ir.declarations.IrFactory
import org.jetbrains.kotlin.ir.declarations.IrField
import org.jetbrains.kotlin.ir.declarations.IrFile
import org.jetbrains.kotlin.ir.declarations.IrFunction
import org.jetbrains.kotlin.ir.declarations.IrSimpleFunction
import org.jetbrains.kotlin.ir.declarations.IrValueDeclaration
import org.jetbrains.kotlin.ir.declarations.IrValueParameter
import org.jetbrains.kotlin.ir.declarations.IrVariable
import org.jetbrains.kotlin.ir.declarations.createBlockBody
import org.jetbrains.kotlin.ir.expressions.IrExpression
import org.jetbrains.kotlin.ir.expressions.IrFunctionExpression
import org.jetbrains.kotlin.ir.expressions.IrGetValue
import org.jetbrains.kotlin.ir.expressions.impl.IrGetFieldImpl
import org.jetbrains.kotlin.ir.expressions.impl.IrGetValueImpl
import org.jetbrains.kotlin.ir.expressions.impl.IrInstanceInitializerCallImpl
import org.jetbrains.kotlin.ir.types.IrTypeSystemContextImpl
import org.jetbrains.kotlin.ir.types.classOrFail
import org.jetbrains.kotlin.ir.util.addChild
import org.jetbrains.kotlin.ir.util.addFakeOverrides
import org.jetbrains.kotlin.ir.util.constructors
import org.jetbrains.kotlin.ir.util.createDispatchReceiverParameterWithClassParent
import org.jetbrains.kotlin.ir.util.createThisReceiverParameter
import org.jetbrains.kotlin.ir.util.functions
import org.jetbrains.kotlin.ir.visitors.IrElementTransformerVoid
import org.jetbrains.kotlin.ir.visitors.IrVisitorVoid
import org.jetbrains.kotlin.ir.visitors.acceptChildrenVoid
import org.jetbrains.kotlin.ir.visitors.transformChildrenVoid
import org.jetbrains.kotlin.name.Name
import kotlin.apply

class ClosureLowering(
    val context: IrPluginContext,
    val factory: IrFactory = context.irFactory
) : IrElementTransformerVoidWithContext() {
    val newClasses: MutableList<IrClass> = mutableListOf()

    override fun visitFileNew(declaration: IrFile): IrFile {
        newClasses.clear()

        currentFile.transformChildrenVoid(this)

        for(clazz in newClasses) {
            currentFile.addChild(clazz)
        }

        return currentFile
    }

    internal data class InlineLambdaClass(
        val clazz: IrClass,
        val captures: CaptureDiscovery,
        val ctor: IrConstructor,
        val invoke: IrSimpleFunction
    ) {
        companion object {
            fun createFrom(expression: IrFunctionExpression, context: IrPluginContext, currentFile: IrFile): InlineLambdaClass {
                val captureDiscovery = CaptureDiscovery()
                expression.acceptChildrenVoid(captureDiscovery)
                val captures = captureDiscovery.captures()

                val clazz = context.irFactory.buildClass {
                    name = expression.hashCode().toString().synthesizedName
                }
                clazz.parent = currentFile
                clazz.superTypes = listOf(context.irBuiltIns.anyType, expression.type)
                clazz.createThisReceiverParameter()

                val captureFields = buildCaptureFields(clazz, captureDiscovery)
                val ctor = buildConstructor(context, clazz, captureDiscovery, captureFields)
                val invokeFunction = buildInvokeFunction(expression, clazz, captureDiscovery, captureFields)

                clazz.addFakeOverrides(IrTypeSystemContextImpl(context.irBuiltIns))

                return InlineLambdaClass(
                    clazz,
                    captureDiscovery,
                    ctor,
                    invokeFunction
                )
            }

            private fun captureName(index: Int, capture: IrValueDeclaration): Name =
                Name.identifier("captured${index}_${capture.name.asString()}")

            fun buildCaptureFields(clazz: IrClass, captures: CaptureDiscovery): List<IrField> {
                val captureFields = mutableListOf<IrField>()
                for([index, capture] in captures.captures().withIndex()) {
                    captureFields.add(clazz.addField(
                        captureName(index, capture),
                        capture.type
                    ))
                }
                return captureFields
            }

            fun buildConstructor(
                context: IrPluginContext,
                clazz: IrClass,
                captures: CaptureDiscovery,
                captureFields: List<IrField>
            ): IrConstructor {
                val ctor = clazz.addConstructor {
                    isPrimary = true
                }

                val ctorParams = mutableListOf<IrValueParameter>()
                for([index, capture] in captures.captures().withIndex()) {
                    ctorParams.add(ctor.addValueParameter(
                        captureName(index, capture),
                        capture.type
                    ))
                }

                val ctorBuilder = DeclarationIrBuilder(context, ctor.symbol)

                val instructions = mutableListOf(
                    ctorBuilder.irDelegatingConstructorCall(context.irBuiltIns.anyClass.owner.constructors.single()),
                    IrInstanceInitializerCallImpl(ctor.startOffset, ctor.endOffset, clazz.symbol, context.irBuiltIns.unitType)
                )

                for([field, param] in captureFields.zip(ctorParams)) {
                    instructions.add(
                        ctorBuilder.irSetField(
                            ctorBuilder.irGet(clazz.thisReceiver!!),
                            field,
                            ctorBuilder.irGet(param)
                        )
                    )
                }

                ctor.body = context.irFactory.createBlockBody(ctor.startOffset, ctor.endOffset, instructions)

                return ctor
            }

            fun buildInvokeFunction(expression: IrFunctionExpression, clazz: IrClass, captures: CaptureDiscovery, captureFields: List<IrField>): IrSimpleFunction {
                val backingInvokeFunction = expression.type.classOrFail.owner.functions
                    .find { it.name.asString() == "invoke" }!!

                val realInvokeFunction = clazz.addFunction {
                    name = backingInvokeFunction.name
                    returnType = expression.function.returnType
                    modality = Modality.FINAL
                    isOperator = true
                }
                realInvokeFunction.overriddenSymbols = listOf(backingInvokeFunction.symbol)
                realInvokeFunction.parameters = listOf(realInvokeFunction.createDispatchReceiverParameterWithClassParent())

                val parameters = expression.function.parameters.associateWith { realInvokeFunction.addValueParameter(it.name, it.type) }
                realInvokeFunction.body = expression.function.moveBodyTo(realInvokeFunction, parameters)

                val application = CaptureApplication(
                    IrGetValueImpl(
                        expression.startOffset,
                        expression.endOffset,
                        realInvokeFunction.dispatchReceiverParameter!!.symbol
                    ),
                    captures.captures().zip(captureFields).toMap()
                )
                realInvokeFunction.body?.transformChildrenVoid(application)

                return realInvokeFunction
            }
        }
    }

    override fun visitFunctionExpression(expression: IrFunctionExpression): IrExpression {
        expression.transformChildrenVoid(this)

        (val clazz, val captures, val ctor) = InlineLambdaClass.createFrom(expression, context, currentFile)
        newClasses.add(clazz)

        return DeclarationIrBuilder(context, currentScope!!.scope.scopeOwnerSymbol).run {
            irCall(ctor.symbol)
                .apply {
                    for([idx, capture] in captures.captures().withIndex()) {
                        arguments[idx] = irGet(capture)
                    }
                }
        }
    }

    internal class CaptureDiscovery(
        val used: MutableSet<IrValueDeclaration> = mutableSetOf(),
        val declared: MutableSet<IrValueDeclaration> = mutableSetOf(),
    ) : IrVisitorVoid() {
        override fun visitElement(element: IrElement) {
            element.acceptChildrenVoid(this)
        }

        override fun visitFunction(declaration: IrFunction) {
            declared.addAll(declaration.parameters)
            super.visitFunction(declaration)
        }

        override fun visitVariable(declaration: IrVariable) {
            declared.add(declaration)
            declaration.acceptChildrenVoid(this)
        }

        override fun visitGetValue(expression: IrGetValue) {
            used.add(expression.symbol.owner)
            expression.acceptChildrenVoid(this)
        }

        fun captures(): Set<IrValueDeclaration> {
            return used - declared
        }
    }

    internal class CaptureApplication(
        val self: IrExpression,
        val fields: Map<IrValueDeclaration, IrField>
    ) : IrElementTransformerVoid() {
        override fun visitElement(element: IrElement): IrElement {
            element.transformChildrenVoid(this)
            return element
        }

        override fun visitGetValue(expression: IrGetValue): IrExpression {
            if(fields.containsKey(expression.symbol.owner)) {
                val mapping = fields[expression.symbol.owner]!!
                return IrGetFieldImpl(
                    expression.startOffset, expression.endOffset,
                    mapping.symbol,
                    mapping.type,
                    self
                )
            }
            return super.visitGetValue(expression)
        }
    }
}