package dev.akarah.kt2df.compiler.compiler.optimizations

import dev.akarah.kt2df.compiler.codetemplate.CodeData
import dev.akarah.kt2df.compiler.codetemplate.block.Bracket
import dev.akarah.kt2df.compiler.codetemplate.block.Control
import dev.akarah.kt2df.compiler.codetemplate.block.Else
import dev.akarah.kt2df.compiler.codetemplate.block.Repeat
import dev.akarah.kt2df.compiler.codetemplate.block.TemplateElement
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.BlockTag
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VarItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VariableItem
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.Access
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.Effects
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.TemplateAnalysis
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.isLineVar
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.isSafeName
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.map
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.mapText
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.mapTextReferences
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.renameLineVars

/**
 * Removes line variables that only exist to move a value somewhere else, so that
 *
 *     t-1 = local-<this>
 *     t-2 = GetDictValue(%var(t-1), "name")
 *     return = t-2
 *     Return
 *
 * becomes
 *
 *     return = GetDictValue(%var(local-<this>), "name")
 *
 * This also removes the code that has no effect once the copies are gone.
 */
object CopyElision : TemplateOptimization {
    private val steps: List<(TemplateAnalysis) -> List<TemplateElement>?> = listOf(
        ::removeUnreachable,
        ::removeTrailingReturn,
        ::mergeVariables,
        ::forwardCopies,
        ::removeDeadStores,
        ::removeEmptyBranches
    )

    override fun optimize(data: CodeData, templates: List<CodeData>): List<CodeData> {
        val effects = Effects(templates)
        var blocks = data.blocks
        do {
            var changed = false
            for(step in steps) {
                val analysis = TemplateAnalysis.of(blocks, effects) ?: return listOf(CodeData(blocks))
                val result = step(analysis) ?: continue
                blocks = result
                changed = true
            }
        } while(changed)
        return listOf(CodeData(blocks))
    }

    private fun removeUnreachable(analysis: TemplateAnalysis): List<TemplateElement>? {
        val flow = analysis.flow
        return analysis.blocks.keepIf { idx, element ->
            flow.reachable[if(element is Bracket) flow.headerOf(idx) else idx]
        }
    }

    /** Functions already return when they reach their end. */
    private fun removeTrailingReturn(analysis: TemplateAnalysis): List<TemplateElement>? =
        analysis.blocks.keepIf { idx, element ->
            element !is Control || element.action != "Return" || !analysis.flow.fallsThroughToEnd(idx + 1)
        }

    /** For `a = b`, uses a single variable for both, if there is no point where both of their values matter. */
    private fun mergeVariables(analysis: TemplateAnalysis): List<TemplateElement>? {
        for(element in analysis.blocks) {
            val [target, value] = analysis.effects.copy(element) ?: continue
            if(!value.isLineVar() || value.data == target) continue

            // Prefer keeping the variable that has a proper name.
            val pairs = listOf(value.data to target, target to value.data).sortedBy { !it.first.startsWith("t-") }
            val [removed, kept] = pairs.find { canMerge(analysis, it.first, it.second) } ?: continue
            return analysis.blocks.map { it.renameLineVars(mapOf(removed to kept)) }
                .keepIf { _, renamed -> !isSelfCopy(analysis.effects, renamed) }
        }
        return null
    }

    private fun canMerge(analysis: TemplateAnalysis, removed: String, kept: String): Boolean {
        if(!removed.isSafeName() || !kept.isSafeName()) return false
        val parameters = analysis.parameters.map { it.name }
        if(removed in parameters) return false
        if(kept in parameters && (kept !in analysis.references || removed in analysis.liveBefore[0])) return false

        return analysis.blocks.indices.all { idx ->
            val writes = analysis.writes[idx]
            if(removed !in writes && kept !in writes) return@all true
            if(removed in writes && kept in writes) return@all false

            val written = if(removed in writes) removed else kept
            val other = if(removed in writes) kept else removed
            val copied = analysis.effects.copy(analysis.blocks[idx])?.second
            other !in analysis.liveAfter(idx) || copied != null && copied.isLineVar() && copied.data == other
        }
    }

    private fun isSelfCopy(effects: Effects, element: TemplateElement): Boolean {
        val [target, value] = effects.copy(element) ?: return false
        return value.isLineVar() && value.data == target
    }

    /** After `a = b`, reads `b` directly instead of `a` for as long as neither of them changes. */
    private fun forwardCopies(analysis: TemplateAnalysis): List<TemplateElement>? {
        val copiesBefore = analysis.copiesBefore()
        var changed = false

        val out = analysis.blocks.mapIndexed { idx, element ->
            val copies = copiesBefore[idx]
            if(copies.isNullOrEmpty() || analysis.reads[idx].none { it in copies }) return@mapIndexed element

            // Text codes can only refer to variables, and pick line variables over any others.
            val forwardText = { text: String ->
                mapTextReferences(text) { name ->
                    val source = copies[name]
                    if(source != null && source.isLineVar() && source.data.isSafeName()) {
                        changed = true
                        source.data
                    } else name
                }
            }

            fun forward(item: VarItem): VarItem {
                val source = if(item.isLineVar()) copies[item.data] else null
                if(source != null) changed = true
                return source ?: item.mapText(forwardText)
            }

            element.map(forwardText) {
                val item = it.item
                val variable = (item as? BlockTag)?.variable
                when {
                    variable != null -> (forward(variable) as? VariableItem)?.let { v -> item.copy(variable = v) } ?: item
                    analysis.effects.access(element, it) == Access.READ -> forward(item)
                    else -> item.mapText(forwardText)
                }
            }
        }
        return out.takeIf { changed }
    }

    private fun removeDeadStores(analysis: TemplateAnalysis): List<TemplateElement>? =
        analysis.blocks.keepIf { idx, element ->
            val target = analysis.effects.pureTarget(element)
            target == null || target in analysis.liveAfter(idx) && !isSelfCopy(analysis.effects, element)
        }

    private fun removeEmptyBranches(analysis: TemplateAnalysis): List<TemplateElement>? {
        val blocks = analysis.blocks
        val header = blocks.indices.find { idx ->
            val open = blocks.getOrNull(idx + 1)
            open is Bracket && open.direction == Bracket.Direction.OPEN &&
                    analysis.flow.closeOf(idx) == idx + 2 &&
                    blocks[idx] !is Repeat &&
                    blocks.getOrNull(idx + 3) !is Else
        } ?: return null
        return blocks.subList(0, header) + blocks.subList(header + 3, blocks.size)
    }

    /** Returns null if everything is kept. */
    private fun List<TemplateElement>.keepIf(predicate: (Int, TemplateElement) -> Boolean): List<TemplateElement>? =
        this.filterIndexed(predicate).takeIf { it.size != this.size }
}
