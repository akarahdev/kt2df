package dev.akarah.kt2df.compiler.compiler.optimizations.analysis

import dev.akarah.kt2df.compiler.codetemplate.block.Function
import dev.akarah.kt2df.compiler.codetemplate.block.Process
import dev.akarah.kt2df.compiler.codetemplate.block.SelectObject
import dev.akarah.kt2df.compiler.codetemplate.block.TemplateElement
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.DfType
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.GameValueItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.ParameterItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VarItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VariableItem

/** Data flow facts about a single template. */
internal class TemplateAnalysis private constructor(val flow: ControlFlow, val effects: Effects) {
    val blocks: List<TemplateElement> = flow.blocks

    val parameters: List<ParameterItem> = when(val header = blocks.firstOrNull()) {
        is Function -> header.args
        is Process -> header.args
        else -> listOf()
    }

    /** Parameters that are passed by reference, whose value is visible to the caller. */
    val references: Set<String> = parameters
        .filter { it.type == DfType.VARIABLE }
        .mapTo(mutableSetOf()) { it.name }

    val reads: List<Set<String>> = blocks.map { effects.reads(it) }
    val writes: List<Set<String>> = blocks.map { effects.writes(it) }

    /** Names of all line variables in this template. */
    val lineVars: Set<String> = buildSet {
        parameters.forEach { add(it.name) }
        blocks.forEach { element ->
            element.arguments().forEach { if(it.item.isLineVar()) add(it.item.data) }
        }
    }

    /** For each element, the variables whose value before the element is still used at some point. */
    val liveBefore: List<Set<String>> = computeLiveness()

    fun liveAfter(idx: Int): Set<String> =
        flow.successors[idx].flatMapTo(mutableSetOf()) { liveBefore[it] }

    /** For each element, whether there might be an active selection before it. */
    val selectionBefore: BooleanArray = computeSelection()

    private fun computeLiveness(): List<Set<String>> {
        val overwrites = blocks.map { effects.overwrites(it) }
        val live = MutableList<Set<String>>(flow.end + 1) { setOf() }
        live[flow.end] = references

        var changed = true
        while(changed) {
            changed = false
            for(idx in blocks.indices.reversed()) {
                val after = flow.successors[idx].flatMapTo(mutableSetOf()) { live[it] }
                after.removeAll(overwrites[idx])
                after.addAll(reads[idx])
                if(after != live[idx]) {
                    live[idx] = after
                    changed = true
                }
            }
        }
        return live
    }

    private fun computeSelection(): BooleanArray {
        val active = BooleanArray(flow.end + 1)
        var changed = true
        while(changed) {
            changed = false
            for([idx, element] in blocks.withIndex()) {
                val after = if(element is SelectObject) element.action != "Reset" else active[idx]
                if(!after || !flow.reachable[idx]) continue
                for(next in flow.successors[idx]) {
                    if(!active[next]) {
                        active[next] = true
                        changed = true
                    }
                }
            }
        }
        return active
    }

    /**
     * For each element, the assignments `name = item` that still hold right before it, no matter
     * how it was reached. Null for elements that can't be reached.
     */
    fun copiesBefore(): List<Map<String, VarItem>?> {
        val before = MutableList<Map<String, VarItem>?>(flow.end + 1) { null }
        before[0] = mapOf()

        var changed = true
        while(changed) {
            changed = false
            for([idx, element] in blocks.withIndex()) {
                val after = before[idx]?.toMutableMap() ?: continue
                val writesShared = effects.writesShared(element)
                after.entries.removeIf { [name, value] ->
                    name in writes[idx] || value is VariableItem &&
                            if(value.isLineVar()) value.data in writes[idx] else writesShared
                }
                effects.copy(element)?.let { [name, value] ->
                    val isStable = value !is VariableItem || !value.isLineVar() || value.data != name
                    if(isStable && value.isConstant()) after[name] = value
                }

                for(next in flow.successors[idx]) {
                    val known = before[next]
                    val merged = known?.filter { after[it.key] == it.value } ?: after
                    if(merged != known) {
                        before[next] = merged
                        changed = true
                    }
                }
            }
        }
        return before
    }

    companion object {
        /** Returns null if the template is malformed, or picks which line variables it uses at runtime. */
        fun of(blocks: List<TemplateElement>, effects: Effects): TemplateAnalysis? {
            val flow = ControlFlow.of(blocks) ?: return null
            val analysis = TemplateAnalysis(flow, effects)
            return analysis.takeIf { it.lineVars.none { name -> '%' in name } }
        }
    }
}

/** Whether this item always has the same value, unlike text codes and game values, which could change when evaluated later. */
private fun VarItem.isConstant(): Boolean {
    if(this is GameValueItem) return false
    var constant = true
    this.mapText { if('%' in it) constant = false; it }
    return constant
}
