package dev.akarah.kt2df.compiler.compiler.optimizations

import dev.akarah.kt2df.compiler.codetemplate.CodeData
import dev.akarah.kt2df.compiler.codetemplate.block.Bracket
import dev.akarah.kt2df.compiler.codetemplate.block.Control
import dev.akarah.kt2df.compiler.codetemplate.block.Else
import dev.akarah.kt2df.compiler.codetemplate.block.IfEntity
import dev.akarah.kt2df.compiler.codetemplate.block.IfGame
import dev.akarah.kt2df.compiler.codetemplate.block.IfPlayer
import dev.akarah.kt2df.compiler.codetemplate.block.IfVariable
import dev.akarah.kt2df.compiler.codetemplate.block.Repeat
import dev.akarah.kt2df.compiler.codetemplate.block.TemplateElement
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.NumberItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.StringItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VarItem
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.ControlFlow
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.Effects
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.TemplateAnalysis
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.arguments
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.isLineVar
import java.math.BigDecimal

/**
 * Removes conditions whose result is already known, and the variables and loops that are only used to
 * get from one condition to the next. For example, `if(a > b) x() else y()` is generated as
 *
 *     t-1 = 0
 *     if(a > b) { t-1 = 1 }
 *     repeat(Forever) {
 *         if(t-1 = 1) { x(); StopRepeat }
 *         if(1 = 1) { y(); StopRepeat }
 *         StopRepeat
 *     }
 *
 * and becomes
 *
 *     if(a > b) { x() } else { y() }
 *
 * This includes [CopyElision], since each of them creates opportunities for the other.
 */
object ConditionSimplification : TemplateOptimization {
    private val steps: List<(TemplateAnalysis) -> List<TemplateElement>?> = listOf(
        ::foldKnownCondition,
        ::unrollSingleIteration,
        ::threadCondition,
        ::invertEmptyBranch
    )

    override fun optimize(data: CodeData, templates: List<CodeData>): List<CodeData> =
        listOf(optimize(data, Effects(templates)))

    override fun optimizeAll(templates: List<CodeData>): List<CodeData> {
        val effects = Effects(templates)
        return templates.map { optimize(it, effects) }
    }

    private fun optimize(data: CodeData, effects: Effects): CodeData {
        var current = data
        while(true) {
            current = CopyElision.optimize(current, effects)
            val simplified = simplify(current.blocks, effects) ?: return current
            current = CodeData(simplified)
        }
    }

    /** Applies the steps until there is nothing left to do. Returns null if nothing changed. */
    private fun simplify(blocks: List<TemplateElement>, effects: Effects): List<TemplateElement>? {
        var current: List<TemplateElement>? = null
        while(true) {
            val analysis = TemplateAnalysis.of(current ?: blocks, effects) ?: return current
            current = steps.firstNotNullOfOrNull { it(analysis) } ?: return current
        }
    }

    /** Replaces every if whose result is known with the branch that is always taken. */
    private fun foldKnownCondition(analysis: TemplateAnalysis): List<TemplateElement>? {
        if(analysis.blocks.none { it is IfVariable }) return null
        val copies = analysis.copiesBefore()
        val removed = mutableSetOf<Int>()
        for([idx, element] in analysis.blocks.withIndex()) {
            val result = evaluate(element, copies[idx] ?: continue) ?: continue
            val statement = If(analysis.flow, idx)
            val taken = if(result) statement.thenRange else statement.elseRange
            (idx..<statement.end).filterTo(removed) { it !in taken }
        }
        return if(removed.isEmpty()) null else analysis.blocks.filterIndexed { idx, _ -> idx !in removed }
    }

    /**
     * Turns a loop that never gets to a second iteration into if and else blocks. These loops are used for
     * `when`, and for functions with early returns that were inlined.
     */
    private fun unrollSingleIteration(analysis: TemplateAnalysis): List<TemplateElement>? {
        val flow = analysis.flow
        val replacements = Replacements(analysis.blocks)
        for([idx, element] in analysis.blocks.withIndex()) {
            if(idx < replacements.end) continue
            if(element !is Repeat || element.action != "Forever") continue
            val close = flow.closeOf(idx)
            if(flow.reachable[close] || !flow.reachable[idx]) continue
            if((idx..close).any { flow.exits(it, idx, "Skip") }) continue

            val unrolled = removeStops(flow, idx, listOf(idx + 2..<close)) ?: continue
            replacements.add(idx, close + 1, unrolled)
        }
        return replacements.apply()
    }

