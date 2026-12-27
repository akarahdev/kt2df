package dev.akarah.kt2df.compiler.compiler.optimizations

import dev.akarah.kt2df.compiler.codetemplate.CodeData
import dev.akarah.kt2df.compiler.codetemplate.block.Bracket
import dev.akarah.kt2df.compiler.codetemplate.block.CallFunction
import dev.akarah.kt2df.compiler.codetemplate.block.Control
import dev.akarah.kt2df.compiler.codetemplate.block.Else
import dev.akarah.kt2df.compiler.codetemplate.block.EntityAction
import dev.akarah.kt2df.compiler.codetemplate.block.Function
import dev.akarah.kt2df.compiler.codetemplate.block.IfVariable
import dev.akarah.kt2df.compiler.codetemplate.block.PlayerAction
import dev.akarah.kt2df.compiler.codetemplate.block.Repeat
import dev.akarah.kt2df.compiler.codetemplate.block.SelectObject
import dev.akarah.kt2df.compiler.codetemplate.block.SetVariable
import dev.akarah.kt2df.compiler.codetemplate.block.TemplateElement
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.Args
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.GameValueItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.NumberItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.StringItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VarItem
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.Effects
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.TemplateAnalysis
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.arguments
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.isLineVar
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.isWhile
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.map
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.mapText
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.needsTarget

/**
 * Keeps players and entities selected if the same ones are selected again later, so that
 *
 *     PlayerName(p); SendMessage("a"); Reset
 *     PlayerName(p); SendMessage("b"); Reset
 *
 * becomes
 *
 *     PlayerName(p); SendMessage("a"); SendMessage("b"); Reset
 *
 * Loops that select the same player in every iteration do so once around the loop instead.
 *
 * Only code that does the same thing with any selection can be in between. This also removes resets that are
 * followed by another selection, or by the end of the thread.
 *
 * Actions and Set Variable don't run while the selection is empty, such as when the player is offline. Unless it's
 * certain that this can't happen, the code in between may only set variables that aren't needed once the selection
 * is over.
 */
object SelectionMerging : TemplateOptimization {
    /** Selections that replace the previous one, and always find the same targets within a tick. */
    private val STABLE_SELECTIONS = setOf("PlayerName", "EntityUUID")

    /** Text codes whose value has nothing to do with the selection or the targets of the event. */
    private val NEUTRAL_CODE = Regex("%(?:var|index|entry|math|random|round)\\(")

    private val JUMPS = setOf("Return", "StopRepeat", "Skip")

    override fun optimize(data: CodeData, templates: List<CodeData>): List<CodeData> {
        val effects = Effects(templates)
        return listOf(optimize(data, effects, neutralFunctions(templates, effects)))
    }

    override fun optimizeAll(templates: List<CodeData>): List<CodeData> {
        val effects = Effects(templates)
        val neutral = neutralFunctions(templates, effects)
        return templates.map { optimize(it, effects, neutral) }
    }

    private fun optimize(data: CodeData, effects: Effects, neutral: Set<String>): CodeData {
        var blocks = data.blocks
        while(blocks.any { it is SelectObject }) {
            val analysis = TemplateAnalysis.of(blocks, effects) ?: break
            val merger = Merger(analysis, neutral)
            val removed = merger.findRemovable()
            blocks = if(removed != null) blocks.filterIndexed { idx, _ -> idx !in removed } else merger.moveOutOfLoop() ?: break
        }
        return CodeData(blocks)
    }

    /** Functions that do the same thing with any selection, and leave it as it is. */
    private fun neutralFunctions(templates: List<CodeData>, effects: Effects): Set<String> {
        val functions = templates.filter { it.blocks.firstOrNull() is Function }
            .groupBy { (it.blocks.first() as Function).data }
            .filterValues { it.size == 1 }
            .mapValues { it.value.single().blocks }
        // Assume that all of them are, until there is a block that isn't.
        val neutral = functions.keys.toMutableSet()
        do {
            val changed = neutral.removeAll { name -> functions.getValue(name).drop(1).any { !isNeutral(it, effects, neutral) } }
        } while(changed)
        return neutral
    }

