package dev.akarah.kt2df.compiler.compiler.optimizations.analysis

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
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.ArgsSlot
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.BlockTag
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.BucketVariableItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.GameValueItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.LocationItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.NumberItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.ParameterItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.PhantomItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.PotionItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.SkippedItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.SoundItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.StringItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.TextItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VarItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VariableItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VectorItem

/**
 * An item in a block's chest. [index] is its position among the block's arguments,
 * or null for block tags, which don't take up an argument position.
 */
internal data class Argument(val index: Int?, val slot: String, val item: VarItem)

/** Text codes whose first argument is the name of a variable. */
private val VARIABLE_CODES = listOf("%var(", "%index(", "%entry(")

/**
 * Rewrites the variable names that text codes such as `%var(name)` refer to.
 *
 * A name that is itself built from a text code (`%var(%var(x))`) can't be resolved here, so only
 * the names nested in it are rewritten. The compiler never refers to line variables this way.
 */
internal fun mapTextReferences(text: String, transform: (String) -> String): String {
    if('%' !in text) return text

    val out = StringBuilder()
    var idx = 0
    while(idx < text.length) {
        val code = VARIABLE_CODES.find { text.startsWith(it, idx) }
        if(code == null) {
            out.append(text[idx++])
            continue
        }
        out.append(code)
        idx += code.length

        val end = endOfName(text, idx, stopAtComma = code != "%var(")
        val name = text.substring(idx, end)
        if('%' !in name) {
            out.append(transform(name))
            idx = end
        }
    }
    return out.toString()
}

private fun endOfName(text: String, start: Int, stopAtComma: Boolean): Int {
    var depth = 0
    for(idx in start..<text.length) {
        when(text[idx]) {
            '(' -> depth++
            ')' -> if(depth-- == 0) return idx
            ',' -> if(stopAtComma && depth == 0) return idx
        }
    }
    return text.length
}

/** Whether this name can be placed inside of a text code without changing how the code is parsed. */
internal fun String.isSafeName(): Boolean = this.none { it in "%()," }

internal fun VarItem.mapText(transform: (String) -> String): VarItem = when(this) {
    is VariableItem -> copy(data = transform(data))
    is StringItem -> copy(data = transform(data))
    is TextItem -> copy(data = transform(data))
    is NumberItem -> copy(data = transform(data))
    is BlockTag -> copy(variable = variable?.mapText(transform) as VariableItem?)
    is BucketVariableItem -> copy(name = transform(name), bucket = transform(bucket))
    is GameValueItem, is LocationItem, is ParameterItem, is PotionItem, is SoundItem, is VectorItem, is SkippedItem, is PhantomItem -> this
}

/** Rebuilds these args, passing every item through [transform]. */
internal fun Args.map(transform: (Argument) -> VarItem): Args {
    var index = 0

    fun visit(slot: String, item: VarItem): VarItem =
        transform(Argument(if(item is BlockTag) null else index++, slot, item))

    fun rebuild(args: Args): Args {
        val out = Args.create()
        for(key in args.keys()) {
            when(val slot = args.lookup(key)!!) {
                is ArgsSlot.Singleton -> out.singleton(key, visit(key, slot.value))
                is ArgsSlot.PluralListRef -> out.pluralListRef(key, visit(key, slot.value))
                is ArgsSlot.Plural -> out.plural(key, slot.values.map { visit(key, it) })
                is ArgsSlot.Choice -> out.choice(key, slot.variant, rebuild(slot.value))
            }
        }
        return out
    }

    return rebuild(this)
}

/** Rebuilds this element. Headers are left alone, since their parameters are part of the function's signature. */
internal fun TemplateElement.map(
    text: (String) -> String,
    item: (Argument) -> VarItem
): TemplateElement = when(this) {
    is Bracket, is Else -> this
    is Function, is Process, is PlayerEvent, is EntityEvent, is GameEvent -> this
    is CallFunction -> CallFunction(text(data), args.map(item))
    is StartProcess -> StartProcess(text(data), args.map(item))
    is Control -> Control(action, args.map(item))
    is EntityAction -> EntityAction(action, args.map(item))
    is GameAction -> GameAction(action, args.map(item))
    is PlayerAction -> PlayerAction(action, args.map(item))
    is IfEntity -> IfEntity(action, args.map(item))
    is IfGame -> IfGame(action, args.map(item), attribute)
    is IfPlayer -> IfPlayer(action, args.map(item))
    is IfVariable -> IfVariable(action, args.map(item), attribute)
    is Repeat -> Repeat(action, args.map(item), subAction, attribute)
    is SelectObject -> SelectObject(action, subAction, args.map(item))
    is SetVariable -> SetVariable(action, args.map(item))
}

/** The items of this block, in order. Empty for headers. */
internal fun TemplateElement.arguments(): List<Argument> {
    val out = mutableListOf<Argument>()
    this.map({ it }) { out.add(it); it.item }
    return out
}

/** Replaces line variables with other variables everywhere they appear, including inside of text codes. */
internal fun TemplateElement.replaceLineVars(variables: Map<String, VariableItem>): TemplateElement {
    val renameText = { text: String -> mapTextReferences(text) { variables[it]?.data ?: it } }

    fun rename(item: VarItem): VarItem = when(item) {
        is VariableItem if item.scope == VariableItem.Scope.LINE && item.data in variables ->
            variables.getValue(item.data)
        is BlockTag -> item.copy(variable = item.variable?.let { rename(it) as VariableItem })
        else -> item.mapText(renameText)
    }

    return this.map(renameText) { rename(it.item) }
}


/** Whether any text code in this element uses the value of the variable. */
internal fun TemplateElement.refersToInText(name: String): Boolean {
    var found = false
    val search = { text: String -> mapTextReferences(text) { if(it == name) found = true; it } }
    this.map(search) { it.item.mapText(search) }
    return found
}
