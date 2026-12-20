package dev.akarah.kt2df.compiler.compiler.codegen

import dev.akarah.kt2df.compiler.codetemplate.TemplateElement
import dev.akarah.kt2df.compiler.codetemplate.block.SetVariable
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.Args
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.NumberItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.StringItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VarItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VariableItem
import org.jetbrains.kotlin.backend.common.pop
import org.jetbrains.kotlin.backend.common.push
import org.jetbrains.kotlin.ir.IrElement
import org.jetbrains.kotlin.ir.declarations.IrVariable
import org.jetbrains.kotlin.ir.expressions.IrCall
import org.jetbrains.kotlin.ir.expressions.IrConst
import org.jetbrains.kotlin.ir.expressions.IrGetValue
import org.jetbrains.kotlin.ir.expressions.IrSetValue
import org.jetbrains.kotlin.ir.visitors.IrVisitorVoid
import org.jetbrains.kotlin.ir.visitors.acceptChildrenVoid

class TGBlockBuilderVisitor(
    val codeblocks: MutableList<TemplateElement> = mutableListOf(),
    val exprStack: MutableList<VarItem> = mutableListOf()
) : IrVisitorVoid() {
    override fun visitElement(element: IrElement) {
        element.acceptChildrenVoid(this)
    }

    override fun visitConst(expression: IrConst) {
        when(expression.value) {
            is Int -> exprStack.add(NumberItem(expression.value.toString()))
            is String -> exprStack.add(StringItem(expression.value.toString()))
            null -> exprStack.add(NumberItem("0"))
        }
//        when(expression.kind) {
//            IrConstKind.Boolean -> TODO()
//            IrConstKind.Byte -> TODO()
//            IrConstKind.Char -> TODO()
//            IrConstKind.Double -> TODO()
//            IrConstKind.Float -> TODO()
//            IrConstKind.Int -> TODO()
//            IrConstKind.Long -> TODO()
//            IrConstKind.Null -> TODO()
//            IrConstKind.Short -> TODO()
//            IrConstKind.String -> TODO()
//        }
    }

    override fun visitGetValue(expression: IrGetValue) {
        val name = expression.symbol.owner.name.identifier
        exprStack.push(VariableItem(name, VariableItem.Scope.LINE))
        super.visitGetValue(expression)
    }

    override fun visitVariable(declaration: IrVariable) {
        super.visitVariable(declaration)
        val name = declaration.symbol.owner.name.identifier
        val value = exprStack.pop()
        codeblocks.add(SetVariable(
            "=",
            Args.create()
                .singleton("0", VariableItem(name, VariableItem.Scope.LINE))
                .singleton("1", value)
        ))
    }

    override fun visitSetValue(expression: IrSetValue) {
        super.visitSetValue(expression)
        val name = expression.symbol.owner.name.identifier
        val value = exprStack.pop()
        codeblocks.add(SetVariable(
            "=",
            Args.create()
                .singleton("0", VariableItem(name, VariableItem.Scope.LINE))
                .singleton("1", value)
        ))
    }
}