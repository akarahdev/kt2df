package dev.akarah.kt2df.compiler.compiler.codegen

import dev.akarah.kt2df.compiler.codetemplate.block.SetVariable
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.Args
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.NumberItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VarItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VariableItem
import org.jetbrains.kotlin.ir.IrElement
import org.jetbrains.kotlin.ir.declarations.IrVariable
import org.jetbrains.kotlin.ir.expressions.IrBlockBody
import org.jetbrains.kotlin.ir.expressions.IrConst
import org.jetbrains.kotlin.ir.expressions.IrGetValue
import org.jetbrains.kotlin.ir.expressions.IrSetValue
import org.jetbrains.kotlin.ir.visitors.IrVisitor

class TGExprCodegen : IrVisitor<VarItem, CodegenCtx>() {
    override fun visitElement(
        element: IrElement,
        data: CodegenCtx
    ): VarItem {
        throw UnsupportedOperationException("Unsupported element $element")
    }

    override fun visitConst(expression: IrConst, data: CodegenCtx): VarItem = when(expression.value) {
        is Int -> NumberItem(expression.value.toString())
        null -> NumberItem("0")
        else -> throw UnsupportedOperationException("Unsupported element $expression")
    }

    override fun visitGetValue(expression: IrGetValue, data: CodegenCtx): VarItem {
        return VariableItem(expression.symbol.owner.name.identifier, VariableItem.Scope.LINE)
    }

    override fun visitSetValue(expression: IrSetValue, data: CodegenCtx): VarItem {
        val value = expression.value.accept(this, data)
        val variable = VariableItem(expression.symbol.owner.name.identifier, VariableItem.Scope.LINE)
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
            val variable = VariableItem(declaration.symbol.owner.name.identifier, VariableItem.Scope.LINE)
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
}