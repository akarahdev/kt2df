package dev.akarah.kt2df.compiler.extension

import org.jetbrains.kotlin.backend.common.IrElementTransformerVoidWithContext
import org.jetbrains.kotlin.backend.common.descriptors.synthesizedName
import org.jetbrains.kotlin.backend.common.extensions.IrPluginContext
import org.jetbrains.kotlin.backend.common.ir.moveBodyTo
import org.jetbrains.kotlin.backend.common.lower.DeclarationIrBuilder
import org.jetbrains.kotlin.descriptors.Modality
import org.jetbrains.kotlin.ir.builders.declarations.addConstructor
import org.jetbrains.kotlin.ir.builders.declarations.addFunction
import org.jetbrains.kotlin.ir.builders.declarations.addValueParameter
import org.jetbrains.kotlin.ir.builders.declarations.buildClass
import org.jetbrains.kotlin.ir.builders.irCall
import org.jetbrains.kotlin.ir.builders.irDelegatingConstructorCall
import org.jetbrains.kotlin.ir.declarations.IrClass
import org.jetbrains.kotlin.ir.declarations.IrFactory
import org.jetbrains.kotlin.ir.declarations.IrFile
import org.jetbrains.kotlin.ir.declarations.createBlockBody
import org.jetbrains.kotlin.ir.expressions.IrExpression
import org.jetbrains.kotlin.ir.expressions.IrFunctionExpression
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
import org.jetbrains.kotlin.ir.visitors.transformChildrenVoid
import kotlin.math.exp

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

        // actual class itself, we represent closures with these
        val clazz = factory.buildClass {
            name = expression.hashCode().toString().synthesizedName
        }
        clazz.parent = currentFile
        clazz.superTypes = listOf(context.irBuiltIns.anyType, expression.type)
        clazz.createThisReceiverParameter()
        clazz.addFakeOverrides(IrTypeSystemContextImpl(context.irBuiltIns))

        // primary constructor, so it can actually be Constructed
        val ctor = clazz.addConstructor {
            isPrimary = true
        }
        val ctorBuilder = DeclarationIrBuilder(context, ctor.symbol)
        ctor.body = context.irFactory.createBlockBody(ctor.startOffset, ctor.endOffset, listOf(
            ctorBuilder.irDelegatingConstructorCall(context.irBuiltIns.anyClass.owner.constructors.single()),
            IrInstanceInitializerCallImpl(ctor.startOffset, ctor.endOffset, clazz.symbol, context.irBuiltIns.unitType)
        ))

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

        // construction done!
        newClasses.add(clazz)

        // we call the constructor to create our lambda object
        // since the ctor creates the object
        // really stupid comment but idk how else to note
        return DeclarationIrBuilder(context, currentScope!!.scope.scopeOwnerSymbol)
            .irCall(ctor.symbol)
    }
}