    private fun isNeutral(element: TemplateElement, effects: Effects, neutral: Set<String>): Boolean {
        val isNeutralBlock = when(element) {
            is Bracket, is Else -> true
            is SetVariable -> !effects.isOpaque(element)
            is IfVariable -> true
            is Repeat -> element.action == "Forever" || element.action == "Multiple" ||
                    element.action.trim() == "Range" || element.isWhile()
            is Control -> element.action in JUMPS || element.action == "End"
            is CallFunction -> element.data in neutral
            else -> false
        }
        return isNeutralBlock && hasNeutralItems(element)
    }

    private fun hasNeutralItems(element: TemplateElement): Boolean {
        var neutral = true
        val check = { text: String -> if('%' in NEUTRAL_CODE.replace(text, "")) neutral = false; text }
        element.map(check) {
            val item = it.item
            if(item is GameValueItem && item.target != "Default") neutral = false
            item.mapText(check)
        }
        return neutral
    }

    private class Merger(private val analysis: TemplateAnalysis, private val neutral: Set<String>) {
        private val blocks = analysis.blocks
        private val flow = analysis.flow
        private val endsThread = blocks.first() !is Function

        /** The elements that can be removed right now. Removing them could allow removing even more. */
        fun findRemovable(): Set<Int>? {
            for([idx, element] in blocks.withIndex()) {
                if(element !is SelectObject || !flow.reachable[idx]) continue
                val removable = if(element.action == "Reset") unusedReset(idx) else repeatedSelection(idx, element)
                if(removable != null) return removable
            }
            return null
        }

        /** A selection that is made again by the next one, along with the reset in between. */
        private fun repeatedSelection(first: Int, selection: SelectObject): Set<Int>? {
            if(selection.action !in STABLE_SELECTIONS) return null
            var reset: Int? = null
            var idx = first + 1
            while(idx < flow.end && !isClosing(idx)) {
                val element = blocks[idx]
                val next = flow.statementEnd(idx)
                when {
                    element is SelectObject && element.action == "Reset" -> if(reset == null) reset = idx else return null
                    element is SelectObject -> {
                        if(!selectsSame(first, selection, idx, element)) return null
                        if(reset != null && !isNeverEmpty(first) && !canSkip(reset + 1, idx)) return null
                        return setOfNotNull(reset, idx)
                    }
                    reset == null -> if(!(idx..<next).all { keepsSelection(it) }) return null
                    else -> if(!canCross(idx, next, mayReturn = endsThread)) return null
                }
                idx = next
            }
            return null
        }

        /** A reset, if whatever comes next would do the same without it. */
        private fun unusedReset(reset: Int): Set<Int>? {
            var idx = reset + 1
            while(idx < flow.end && !isClosing(idx)) {
                val element = blocks[idx]
                if(element is SelectObject) {
                    val replaces = element.action == "Reset" || element.action in STABLE_SELECTIONS && hasNeutralItems(element)
                    // The code in between might be needed by the next selection.
                    return if(replaces && (idx == reset + 1 || isNeverEmptyBefore(reset))) setOf(reset) else null
                }
                val next = flow.statementEnd(idx)
                if(!canCross(idx, next, mayReturn = endsThread)) return null
                idx = next
            }
            val isLast = idx == reset + 1 || isNeverEmptyBefore(reset)
            return if(endsThread && flow.fallsThroughToEnd(idx) && isLast) setOf(reset) else null
        }

        // ---- loops ----

