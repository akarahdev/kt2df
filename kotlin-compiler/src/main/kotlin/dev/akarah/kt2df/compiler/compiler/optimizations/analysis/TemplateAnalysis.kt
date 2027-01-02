package dev.akarah.kt2df.compiler.compiler.optimizations.analysis

import dev.akarah.kt2df.compiler.codetemplate.block.Function
import dev.akarah.kt2df.compiler.codetemplate.block.Process
import dev.akarah.kt2df.compiler.codetemplate.block.SelectObject
import dev.akarah.kt2df.compiler.codetemplate.block.TemplateElement
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.DfType
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.BucketVariableItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.GameValueItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.ParameterItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VarItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VariableItem
import java.util.BitSet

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

    /**
     * Parameters that could be another name for a game variable, or for a parameter of the caller. This is the
     * case for the methods of an object, which is stored in a game variable that is passed as the receiver.
     */
    val aliases: Set<String> = parameters
        .filter { it.type == DfType.VARIABLE && !it.isOutput() }
        .mapTo(mutableSetOf()) { it.name }

    private val facts: List<Effects.Facts> = blocks.map { effects.factsOf(it) }

    val reads: List<Set<String>> by lazy { facts.map { it.reads } }
    val writes: List<Set<String>> = facts.map { element ->
        val written = element.writes
        // Changing something that an alias could refer to might change the alias, and the other way around.
        if(element.writesShared || written.any { it in aliases }) written + aliases else written
    }

    /** Names of all line variables in this template. */
    val lineVars: Set<String> = buildSet {
        parameters.forEach { add(it.name) }
        facts.forEach { addAll(it.lineVars) }
    }

    /** For each line variable, the elements that use or change it in any way, in order. */
    val mentions: Map<String, List<Int>> by lazy {
        val out = mutableMapOf<String, MutableList<Int>>()
        for(idx in blocks.indices) {
            for(name in reads[idx] + writes[idx] + facts[idx].lineVars) out.getOrPut(name) { mutableListOf() }.add(idx)
        }
        out
    }

    /** For each element, the variables whose value before the element is still used at some point. */
    val liveBefore: List<Set<String>> by lazy { computeLiveness() }

    /** The same as [liveBefore], but only for the values that are needed if nobody is selected at this point. */
    private lateinit var liveIfEmpty: List<Set<String>>

    /** For each element, whether it could be skipped because nobody is selected, if it's one that needs a target. */
    val couldBeEmpty: BooleanArray by lazy { effects.selections.couldBeEmpty(flow) }

    /** For each element, the variables that always have a new value after it. */
    fun overwrites(idx: Int): Set<String> = if(couldBeEmpty[idx]) setOf() else facts[idx].overwrites

    /** Whether a variable needs to keep its value if the element is skipped. */
    fun isLiveIfSkipped(idx: Int, name: String): Boolean {
        if(!couldBeEmpty[idx]) return false
        liveBefore
        return flow.successors[idx].any { name in liveIfEmpty[it] }
    }

    /** Whether the value that a variable has after the element is still used at some point. */
    fun isLiveAfter(idx: Int, name: String): Boolean = flow.successors[idx].any { name in liveBefore[it] }

    /** For each element, whether there might be an active selection before it. */
    val selectionBefore: BooleanArray by lazy { computeSelection() }

    private fun computeLiveness(): List<Set<String>> {
        val names = mutableListOf<String>()
        val indices = HashMap<String, Int>()
        fun bitsOf(set: Set<String>) = BitSet().also { bits ->
            for(name in set) bits.set(indices.getOrPut(name) { names.add(name); names.size - 1 })
        }

        // The value of an alias could be used through its other name at any point.
        val always = bitsOf(aliases)
        val used = reads.map { read -> if(read.isEmpty()) always else bitsOf(read).also { it.or(always) } }
        val overwrites = facts.map { if(it.overwrites.isEmpty()) null else bitsOf(it.overwrites) }
        val changesSelection = BooleanArray(flow.end) { effects.selections.changesSelection(blocks[it]) }

        // Values that are needed if someone is selected or nothing is, and values that are needed if nobody is.
        // Elements that need a target don't use or change anything in the second case.
        val live = Array(flow.end + 1) { always }
        val liveEmpty = Array(flow.end + 1) { always }
        live[flow.end] = bitsOf(references)
        liveEmpty[flow.end] = live[flow.end]

        var changed = true
        while(changed) {
            changed = false
            for(idx in blocks.indices.reversed()) {
                val after = BitSet()
                val afterEmpty = BitSet()
                for(next in flow.successors[idx]) {
                    after.or(live[next])
                    if(couldBeEmpty[next]) afterEmpty.or(liveEmpty[next])
                }
                if(changesSelection[idx]) {
                    after.or(afterEmpty)
                    afterEmpty.or(after)
                }
                overwrites[idx]?.let { after.andNot(it) }
                after.or(used[idx])
                if(!blocks[idx].needsTarget()) afterEmpty.or(used[idx])
                if(after != live[idx] || afterEmpty != liveEmpty[idx]) {
                    live[idx] = after
                    liveEmpty[idx] = afterEmpty
                    changed = true
                }
            }
        }
        liveIfEmpty = liveEmpty.map { NameSet(it, names, indices) }
        for(idx in live.indices) {
            if(couldBeEmpty[idx]) live[idx] = (live[idx].clone() as BitSet).also { it.or(liveEmpty[idx]) }
        }
        return live.map { NameSet(it, names, indices) }
    }

    /** A set of variable names, which takes up a lot less space than a regular set when there is one per element. */
    private class NameSet(
        private val bits: BitSet,
        private val names: List<String>,
        private val indices: Map<String, Int>
    ) : AbstractSet<String>() {
        override val size: Int get() = bits.cardinality()

        override fun contains(element: String): Boolean = indices[element]?.let { bits[it] } ?: false

        override fun iterator(): Iterator<String> = iterator {
            var idx = bits.nextSetBit(0)
            while(idx >= 0) {
                yield(names[idx])
                idx = bits.nextSetBit(idx + 1)
            }
        }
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
     * The assignments `name = item` that hold at some point.
     *
     * @property certain The ones that always do.
     * @property ifTargeted The ones that do unless nobody is selected, which includes the certain ones.
     */
    private class Copies(val certain: Map<String, VarItem>, val ifTargeted: Map<String, VarItem>)

    /**
     * For each element, the assignments `name = item` that still hold right before it, no matter
     * how it was reached. Null for elements that can't be reached.
     *
     * @param forElements Whether to include assignments that could have been skipped because nobody was selected,
     * in case the element would be skipped as well.
     */
    fun copiesBefore(forElements: Boolean = false): List<Map<String, VarItem>?> {
        val before = MutableList<Copies?>(flow.end + 1) { null }
        before[0] = Copies(mapOf(), mapOf())

        var changed = true
        while(changed) {
            changed = false
            for([idx, element] in blocks.withIndex()) {
                val current = before[idx] ?: continue
                val certain = current.certain.toMutableMap()
                val ifTargeted = current.ifTargeted.toMutableMap()
                removeChanged(idx, certain)
                removeChanged(idx, ifTargeted)
                effects.copy(element)?.let { [name, value] ->
                    val isStable = value !is VariableItem || !value.isLineVar() || value.data != name
                    if(isStable && value.isForwardable()) {
                        ifTargeted[name] = value
                        if(!couldBeEmpty[idx]) certain[name] = value
                    }
                }
                val after = Copies(certain, if(effects.selections.changesSelection(element)) certain else ifTargeted)

                for(next in flow.successors[idx]) {
                    val known = before[next]
                    fun merge(known: Map<String, VarItem>?, after: Map<String, VarItem>) =
                        known?.filter { after[it.key] == it.value } ?: after.filterKeys { it in liveBefore[next] }
                    val merged = Copies(merge(known?.certain, after.certain), merge(known?.ifTargeted, after.ifTargeted))
                    if(merged.certain != known?.certain || merged.ifTargeted != known.ifTargeted) {
                        before[next] = merged
                        changed = true
                    }
                }
            }
        }
        return before.mapIndexed { idx, copies ->
            if(forElements && idx < flow.end && blocks[idx].needsTarget()) copies?.ifTargeted else copies?.certain
        }
    }

    /** Removes the assignments that might not hold anymore after an element. */
    private fun removeChanged(idx: Int, copies: MutableMap<String, VarItem>) {
        val writesShared = facts[idx].writesShared
        val writesAlias = writes[idx].any { it in aliases }
        copies.entries.removeIf { [name, value] ->
            name in writes[idx] || when(value) {
                is VariableItem -> if(value.isLineVar()) value.data in writes[idx] else writesShared || writesAlias
                // Anything that does more than setting variables could change these.
                is GameValueItem, is BucketVariableItem -> writesShared
                else -> false
            }
        }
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

/** Game values that change on their own, even if nothing happens in between. */
private val VOLATILE_GAME_VALUES = setOf("Timestamp", "Microseconds Since Startup", "CPU Usage", "Server TPS")

/**
 * Whether this item can be evaluated later, as long as nothing changes the variable or game value it refers to.
 * This is not the case for text codes, which could be random.
 */
private fun VarItem.isForwardable(): Boolean {
    if(this is GameValueItem) return type.trim() !in VOLATILE_GAME_VALUES
    var constant = true
    this.mapText { if('%' in it) constant = false; it }
    return constant
}