    /**
     * The code in [ranges], one after another, without any StopRepeat that belongs to [loop]. Code after it is
     * moved to an else instead. Returns null if some of the code would have to be duplicated.
     */
    private fun removeStops(flow: ControlFlow, loop: Int, ranges: List<IntRange>): List<TemplateElement>? {
        val out = mutableListOf<TemplateElement>()
        for([number, range] in ranges.withIndex()) {
            var idx = range.first
            while(idx <= range.last) {
                if(flow.exits(idx, loop, "StopRepeat")) return out

                val end = flow.statementEnd(idx)
                if((idx..<end).none { flow.exits(it, loop, "StopRepeat") }) {
                    out.addAll(flow.blocks.subList(idx, end))
                    idx = end
                    continue
                }

                val statement = If(flow, idx)
                val rest = (listOf(end..range.last) + ranges.drop(number + 1)).filter { !it.isEmpty() }
                val thenContinues = flow.reachable[statement.close]
                val elseContinues = statement.elseClose == null || flow.reachable[statement.elseClose]
                val stopsNext = rest.isEmpty() || flow.exits(rest.first().first, loop, "StopRepeat")
                if(thenContinues && elseContinues && !stopsNext) return null

                fun lower(branch: IntRange, continues: Boolean) =
                    removeStops(flow, loop, listOf(branch) + if(continues) rest else listOf())
                val then = lower(statement.thenRange, thenContinues) ?: return null
                val otherwise = lower(statement.elseRange, elseContinues) ?: return null
                return out + ifElse(flow.blocks[idx], then, otherwise)
            }
        }
        return out
    }

    /** Whether the element is a [control] block for this [loop], and not one that is nested in it. */
    private fun ControlFlow.exits(idx: Int, loop: Int, control: String): Boolean {
        val element = blocks[idx]
        return element is Control && element.action == control && enclosingRepeat[idx] == loop
    }

    /**
     * When there are two ifs in a row, and the branch taken by the first one determines the result
     * of the second one, moves the branches of the second one into those of the first one.
     */
    private fun threadCondition(analysis: TemplateAnalysis): List<TemplateElement>? {
        val flow = analysis.flow
        val blocks = analysis.blocks
        val copies by lazy { analysis.copiesBefore() }
        val replacements = Replacements(blocks)

        for([idx, element] in blocks.withIndex()) {
            if(idx < replacements.end) continue
            if(!element.isIf() || !flow.reachable[idx]) continue
            val first = If(flow, idx)
            if(blocks.getOrNull(first.end) !is IfVariable) continue
            val second = If(flow, first.end)

            val afterThen = copies[first.close]
            val afterElse = if(first.elseClose != null) copies[first.elseClose] else {
                copies[idx]?.filterKeys { it !in analysis.writes[idx] }
            }
            val results = listOf(afterThen, afterElse).map { known -> known?.let { evaluate(blocks[first.end], it) } }
            if(results.all { it == null }) continue

            fun continuation(known: Map<String, VarItem>?, result: Boolean?): List<TemplateElement> = when {
                // The branch never gets to the second if.
                known == null -> listOf()
                result == null -> blocks.subList(first.end, second.end)
                else -> second.branch(result)
            }
            val threaded = ifElse(
                element,
                first.branch(true) + continuation(afterThen, results[0]),
                first.branch(false) + continuation(afterElse, results[1])
            )
            // If the result is only known for one of the branches, code might have been duplicated.
            val growth = threaded.size - (second.end - idx)
            if(growth <= 0 || growth <= MAX_DUPLICATION && blocks.size <= MAX_DUPLICATION_SIZE) replacements.add(idx, second.end, threaded)
        }
        return replacements.apply()
    }

    /** Turns `if(x) {} else { ... }` into `if(NOT x) { ... }`. */
    private fun invertEmptyBranch(analysis: TemplateAnalysis): List<TemplateElement>? {
        val replacements = Replacements(analysis.blocks)
        for([idx, element] in analysis.blocks.withIndex()) {
            if(idx < replacements.end) continue
            if(element !is IfVariable && element !is IfGame) continue
            val statement = If(analysis.flow, idx)
            if(!statement.thenRange.isEmpty() || statement.elseClose == null) continue
            val inverted = when(element) {
                is IfVariable -> IfVariable(element.action, element.args, invert(element.attribute))
                is IfGame -> IfGame(element.action, element.args, invert(element.attribute))
            }
            replacements.add(idx, statement.end, ifElse(inverted, statement.branch(false), listOf()))
        }
        return replacements.apply()
    }

