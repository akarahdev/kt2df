package dev.akarah.kt2df.compiler.compiler.codegen

import dev.akarah.kt2df.compiler.codetemplate.block.Bracket
import dev.akarah.kt2df.compiler.codetemplate.block.CallFunction
import dev.akarah.kt2df.compiler.codetemplate.block.Control
import dev.akarah.kt2df.compiler.codetemplate.block.Else
import dev.akarah.kt2df.compiler.codetemplate.block.EntityAction
import dev.akarah.kt2df.compiler.codetemplate.block.EntityEvent
import dev.akarah.kt2df.compiler.codetemplate.block.Function
import dev.akarah.kt2df.compiler.codetemplate.block.GameAction
import dev.akarah.kt2df.compiler.codetemplate.block.GameEvent
import dev.akarah.kt2df.compiler.codetemplate.block.IfEntity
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
import dev.akarah.kt2df.compiler.codetemplate.block.TemplateElement
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.Args
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.BlockTag
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.BucketVariableItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.GameValueItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.LocationItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.NumberItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.ParameterItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.PotionItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.SoundItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.StringItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.TextItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VarItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VariableItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VectorItem

interface CodeBuilder {
    val TRUE get() = NumberItem("1")
    val FALSE get() = NumberItem("0")
    val NULL get() = StringItem("€kt2df.null")
    val UNIT get() = NumberItem("0")

    fun emit(block: TemplateElement)
    fun tempVar(): VariableItem
    fun localVar(name: String): VariableItem

    fun playerAction(action: String, args: Args) {
        emit(PlayerAction(action, args))
    }

    fun entityAction(action: String, args: Args) {
        emit(EntityAction(action, args))
    }

    fun gameAction(action: String, args: Args) {
        emit(GameAction(action, args))
    }

    fun ifPlayer(action: String, args: Args) {
        emit(IfPlayer(action, args))
    }

    fun ifEntity(action: String, args: Args) {
        emit(IfEntity(action, args))
    }

    fun ifGame(action: String, args: Args) {
        emit(IfGame(action, args))
    }

    fun ifVar(action: String, args: Args) {
        emit(IfVariable(action, args))
    }

    fun setVar(action: String, args: Args) {
        emit(SetVariable(action, args))
    }

    fun control(action: String, args: Args) {
        emit(Control(action, args))
    }

    fun selectObject(action: String, args: Args, subAction: String? = null) {
        emit(SelectObject(action, subAction, args))
    }

    fun callFunction(name: String, args: Args) {
        emit(CallFunction(name, args))
    }

    fun startProcess(name: String, args: Args) {
        emit(StartProcess(name, args))
    }

    fun function(name: String, params: List<ParameterItem>) {
        emit(Function(name, params))
    }

    fun process(name: String, params: List<ParameterItem>) {
        emit(Process(name, params))
    }

    fun playerEvent(event: String) {
        emit(PlayerEvent(event))
    }

    fun entityEvent(event: String) {
        emit(EntityEvent(event))
    }

    fun gameEvent(event: String) {
        emit(GameEvent(event))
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

    fun loc(x: Double, y: Double, z: Double, pitch: Double = 0.0, yaw: Double = 0.0): LocationItem {
        return LocationItem(x, y, z, pitch, yaw)
    }

    fun vec(x: Double, y: Double, z: Double): VectorItem {
        return VectorItem(x, y, z)
    }

    fun sound(sound: String, pitch: Double, volume: Double): SoundItem {
        return SoundItem(sound, pitch, volume)
    }

    fun potion(potion: String, duration: Int, amplifier: Int): PotionItem {
        return PotionItem(potion, duration, amplifier)
    }

    fun gameValue(type: String, target: String = "Default"): GameValueItem {
        return GameValueItem(type, target)
    }

    fun bucketVar(name: String, bucket: String, ns: BucketVariableItem.Namespace = BucketVariableItem.Namespace.Default): BucketVariableItem {
        return BucketVariableItem(name, bucket, ns)
    }

    fun blockTag(tag: String, option: String): BlockTag {
        return BlockTag(tag, option)
    }

    fun blockTag(tag: String, default: String, value: VarItem, slot: Int? = null): BlockTag {
        return when(value) {
            is VariableItem -> BlockTag(tag, default, value, slot)
            is StringItem -> BlockTag(tag, value.data, slot = slot)
            else -> throw UnsupportedOperationException()
        }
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

fun <T : CodeBuilder> T.ifVar(action: String, args: Args, attribute: String? = null, block: T.() -> Unit) {
    emit(IfVariable(action, args, attribute))
    emit(Bracket(Bracket.Direction.OPEN, Bracket.Kind.NORMAL))
    this.block()
    emit(Bracket(Bracket.Direction.CLOSE, Bracket.Kind.NORMAL))
}

fun <T : CodeBuilder> T.ifPlayer(action: String, args: Args, block: T.() -> Unit) {
    emit(IfPlayer(action, args))
    emit(Bracket(Bracket.Direction.OPEN, Bracket.Kind.NORMAL))
    this.block()
    emit(Bracket(Bracket.Direction.CLOSE, Bracket.Kind.NORMAL))
}

fun <T : CodeBuilder> T.ifGame(action: String, args: Args, attribute: String? = null, block: T.() -> Unit) {
    emit(IfGame(action, args, attribute))
    emit(Bracket(Bracket.Direction.OPEN, Bracket.Kind.NORMAL))
    this.block()
    emit(Bracket(Bracket.Direction.CLOSE, Bracket.Kind.NORMAL))
}

fun <T : CodeBuilder> T.elseBlock(block: T.() -> Unit) {
    emit(Else)
    emit(Bracket(Bracket.Direction.OPEN, Bracket.Kind.NORMAL))
    this.block()
    emit(Bracket(Bracket.Direction.CLOSE, Bracket.Kind.NORMAL))
}

fun <T : CodeBuilder> T.repeat(action: String, args: Args) {
    emit(Repeat(action, args))
}

fun <T : CodeBuilder> T.repeat(action: String, args: Args, block: T.() -> Unit) {
    emit(Repeat(action, args))
    emit(Bracket(Bracket.Direction.OPEN, Bracket.Kind.REPEAT))
    this.block()
    emit(Bracket(Bracket.Direction.CLOSE, Bracket.Kind.REPEAT))
}
