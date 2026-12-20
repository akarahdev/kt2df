package dev.akarah.kt2df.compiler.compiler.codegen

import dev.akarah.kt2df.compiler.codetemplate.block.CallFunction
import dev.akarah.kt2df.compiler.codetemplate.block.SetVariable
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.Args
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.NumberItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.StringItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VarItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VariableItem
import dev.akarah.kt2df.compiler.compiler.codegen.intrinsics.CallIntrinsicProvider
import org.jetbrains.kotlin.ir.IrElement
import org.jetbrains.kotlin.ir.declarations.IrVariable
import org.jetbrains.kotlin.ir.expressions.IrBlockBody
import org.jetbrains.kotlin.ir.expressions.IrCall
import org.jetbrains.kotlin.ir.expressions.IrConst
import org.jetbrains.kotlin.ir.expressions.IrGetValue
import org.jetbrains.kotlin.ir.expressions.IrReturn
import org.jetbrains.kotlin.ir.expressions.IrSetValue
import org.jetbrains.kotlin.ir.util.kotlinFqName
import org.jetbrains.kotlin.ir.util.render
import org.jetbrains.kotlin.ir.visitors.IrVisitor
import kotlin.math.exp

class TGExprCodegen : IrVisitor<VarItem, CodegenCtx>() {
    override fun visitElement(
        element: IrElement,
        data: CodegenCtx
    ): VarItem {
        TODO("Unsupported element ${element.render()}")
    }

    override fun visitConst(expression: IrConst, data: CodegenCtx): VarItem = when(expression.value) {
        is Int, is Float, is Long, is Double -> NumberItem(expression.value.toString())
        is Unit -> NumberItem("0")
        is String -> StringItem(expression.value.toString())
        null -> NumberItem("0")
        else -> TODO("Unsupported element ${expression.value} ${expression.value!!::class} ${expression.kind}")
    }

    override fun visitGetValue(expression: IrGetValue, data: CodegenCtx): VarItem {
        return VariableItem(expression.symbol.owner.name.identifier, VariableItem.Scope.LINE)
    }

    override fun visitSetValue(expression: IrSetValue, data: CodegenCtx): VarItem {
        val value = expression.value.accept(this, data)
        val variable = data.localVar(expression.symbol.owner.name.identifier)
        data.blocks.add(SetVariable(
            "=",
            Args.create()
                .singleton("0", variable)
                .singleton("1", value)
        ))
        return variable
    }

    override fun visitVariable(declaration: IrVariable, data: CodegenCtx): VarItem {
        if(declaration.initializer != null) {
            val value = declaration.initializer!!.accept(this, data)
            val variable = data.localVar(declaration.symbol.owner.name.identifier)
            data.blocks.add(SetVariable(
                "=",
                Args.create()
                    .singleton("0", variable)
                    .singleton("1", value)
            ))
            return variable
        }
        return NumberItem("0")
    }

    override fun visitBlockBody(body: IrBlockBody, data: CodegenCtx): VarItem {
        body.statements.forEach { it.accept(this, data) }
        return NumberItem("0")
    }

    override fun visitReturn(expression: IrReturn, data: CodegenCtx): VarItem {
        data.blocks.add(SetVariable(
            "=",
            Args.create()
                .singleton("0", data.returnVar())
                .singleton("1", expression.value.accept(this, data))
        ))
        return data.returnVar()
    }

    override fun visitCall(expression: IrCall, data: CodegenCtx): VarItem {
        val params = expression.arguments.mapNotNull { x -> x?.accept(this, data) }
        val retVar = data.tempVar()

        for(provider in CallIntrinsicProvider.providers()) {
            val result = provider.map(expression, data, params, retVar)
            if(result != null) {
                return result
            }
        }

        val owner = expression.symbol.owner
        val ret = data.tempVar()

        data.emit(CallFunction(
            owner.kotlinFqName.asString(),
            Args.create()
                .singleton("return", ret)
        ))

        return ret
    }
}