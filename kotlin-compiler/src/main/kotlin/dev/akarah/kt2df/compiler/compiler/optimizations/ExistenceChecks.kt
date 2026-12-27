package dev.akarah.kt2df.compiler.compiler.optimizations

import dev.akarah.kt2df.compiler.codetemplate.CodeData
import dev.akarah.kt2df.compiler.codetemplate.block.Else
import dev.akarah.kt2df.compiler.codetemplate.block.IfVariable
import dev.akarah.kt2df.compiler.codetemplate.block.SetVariable
import dev.akarah.kt2df.compiler.codetemplate.block.TemplateElement
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VariableItem
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.Effects
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.TemplateAnalysis
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.arguments
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.isLineVar

/**
 * Removes checks for whether a game variable exists if it always does at that point. Every use of a singleton
 * starts with such a check, which only has to happen once:
 *
 *     if(NOT VarExists(object.X)) { CreateDict(object.X); X.<init>(object.X) }
 *     ...
 *     if(NOT VarExists(object.X)) { CreateDict(object.X); X.<init>(object.X) }
 *
 * This needs to see the whole program, since a variable could be deleted at any time if any code does that.
 */
object ExistenceChecks : TemplateOptimization {
    override fun optimize(data: CodeData, templates: List<CodeData>): List<CodeData> =
        listOf(if(deletesVariables(templates)) data else optimize(data, Effects(templates)))

    override fun optimizeAll(templates: List<CodeData>): List<CodeData> {
        if(deletesVariables(templates)) return templates
        val effects = Effects(templates)
        return templates.map { optimize(it, effects) }
    }

    private fun deletesVariables(templates: List<CodeData>) =
        templates.any { data -> data.blocks.any { it is SetVariable && it.action == "PurgeVars" } }

    private fun optimize(data: CodeData, effects: Effects): CodeData {
        if(data.blocks.count { checkedVariable(it) != null } == 0) return data
        val analysis = TemplateAnalysis.of(data.blocks, effects) ?: return data
        val flow = analysis.flow
        val existing = existingBefore(analysis)

        val removed = mutableSetOf<Int>()
        for([idx, element] in data.blocks.withIndex()) {
            val variable = checkedVariable(element) ?: continue
            if(variable !in (existing[idx] ?: continue)) continue
            val close = flow.closeOf(idx)
            val end = flow.statementEnd(idx)
            val taken = when {
                (element as IfVariable).attribute != "NOT" -> idx + 2..<close
                data.blocks.getOrNull(close + 1) is Else -> close + 3..<end - 1
                else -> IntRange.EMPTY
            }
            (idx..<end).filterTo(removed) { it !in taken }
        }
        if(removed.isEmpty()) return data
        return CodeData(data.blocks.filterIndexed { idx, _ -> idx !in removed })
    }

    /** For each element, the variables that exist no matter how it was reached. Null if it can't be reached. */
    private fun existingBefore(analysis: TemplateAnalysis): List<Set<VariableItem>?> {
        val flow = analysis.flow
        val before = MutableList<Set<VariableItem>?>(flow.end + 1) { null }
        before[0] = setOf()
        var changed = true
        while(changed) {
            changed = false
            for([idx, element] in analysis.blocks.withIndex()) {
                val current = before[idx] ?: continue
                val checked = checkedVariable(element)
                val created = createdVariable(analysis, idx)
                for(next in flow.successors[idx]) {
                    // The variable also exists if the check says so.
                    val isThen = next == idx + 1
                    val confirmed = checked?.takeIf { isThen != ((element as IfVariable).attribute == "NOT") }
                    val after = current + listOfNotNull(confirmed, created)
                    val merged = before[next]?.intersect(after) ?: after
                    if(merged != before[next]) {
                        before[next] = merged
                        changed = true
                    }
                }
            }
        }
        return before
    }

    private fun checkedVariable(element: TemplateElement): VariableItem? {
        if(element !is IfVariable || element.action != "VarExists") return null
        return element.arguments().singleOrNull()?.item?.let { sharedVariable(it) }
    }

    /** The variable that always exists after the element. Setting it is skipped if nobody is selected. */
    private fun createdVariable(analysis: TemplateAnalysis, idx: Int): VariableItem? {
        val element = analysis.blocks[idx] as? SetVariable ?: return null
        if(analysis.effects.isOpaque(element) || analysis.couldBeEmpty[idx]) return null
        return element.arguments().find { it.index == 0 }?.item?.let { sharedVariable(it) }
    }

    private fun sharedVariable(item: Any): VariableItem? =
        (item as? VariableItem)?.takeIf { !it.isLineVar() && '%' !in it.data }
}
