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
import org.jetbrains.kotlin.ir.declarations.IrFactory
import org.jetbrains.kotlin.ir.declarations.IrField
import org.jetbrains.kotlin.ir.declarations.IrFile
import org.jetbrains.kotlin.ir.declarations.IrFunction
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
import org.jetbrains.kotlin.ir.types.IrType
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

    override fun visitFunctionExpression(expression: IrFunctionExpression): IrExpression {
        expression.transformChildrenVoid(this)

        val captureDiscovery = CaptureDiscovery()
        expression.acceptChildrenVoid(captureDiscovery)
        val captures = captureDiscovery.captures()

        // actual class itself, we represent closures with these
        val clazz = factory.buildClass {
            name = expression.hashCode().toString().synthesizedName
        }
        clazz.parent = currentFile
        clazz.superTypes = listOf(context.irBuiltIns.anyType, expression.type)
        clazz.createThisReceiverParameter()

        val captureFields = mutableListOf<IrField>()
        for(capture in captures) {
            captureFields.add(clazz.addField(
                capture.name,
                capture.type
            ))
        }

        // primary constructor, so it can actually be Constructed
        val ctor = clazz.addConstructor {
            isPrimary = true
        }

        val ctorParams = mutableListOf<IrValueParameter>()
        for(capture in captures) {
            ctorParams.add(ctor.addValueParameter(
                capture.name,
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

        // now we create the invoke function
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
            captures.zip(captureFields).toMap()
        )
        realInvokeFunction.body?.transformChildrenVoid(application)

        // construction done!
        clazz.addFakeOverrides(IrTypeSystemContextImpl(context.irBuiltIns))
        newClasses.add(clazz)

        // we call the constructor to create our lambda object
        // since the ctor creates the object
        // really stupid comment but idk how else to note

        return DeclarationIrBuilder(context, currentScope!!.scope.scopeOwnerSymbol).run {
            irCall(ctor.symbol)
                .apply {
                    for([idx, capture] in captures.withIndex()) {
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