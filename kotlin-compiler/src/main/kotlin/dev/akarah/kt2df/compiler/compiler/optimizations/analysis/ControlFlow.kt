package dev.akarah.kt2df.compiler.compiler.optimizations.analysis

import dev.akarah.kt2df.compiler.codetemplate.block.Bracket
import dev.akarah.kt2df.compiler.codetemplate.block.Control
import dev.akarah.kt2df.compiler.codetemplate.block.Else
import dev.akarah.kt2df.compiler.codetemplate.block.IfEntity
import dev.akarah.kt2df.compiler.codetemplate.block.IfGame
import dev.akarah.kt2df.compiler.codetemplate.block.IfPlayer
import dev.akarah.kt2df.compiler.codetemplate.block.IfVariable
import dev.akarah.kt2df.compiler.codetemplate.block.Repeat
import dev.akarah.kt2df.compiler.codetemplate.block.TemplateElement

/**
 * The structure of a template: which brackets belong together, and where execution can go after
 * each element. The index one past the last element stands for the end of the template.
 */
internal class ControlFlow private constructor(
    val blocks: List<TemplateElement>,
    /** For each bracket, the bracket it is paired with. */
    private val pairs: IntArray,
    /** For each element, the innermost repeat block around it, or -1. */
    val enclosingRepeat: IntArray
) {
    val end: Int = blocks.size

    val successors: List<IntArray> = blocks.indices.map { idx ->
        when(val element = blocks[idx]) {
            is Bracket -> when(element.direction) {
                Bracket.Direction.OPEN -> intArrayOf(idx + 1)
                Bracket.Direction.CLOSE -> {
                    val header = headerOf(idx)
                    when {
                        blocks[header] is Repeat -> intArrayOf(header)
                        blocks[header] !is Else && isElse(idx + 1) -> intArrayOf(closeOf(idx + 1) + 1)
                        else -> intArrayOf(idx + 1)
                    }
                }
            }
            is Repeat if element.action == "Forever" -> intArrayOf(idx + 1)
            is Repeat, is IfVariable, is IfPlayer, is IfEntity, is IfGame -> intArrayOf(idx + 1, closeOf(idx) + 1)
            is Control -> when(element.action) {
                "Return", "ReturnNTimes", "End" -> intArrayOf(end)
                "StopRepeat" -> intArrayOf(closeOf(enclosingRepeat[idx]) + 1)
                "Skip" -> intArrayOf(enclosingRepeat[idx])
                else -> intArrayOf(idx + 1)
            }
            else -> intArrayOf(idx + 1)
        }
    }

    val reachable: BooleanArray = BooleanArray(end + 1).also { seen ->
        val queue = ArrayDeque(listOf(0))
        while(queue.isNotEmpty()) {
            val idx = queue.removeLast()
            if(seen[idx]) continue
            seen[idx] = true
            if(idx < end) successors[idx].forEach { queue.add(it) }
        }
    }

    private fun isElse(idx: Int) = blocks.getOrNull(idx) is Else

    /** The block that owns a bracket. */
    fun headerOf(bracket: Int): Int = minOf(bracket, pairs[bracket]) - 1

    /** The closing bracket of an if, else or repeat block. */
    fun closeOf(header: Int): Int = pairs[header + 1]

    /** Whether the only thing left to do from [start] is leaving brackets until the template ends. */
    fun fallsThroughToEnd(start: Int): Boolean {
        var idx = start
        while(idx < end) {
            val element = blocks[idx]
            if(element !is Bracket || element.direction != Bracket.Direction.CLOSE) return false
            if(blocks[headerOf(idx)] is Repeat) return false
            idx = successors[idx].single()
        }
        return true
    }

    /**
     * The index after the statement at [start]. A statement is a block along with its
     * brackets, and an else belongs to the same statement as its if.
     */
    fun statementEnd(start: Int): Int {
        if(!isBracketed(blocks[start])) return start + 1
        val next = closeOf(start) + 1
        return if(blocks[start] !is Else && isElse(next)) closeOf(next) + 1 else next
    }

    /** The end of the innermost brackets around the statement at [start], or of the template if there are none. */
    fun scopeEnd(start: Int): Int {
        var idx = start
        while(idx < end && (blocks[idx] as? Bracket)?.direction != Bracket.Direction.CLOSE) idx = statementEnd(idx)
        return idx
    }

    /** The indices between the statements in a range, including both ends of the range. */
    fun statementBoundaries(start: Int, end: Int): List<Int> =
        generateSequence(start) { if(it < end) statementEnd(it) else null }.toList()

    companion object {
        private fun isBracketed(element: TemplateElement?) =
            element is Repeat || element is IfVariable || element is IfPlayer || element is IfEntity || element is IfGame || element is Else

        /** Returns null if the template is malformed, such as when it has unbalanced brackets. */
        fun of(blocks: List<TemplateElement>): ControlFlow? {
            val pairs = IntArray(blocks.size) { -1 }
            val enclosingRepeat = IntArray(blocks.size) { -1 }
            val open = ArrayDeque<Int>()
            val repeats = ArrayDeque<Int>()

            for([idx, element] in blocks.withIndex()) {
                enclosingRepeat[idx] = repeats.lastOrNull() ?: -1
                when(element) {
                    is Bracket if element.direction == Bracket.Direction.OPEN -> {
                        if(!isBracketed(blocks.getOrNull(idx - 1))) return null
                        open.addLast(idx)
                        if(blocks[idx - 1] is Repeat) repeats.addLast(idx - 1)
                    }
                    is Bracket -> {
                        val start = open.removeLastOrNull() ?: return null
                        pairs[start] = idx
                        pairs[idx] = start
                        if(blocks[start - 1] is Repeat) repeats.removeLast()
                    }
                    else -> {
                        val next = blocks.getOrNull(idx + 1)
                        val opens = next is Bracket && next.direction == Bracket.Direction.OPEN
                        if(isBracketed(element) != opens) return null
                        if(element is Else) {
                            val previous = blocks.getOrNull(idx - 1) as? Bracket ?: return null
                            if(previous.direction != Bracket.Direction.CLOSE) return null
                            val header = blocks[pairs[idx - 1] - 1]
                            if(header is Repeat || header is Else) return null
                        }
                        if(element is Control && element.action in setOf("StopRepeat", "Skip") && repeats.isEmpty()) {
                            return null
                        }
                    }
                }
            }
            return if(open.isEmpty()) ControlFlow(blocks, pairs, enclosingRepeat) else null
        }
    }
}