        /** Selects something before a loop instead of in every iteration, if that's the only thing the loop selects. */
        fun moveOutOfLoop(): List<TemplateElement>? {
            val isNothingSelected by lazy { analysis.effects.selections.isNothingSelected(flow) }
            for([loop, element] in blocks.withIndex()) {
                if(element !is Repeat || !flow.reachable[loop]) continue
                val close = flow.closeOf(loop)
                if((loop..close).none { blocks[it] is SelectObject } || !isNothingSelected[loop]) continue
                val selection = loopSelection(loop, close) ?: continue
                return blocks.subList(0, loop) + selection +
                        blocks.subList(loop, close + 1).filter { it !is SelectObject } +
                        SelectObject("Reset", Args.create()) +
                        blocks.subList(close + 1, blocks.size)
            }
            return null
        }

        /** The selection to use for an entire loop, or null if that would change what the loop does. */
        private fun loopSelection(loop: Int, close: Int): SelectObject? {
            var first: Int? = null
            var isSelected = false
            // Everything that would run with a selection, but didn't before.
            val moved = mutableListOf(loop)
            var idx = loop + 2
            while(idx < close) {
                val element = blocks[idx]
                val next = flow.statementEnd(idx)
                when {
                    element is SelectObject && element.action == "Reset" -> isSelected = false
                    element is SelectObject -> {
                        if(isSelected || element.action !in STABLE_SELECTIONS) return null
                        if(first != null && !selectsSame(first, blocks[first] as SelectObject, idx, element)) return null
                        if(first == null) first = idx
                        isSelected = true
                    }
                    // Leaving the loop from in here would have kept the selection.
                    isSelected -> if(!(idx..<next).all { keepsSelection(it) && staysInside(it, idx) }) return null
                    else -> {
                        if(!canCross(idx, next, mayReturn = endsThread, loop)) return null
                        moved.addAll(idx..<next)
                    }
                }
                idx = next
            }
            if(first == null || isSelected || !isNeutral(blocks[loop], analysis.effects, neutral)) return null
            if(!isNeverEmpty(first) && !canSkipInLoop(moved, loop, close)) return null

            // Constants can be used directly, and anything else has to stay the same during the loop.
            val selection = blocks[first] as SelectObject
            var isValid = true
            val hoisted = selection.map({ it }) { argument ->
                val value = resolve(argument.item, first)
                if(value == null || value.isLineVar() && (loop..close).any { value.data in analysis.writes[it] }) isValid = false
                value ?: argument.item
            }
            return (hoisted as SelectObject).takeIf { isValid }
        }

        private fun staysInside(idx: Int, start: Int): Boolean {
            val element = blocks[idx]
            return element !is Control || element.action == "End" ||
                    element.action in setOf("StopRepeat", "Skip") && flow.enclosingRepeat[idx] >= start
        }

        /**
         * Whether it makes no difference if the variables in [moved] aren't set, because they are only used by
         * things that would be skipped as well.
         */
        private fun canSkipInLoop(moved: List<Int>, loop: Int, close: Int): Boolean =
            moved.filter { blocks[it] is SetVariable || blocks[it] is CallFunction }.all { idx ->
                val target = analysis.effects.pureTarget(blocks[idx]) ?: return false
                target !in analysis.aliases && target !in analysis.liveBefore[close + 1] &&
                        (loop..close).all { target !in analysis.reads[it] || blocks[it].needsTarget() }
            }

        // ---- empty selections ----

        /** Whether this always finds someone. */
        private fun isNeverEmpty(selection: Int): Boolean = !analysis.couldBeEmpty[selection + 1]

        /** The last element before [idx] that could change the selection, if it always runs right before it. */
        private fun lastChange(idx: Int): Int? {
            val change = (idx - 1 downTo 1).firstOrNull { !keepsSelection(it) } ?: return null
            return change.takeIf {
                idx < flow.scopeEnd(it) && flow.enclosingRepeat[it] == flow.enclosingRepeat[idx]
            }
        }

        /** Whether the selection that is active before [idx] is known, and can't be empty. */
        private fun isNeverEmptyBefore(idx: Int): Boolean {
            val selection = lastChange(idx) ?: return false
            return blocks[selection].let { it is SelectObject && it.action != "Reset" } && isNeverEmpty(selection)
        }

