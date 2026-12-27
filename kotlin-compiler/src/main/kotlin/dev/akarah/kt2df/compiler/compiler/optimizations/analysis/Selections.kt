package dev.akarah.kt2df.compiler.compiler.optimizations.analysis

import dev.akarah.kt2df.compiler.codetemplate.CodeData
import dev.akarah.kt2df.compiler.codetemplate.block.CallFunction
import dev.akarah.kt2df.compiler.codetemplate.block.EntityAction
import dev.akarah.kt2df.compiler.codetemplate.block.Function
import dev.akarah.kt2df.compiler.codetemplate.block.PlayerAction
import dev.akarah.kt2df.compiler.codetemplate.block.PlayerEvent
import dev.akarah.kt2df.compiler.codetemplate.block.SelectObject
import dev.akarah.kt2df.compiler.codetemplate.block.SetVariable
import dev.akarah.kt2df.compiler.codetemplate.block.TemplateElement
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.GameValueItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VarItem

/** Whether this does nothing while the selection is empty. Everything else runs like it always does. */
internal fun TemplateElement.needsTarget(): Boolean =
    this is SetVariable || this is PlayerAction || this is EntityAction

/**
 * Works out where the selection could be empty, such as when the selected player is offline. Functions share
 * their selection with their caller, so this looks at the whole program.
 */
internal class Selections(templates: List<CodeData>, private val effects: Effects) {
    private class Template(val name: String?, val flow: ControlFlow) {
        /** What could be selected before each element. */
        var states = IntArray(0)
    }

    /** What could be selected after a call, which includes [INHERITED] if it could be the same as before. */
    private val results = mutableMapOf<String, Int>()

    /** What could be selected when a function is called. */
    private val entries = mutableMapOf<String, Int>()

    private val names: Set<String> = templates.mapNotNullTo(mutableSetOf()) { (it.blocks.firstOrNull() as? Function)?.data }

    init {
        val all = templates.mapNotNull { data ->
            ControlFlow.of(data.blocks)?.let { Template((data.blocks.firstOrNull() as? Function)?.data, it) }
        }
        if(templates.any { data -> data.blocks.any { it is SelectObject } }) {
            do {
                var changed = false
                for(template in all) {
                    template.states = statesOf(template.flow, INHERITED)
                    if(template.name == null) continue
                    val result = results[template.name] ?: 0
                    val next = result or template.states[template.flow.end]
                    if(next != result) {
                        results[template.name] = next
                        changed = true
                    }
                }
            } while(changed)

            do {
                var changed = false
                for(template in all) {
                    for([idx, element] in template.flow.blocks.withIndex()) {
                        if(element !is CallFunction) continue
                        val state = resolve(template.states[idx], entryOf(template.name))
                        for(target in targetsOf(element) ?: names) {
                            val entry = entryOf(target)
                            if(entry or state != entry) {
                                entries[target] = entry or state
                                changed = true
                            }
                        }
                    }
                }
            } while(changed)
        } else {
            for(name in names) results[name] = INHERITED
        }
    }

    private fun entryOf(name: String?): Int = entries[name] ?: NOTHING

    private fun resolve(state: Int, entry: Int): Int =
        if(state and INHERITED != 0) state and INHERITED.inv() or entry else state

    /** Whether the selection could be empty before each element, which includes the end of the template. */
    fun couldBeEmpty(flow: ControlFlow): BooleanArray {
        val name = (flow.blocks.firstOrNull() as? Function)?.data
        // Functions that were just created could be called from anywhere.
        val entry = if(name == null || name in names) entryOf(name) else NOTHING or EMPTY
        if(entry and EMPTY == 0 && flow.blocks.none { it is SelectObject || it is CallFunction }) return BooleanArray(flow.end + 1)
        return statesOf(flow, entry).let { states -> BooleanArray(flow.end + 1) { states[it] and EMPTY != 0 } }
    }

