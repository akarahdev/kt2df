package dev.akarah.kt2df.compiler.compiler.codegen.intrinsics

import dev.akarah.kt2df.compiler.codetemplate.block.Bracket
import dev.akarah.kt2df.compiler.codetemplate.block.CallFunction
import dev.akarah.kt2df.compiler.codetemplate.block.Control
import dev.akarah.kt2df.compiler.codetemplate.block.Else
import dev.akarah.kt2df.compiler.codetemplate.block.EntityAction
import dev.akarah.kt2df.compiler.codetemplate.block.EntityEvent
import dev.akarah.kt2df.compiler.codetemplate.block.Function
import dev.akarah.kt2df.compiler.codetemplate.block.GameAction
import dev.akarah.kt2df.compiler.codetemplate.block.GameEvent
import dev.akarah.kt2df.compiler.codetemplate.block.IfGame
import dev.akarah.kt2df.compiler.codetemplate.block.IfPlayer
import dev.akarah.kt2df.compiler.codetemplate.block.IfVariable
import dev.akarah.kt2df.compiler.codetemplate.block.PlayerAction
import dev.akarah.kt2df.compiler.codetemplate.block.PlayerEvent
import dev.akarah.kt2df.compiler.codetemplate.block.Process
import dev.akarah.kt2df.compiler.codetemplate.block.Repeat
import dev.akarah.kt2df.compiler.codetemplate.block.SelectObject
import dev.akarah.kt2df.compiler.codetemplate.block.SetVariable
import dev.akarah.kt2df.compiler.codetemplate.block.StartProcess
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.Args
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.BlockTag
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.NumberItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.ParameterItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.StringItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.TextItem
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

    fun entityAction(action: String, args: Args) {
        data.emit(EntityAction(action, args))
    }

    fun gameAction(action: String, args: Args) {
        data.emit(GameAction(action, args))
    }

    fun setVar(action: String, args: Args) {
        data.emit(SetVariable(action, args))
    }

    fun control(action: String, args: Args) {
        data.emit(Control(action, args))
    }

    fun selectObject(action: String, args: Args, subAction: String? = null) {
        data.emit(SelectObject(action, subAction, args))
    }

    fun callFunction(name: String, args: Args) {
        data.emit(CallFunction(name, args))
    }

    fun startProcess(name: String, args: Args) {
        data.emit(StartProcess(name, args))
    }

    fun function(name: String, params: List<ParameterItem>) {
        data.emit(Function(name, params))
    }

    fun process(name: String, params: List<ParameterItem>) {
        data.emit(Process(name, params))
    }

    fun playerEvent(event: String) {
        data.emit(PlayerEvent(event))
    }

    fun entityEvent(event: String) {
        data.emit(EntityEvent(event))
    }

    fun gameEvent(event: String) {
        data.emit(GameEvent(event))
    }

    fun ifVar(action: String, args: Args, attribute: String? = null, block: IntrinsicCtx.() -> Unit) {
        data.emit(IfVariable(action, args, attribute))
        bracketed(Bracket.Kind.NORMAL, block)
    }

    fun ifPlayer(action: String, args: Args, block: IntrinsicCtx.() -> Unit) {
        data.emit(IfPlayer(action, args))
        bracketed(Bracket.Kind.NORMAL, block)
    }

    fun ifGame(action: String, args: Args, attribute: String? = null, block: IntrinsicCtx.() -> Unit) {
        data.emit(IfGame(action, args, attribute))
        bracketed(Bracket.Kind.NORMAL, block)
    }

    /** Must directly follow the closing bracket of an if block. */
    fun elseBlock(block: IntrinsicCtx.() -> Unit) {
        data.emit(Else)
        bracketed(Bracket.Kind.NORMAL, block)
    }

    fun repeat(action: String, args: Args, block: IntrinsicCtx.() -> Unit) {
        data.emit(Repeat(action, args))
        bracketed(Bracket.Kind.REPEAT, block)
    }

    private fun bracketed(kind: Bracket.Kind, block: IntrinsicCtx.() -> Unit) {
        data.emit(Bracket(Bracket.Direction.OPEN, kind))
        this.block()
        data.emit(Bracket(Bracket.Direction.CLOSE, kind))
    }

    fun num(value: Int): NumberItem {
        return NumberItem(value.toString())
    }

    fun num(value: String): NumberItem {
        return NumberItem(value)
    }

    fun str(value: String): StringItem {
        return StringItem(value)
    }

    fun text(value: String): TextItem {
        return TextItem(value)
    }

    fun blockTag(tag: String, option: String): BlockTag {
        return BlockTag(tag, option)
    }

    fun tempVar(): VariableItem {
        return data.tempVar()
    }

    fun localVar(name: String): VariableItem {
        return data.localVar(name)
    }

    fun lineVar(name: String): VariableItem {
        return VariableItem(name, VariableItem.Scope.LINE)
    }

    fun gameVar(name: String): VariableItem {
        return VariableItem(name, VariableItem.Scope.GAME)
    }

    fun savedVar(name: String): VariableItem {
        return VariableItem(name, VariableItem.Scope.SAVED)
    }
}