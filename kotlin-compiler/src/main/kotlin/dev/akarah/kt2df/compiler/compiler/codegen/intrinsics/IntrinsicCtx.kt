package dev.akarah.kt2df.compiler.compiler.codegen.intrinsics

import dev.akarah.kt2df.compiler.codetemplate.block.Bracket
import dev.akarah.kt2df.compiler.codetemplate.block.IfVariable
import dev.akarah.kt2df.compiler.codetemplate.block.PlayerAction
import dev.akarah.kt2df.compiler.codetemplate.block.SetVariable
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.Args
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.NumberItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VarItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VariableItem
import dev.akarah.kt2df.compiler.compiler.codegen.CodegenCtx
import org.jetbrains.kotlin.ir.expressions.IrCall

data class IntrinsicCtx(
    val expression: IrCall,
    val data: CodegenCtx,
    val params: List<VarItem>,
    val returnIn: VariableItem
) {
    val TRUE = NumberItem("1")
    val FALSE = NumberItem("0")

    fun playerAction(action: String, args: Args) {
        data.emit(PlayerAction(action, args))
    }

    fun setVar(action: String, args: Args) {
        data.emit(SetVariable(action, args))
    }

    fun ifVar(action: String, args: Args, attribute: String? = null, block: IntrinsicCtx.() -> Unit) {
        data.emit(IfVariable(action, args, attribute))
        data.emit(Bracket(Bracket.Direction.OPEN, Bracket.Kind.NORMAL))
        this.block()
        data.emit(Bracket(Bracket.Direction.CLOSE, Bracket.Kind.NORMAL))
    }

    fun num(value: Int): NumberItem {
        return NumberItem(value.toString())
    }

    fun num(value: String): NumberItem {
        return NumberItem(value)
    }

    fun tempVar(): VariableItem {
        return data.tempVar()
    }

    fun localVar(name: String): VariableItem {
        return data.localVar(name)
    }
}