    /** Whether it's certain that nothing is selected before each element, which is not the same as an empty selection. */
    fun isNothingSelected(flow: ControlFlow): BooleanArray {
        val name = (flow.blocks.firstOrNull() as? Function)?.data
        val entry = if(name == null || name in names) entryOf(name) else NOTHING or EMPTY
        return statesOf(flow, entry).let { states -> BooleanArray(flow.end + 1) { states[it] == NOTHING } }
    }

    /** Whether the selection might not be the same as before after this element. */
    fun changesSelection(element: TemplateElement): Boolean =
        element is SelectObject || element is CallFunction && resultOf(element) != INHERITED

    private fun statesOf(flow: ControlFlow, entry: Int): IntArray {
        val cautious = statesOf(flow, entry) { false }
        if(flow.blocks.firstOrNull() !is PlayerEvent) return cautious
        val neverEmpty = flow.blocks.indices.filterTo(mutableSetOf()) { isNeverEmpty(flow, it, cautious) }
        return if(neverEmpty.isEmpty()) cautious else statesOf(flow, entry) { it in neverEmpty }
    }

    private fun statesOf(flow: ControlFlow, entry: Int, isNeverEmpty: (Int) -> Boolean): IntArray {
        val states = IntArray(flow.end + 1)
        states[0] = entry
        var changed = true
        while(changed) {
            changed = false
            for([idx, element] in flow.blocks.withIndex()) {
                val before = states[idx]
                if(before == 0) continue
                val after = when {
                    element is SelectObject && element.action == "Reset" -> NOTHING
                    element is SelectObject -> if(isNeverEmpty(idx)) SOMEONE else EMPTY
                    element is CallFunction -> resolve(resultOf(element), before)
                    else -> before
                }
                for(next in flow.successors[idx]) {
                    if(states[next] or after != states[next]) {
                        states[next] = states[next] or after
                        changed = true
                    }
                }
            }
        }
        return states
    }

    private fun resultOf(call: CallFunction): Int {
        val targets = targetsOf(call) ?: return INHERITED or NOTHING or EMPTY
        // Calls to functions that don't exist do nothing.
        if(targets.isEmpty()) return INHERITED
        return targets.fold(0) { state, name -> state or (results[name] ?: 0) }
    }

    /** The functions that could be called, or null if it could be any of them. */
    private fun targetsOf(call: CallFunction): Collection<String>? = when {
        '%' !in call.data -> if(call.data in names) listOf(call.data) else listOf()
        call.data.startsWith("%entry(") && '%' !in call.data.drop(1) && ")." in call.data ->
            call.data.substringAfterLast('.').let { method -> names.filter { it.endsWith(".$method") } }
        else -> null
    }

    /**
     * Whether a selection always finds someone. A thread ends once its player has left, so that is the case for
     * the player of an event, except for when the event is about them leaving.
     */
    private fun isNeverEmpty(flow: ControlFlow, idx: Int, states: IntArray): Boolean {
        val event = flow.blocks.first() as? PlayerEvent ?: return false
        val element = flow.blocks[idx] as? SelectObject ?: return false
        return event.action() !in LEAVE_EVENTS && element.action == "PlayerName" &&
                element.arguments().any { isEventPlayer(flow, it.item, idx, states) }
    }

    private fun isEventPlayer(flow: ControlFlow, item: VarItem, idx: Int, states: IntArray): Boolean {
        if(item is GameValueItem) return item.type.trim() == "UUID" && item.target == "Default"
        if(!item.isLineVar()) return false
        val definition = flow.blocks.indices.singleOrNull { item.data in effects.factsOf(flow.blocks[it]).writes } ?: return false
        if(definition >= idx || idx >= flow.scopeEnd(definition) || states[definition] and EMPTY != 0) return false
        val source = effects.copy(flow.blocks[definition])?.second ?: return false
        return isEventPlayer(flow, source, definition, states)
    }

    private companion object {
        const val NOTHING = 1
        const val SOMEONE = 2

        /** Something was selected, but it's not certain that anyone was found. */
        const val EMPTY = 4

        /** Whatever was selected when the function was called. */
        const val INHERITED = 8

        val LEAVE_EVENTS = setOf("Quit", "Leave")
    }
}