    private fun invert(attribute: String?): String? = if(attribute == "NOT") null else "NOT"

    /** The result of a condition, or null if it isn't known. [copies] has the known values of variables. */
    private fun evaluate(condition: TemplateElement, copies: Map<String, VarItem>): Boolean? {
        if(condition !is IfVariable) return null
        val values = condition.arguments().filter { it.index != null }.map {
            val item = it.item
            if(item.isLineVar()) copies[item.data] ?: item else item
        }
        if(values.size < 2) return null

        val left = values[0]
        val comparisons = values.drop(1).map { compare(left, it) }
        val single = comparisons.singleOrNull()
        val result = when(condition.action) {
            // Checks if the first value is equal to any of the others.
            "=" -> if(comparisons.any { it == 0 }) true else if(null in comparisons) null else false
            "!=" -> single?.let { it != 0 }
            ">" -> single?.takeIf { left is NumberItem }?.let { it > 0 }
            ">=" -> single?.takeIf { left is NumberItem }?.let { it >= 0 }
            "<" -> single?.takeIf { left is NumberItem }?.let { it < 0 }
            "<=" -> single?.takeIf { left is NumberItem }?.let { it <= 0 }
            else -> null
        } ?: return null
        return result != (condition.attribute == "NOT")
    }

    /** Compares two constants of the same type. Returns null for anything else. */
    private fun compare(left: VarItem, right: VarItem): Int? = when {
        left is NumberItem && right is NumberItem -> {
            val a = left.constant()
            val b = right.constant()
            if(a != null && b != null) a.compareTo(b) else null
        }
        left is StringItem && right is StringItem && '%' !in left.data && '%' !in right.data ->
            left.data.compareTo(right.data)
        else -> null
    }

    /** DiamondFire only keeps three decimal places, so numbers with more of them are left for it to compare. */
    private fun NumberItem.constant(): BigDecimal? =
        data.toBigDecimalOrNull()?.takeIf { it.stripTrailingZeros().scale() <= 3 && it.abs() < MAX_NUMBER }

    /** The most elements that can be added to skip a condition. */
    private const val MAX_DUPLICATION = 40

    /** Templates that are longer than this don't have any code duplicated, so that they can't grow forever. */
    private const val MAX_DUPLICATION_SIZE = 500

    private val MAX_NUMBER = BigDecimal("1000000000000000")

    private fun TemplateElement.isIf() =
        this is IfVariable || this is IfPlayer || this is IfEntity || this is IfGame

    /** The positions of the parts of an if, along with its else if it has one. */
    private class If(private val flow: ControlFlow, header: Int) {
        val close: Int = flow.closeOf(header)
        val end: Int = flow.statementEnd(header)
        val elseClose: Int? = if(end == close + 1) null else end - 1

        val thenRange: IntRange = header + 2..<close
        val elseRange: IntRange = if(elseClose == null) IntRange.EMPTY else close + 3..<elseClose

        fun branch(result: Boolean): List<TemplateElement> = flow.blocks.slice(if(result) thenRange else elseRange)
    }

    private fun ifElse(
        header: TemplateElement,
        then: List<TemplateElement>,
        otherwise: List<TemplateElement>
    ): List<TemplateElement> = buildList {
        add(header)
        addBracketed(then)
        if(otherwise.isNotEmpty()) {
            add(Else)
            addBracketed(otherwise)
        }
    }

    private fun MutableList<TemplateElement>.addBracketed(content: List<TemplateElement>) {
        add(Bracket(Bracket.Direction.OPEN, Bracket.Kind.NORMAL))
        addAll(content)
        add(Bracket(Bracket.Direction.CLOSE, Bracket.Kind.NORMAL))
    }

    /**
     * Collects changes to separate statements, so that a single analysis can be used for all of them. None of
     * the changes affect what the code does, so what is known about the code after them stays true.
     */
    private class Replacements(private val blocks: List<TemplateElement>) {
        private val out = mutableListOf<TemplateElement>()

        /** Where the last replaced statement ends. Anything before this can't be replaced again. */
        var end = 0
            private set

        fun add(start: Int, end: Int, replacement: List<TemplateElement>) {
            out.addAll(blocks.subList(this.end, start))
            out.addAll(replacement)
            this.end = end
        }

        /** Returns null if there are no changes. */
        fun apply(): List<TemplateElement>? = if(end == 0) null else out + blocks.subList(end, blocks.size)
    }
}