        /** Whether it makes no difference if this code runs, in case the code using the next selection doesn't either. */
        private fun canSkip(start: Int, selection: Int): Boolean {
            if(start == selection) return true
            val targets = (start..<selection).map { analysis.effects.pureTarget(blocks[it]) ?: return false }
            var end = selection + 1
            while(end < flow.end && !isClosing(end) && blocks[end] !is SelectObject) end = flow.statementEnd(end)
            if(blocks.getOrNull(end) !is SelectObject) return false
            return targets.all { target ->
                target !in analysis.aliases && target !in analysis.liveBefore[end] && (selection..<end).all { idx ->
                    val element = blocks[idx]
                    // These might not need a target, and leaving early would skip the end of the selection.
                    element !is Control && (target !in analysis.reads[idx] ||
                            element is SetVariable || element is PlayerAction || element is EntityAction)
                }
            }
        }

        private fun isClosing(idx: Int): Boolean =
            blocks[idx].let { it is Bracket && it.direction == Bracket.Direction.CLOSE }

        /** Whether the same targets are still selected after the element, and would be found again. */
        private fun keepsSelection(idx: Int): Boolean = when(val element = blocks[idx]) {
            is SelectObject -> false
            is CallFunction -> element.data in neutral
            // Players could leave while the thread is waiting.
            is Control -> element.action in JUMPS || element.action == "End"
            is SetVariable -> !analysis.effects.isOpaque(element)
            else -> true
        }

        /**
         * Whether a statement does the same thing with any selection, and always continues after it.
         *
         * @param loop The outermost loop that the statement is allowed to leave.
         */
        private fun canCross(start: Int, end: Int, mayReturn: Boolean, loop: Int = start): Boolean = (start..<end).all { idx ->
            val element = blocks[idx]
            isNeutral(element, analysis.effects, neutral) && (element !is Control || when(element.action) {
                "StopRepeat", "Skip" -> flow.enclosingRepeat[idx] >= loop
                "Return" -> mayReturn
                else -> true
            })
        }

        // ---- comparing selections ----

        private fun selectsSame(first: Int, a: SelectObject, second: Int, b: SelectObject): Boolean {
            if(a.action != b.action || a.subAction != b.subAction) return false
            val left = a.arguments().map { it.item }
            val right = b.arguments().map { it.item }
            return left.isNotEmpty() && left.size == right.size && left.indices.all { arg ->
                val value = resolve(left[arg], first)
                value != null && value == resolve(right[arg], second) &&
                        (!value.isLineVar() || (first..second).none { value.data in analysis.writes[it] })
            }
        }

        /** What an item stands for at a certain element, or null if that could change without setting a variable. */
        private fun resolve(item: VarItem, idx: Int): VarItem? = when {
            item is StringItem || item is NumberItem -> {
                var constant = true
                item.mapText { if('%' in it) constant = false; it }
                item.takeIf { constant }
            }
            // The event is always about the same player or entity.
            item is GameValueItem -> item.takeIf {
                it.type.trim() == "UUID" && it.target == "Default" && !analysis.selectionBefore[idx]
            }
            item.isLineVar() -> {
                val written = analysis.mentions[item.data].orEmpty().filter { item.data in analysis.writes[it] }
                val definition = written.singleOrNull()?.takeIf {
                    it < idx && idx < flow.scopeEnd(it) && !analysis.couldBeEmpty[it]
                }
                val source = definition?.let { analysis.effects.copy(blocks[it])?.second }
                val isParameter = analysis.parameters.any { it.name == item.data }
                val resolved = if(source == null || isParameter) null else resolve(source, definition)
                // The source could have changed since then, unless it's a constant.
                if(resolved != null && !resolved.isLineVar()) resolved else item
            }
            else -> null
        }
    }
}
