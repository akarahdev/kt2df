package dev.akarah.kt2df.compiler.compiler.optimizations

import dev.akarah.kt2df.compiler.codetemplate.CodeData
import dev.akarah.kt2df.compiler.codetemplate.block.Bracket
import dev.akarah.kt2df.compiler.codetemplate.block.Control
import dev.akarah.kt2df.compiler.codetemplate.block.Else
import dev.akarah.kt2df.compiler.codetemplate.block.IfVariable
import dev.akarah.kt2df.compiler.codetemplate.block.Repeat
import dev.akarah.kt2df.compiler.codetemplate.block.SetVariable
import dev.akarah.kt2df.compiler.codetemplate.block.TemplateElement
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.args
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.NumberItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VarItem
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.COMPARISONS
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.Effects
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.RANGE
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.TemplateAnalysis
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.arguments
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.isLineVar

/**
 * Makes loops check their own condition, instead of needing extra blocks for that in every iteration:
 *
 *     i = 1
 *     repeat(Forever) {
 *         if(NOT i <= 10) { StopRepeat }
 *         ...
 *         i = i + 1
 *     }
 *
 * becomes `repeat(Range, i, 1, 10) { ... }`. Loops that don't count up like this become
 * `repeat(While, i <= 10) { ... }`.
 *
 * Variables that are counted up are assumed to be numbers.
 *
 * The other optimizations know less about these loops, so this should run after them.
 */
object NativeLoops : TemplateOptimization {
    override fun optimize(data: CodeData, templates: List<CodeData>): List<CodeData> =
        listOf(optimize(data, Effects(templates)))

    override fun optimizeAll(templates: List<CodeData>): List<CodeData> {
        val effects = Effects(templates)
        return templates.map { optimize(it, effects) }
    }

    private fun optimize(data: CodeData, effects: Effects): CodeData {
        var blocks = data.blocks
        while(true) {
            val analysis = TemplateAnalysis.of(blocks, effects) ?: return CodeData(blocks)
            blocks = blocks.indices.firstNotNullOfOrNull { idx ->
                val exit = exitOf(analysis, idx) ?: return@firstNotNullOfOrNull null
                toRange(analysis, idx, exit) ?: toWhile(analysis, idx, exit)
            } ?: return CodeData(blocks)
        }
    }

    /** For an endless loop that starts with `if(...) { StopRepeat }`, the condition of that if. */
    private fun exitOf(analysis: TemplateAnalysis, loop: Int): IfVariable? {
        val blocks = analysis.blocks
        val repeat = blocks[loop]
        if(repeat !is Repeat || repeat.action != "Forever") return null
        val exit = blocks[loop + 2] as? IfVariable ?: return null
        val stop = blocks[loop + 4] as? Control ?: return null
        val isExit = stop.action == "StopRepeat" && blocks[loop + 5] is Bracket && blocks[loop + 6] !is Else
        return exit.takeIf { isExit && it.action in COMPARISONS }
    }

    /** The first element of the loop after its exit. */
    private fun bodyStart(loop: Int) = loop + 6

    private fun toWhile(analysis: TemplateAnalysis, loop: Int, exit: IfVariable): List<TemplateElement> {
        val attribute = if(exit.attribute == "NOT") null else "NOT"
        return analysis.blocks.subList(0, loop) +
                Repeat("While", exit.args, exit.action, attribute) +
                analysis.blocks[loop + 1] +
                analysis.blocks.subList(bodyStart(loop), analysis.blocks.size)
    }

    private fun toRange(analysis: TemplateAnalysis, loop: Int, exit: IfVariable): List<TemplateElement>? {
        val flow = analysis.flow
        val blocks = analysis.blocks
        val close = flow.closeOf(loop)
        val [counter, limit] = exit.arguments().map { it.item }.takeIf { it.size == 2 } ?: return null
        if(!counter.isLineVar() || counter.data in analysis.parameters.map { it.name }) return null
        val name = counter.data

        // The loop continues while `counter <= last`.
        val continues = if(exit.attribute == "NOT") exit.action else when(exit.action) {
            ">" -> "<="
            ">=" -> "<"
            else -> return null
        }
        val last = when {
            continues == "<=" && (limit.integer() != null || isUnchanged(analysis, limit, loop, close)) -> limit
            continues == "<" -> limit.integer()?.let { NumberItem("${it - 1}") } ?: return null
            else -> return null
        }

        // It has to be counted up exactly once per iteration, and can't be used until the next one after that.
        val increment = (loop + 1..close).singleOrNull { name in analysis.writes[it] } ?: return null
        val step = stepOf(blocks[increment], name) ?: return null
        if(increment !in flow.statementBoundaries(bodyStart(loop), close)) return null
        if((bodyStart(loop)..<increment).any { isSkip(analysis, it, loop) }) return null
        if((increment + 1..<close).any { name in analysis.reads[it] }) return null
        if(name in analysis.liveBefore[close + 1]) return null

        val start = startOf(analysis, loop, name) ?: return null
        val [_, first] = analysis.effects.copy(blocks[start])!!
        if(continues == "<" && first.integer() == null) return null

        val range = Repeat(RANGE, args {
            singleton(counter)
            singleton(first)
            singleton(last)
            if(step != 1L) singleton(NumberItem("$step"))
        })
        return blocks.flatMapIndexed { idx, element ->
            when(idx) {
                start, increment, in loop + 2..<bodyStart(loop) -> listOf()
                loop -> listOf(range)
                else -> listOf(element)
            }
        }
    }

    private fun isUnchanged(analysis: TemplateAnalysis, item: VarItem, start: Int, end: Int): Boolean =
        item.isLineVar() && (start..end).none { item.data in analysis.writes[it] }

    private fun isSkip(analysis: TemplateAnalysis, idx: Int, loop: Int): Boolean {
        val element = analysis.blocks[idx]
        return element is Control && element.action == "Skip" && analysis.flow.enclosingRepeat[idx] == loop
    }

    /** How much is added to the counter, if that is all the element does. */
    private fun stepOf(element: TemplateElement, counter: String): Long? {
        if(element !is SetVariable) return null
        val items = element.arguments().map { it.item }
        fun isCounter(item: VarItem) = item.isLineVar() && item.data == counter
        val step = when(element.action) {
            "+=" -> if(items.size == 1) 1 else items.getOrNull(1)?.takeIf { items.size == 2 }?.integer()
            "+" -> when {
                items.size != 3 -> null
                isCounter(items[1]) -> items[2].integer()
                isCounter(items[2]) -> items[1].integer()
                else -> null
            }
            else -> null
        }
        return step?.takeIf { it > 0 }
    }

    /** The assignment that gives the counter its first value, if that can be done by the loop instead. */
    private fun startOf(analysis: TemplateAnalysis, loop: Int, counter: String): Int? {
        for(idx in loop - 1 downTo 1) {
            val element = analysis.blocks[idx]
            val copy = analysis.effects.copy(element)
            if(copy != null && copy.first == counter) {
                val first = copy.second
                return idx.takeIf { first.integer() != null || isUnchanged(analysis, first, idx, loop - 1) }
            }
            if(element is Bracket || element is Control) return null
            if(counter in analysis.reads[idx] || counter in analysis.writes[idx]) return null
        }
        return null
    }

    private fun VarItem.integer(): Long? =
        (this as? NumberItem)?.data?.toLongOrNull()?.takeIf { it in -1_000_000_000_000..1_000_000_000_000 }
}
