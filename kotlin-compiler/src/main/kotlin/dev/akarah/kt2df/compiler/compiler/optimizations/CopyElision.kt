package dev.akarah.kt2df.compiler.compiler.optimizations

import dev.akarah.kt2df.compiler.codetemplate.CodeData
import dev.akarah.kt2df.compiler.codetemplate.block.Bracket
import dev.akarah.kt2df.compiler.codetemplate.block.Control
import dev.akarah.kt2df.compiler.codetemplate.block.Else
import dev.akarah.kt2df.compiler.codetemplate.block.EntityAction
import dev.akarah.kt2df.compiler.codetemplate.block.IfEntity
import dev.akarah.kt2df.compiler.codetemplate.block.IfPlayer
import dev.akarah.kt2df.compiler.codetemplate.block.PlayerAction
import dev.akarah.kt2df.compiler.codetemplate.block.Repeat
import dev.akarah.kt2df.compiler.codetemplate.block.TemplateElement
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.BlockTag
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.GameValueItem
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
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.replaceLineVars

/**
 * Removes line variables that only exist to move a value somewhere else, so that
 *
 *     t-1 = local-<this>
 *     t-2 = GetDictValue(t-1, "name")
 *     return = t-2
 *     Return
 *
 * becomes
 *
 *     return = GetDictValue(local-<this>, "name")
 *
 * Objects are dictionaries that are passed by value, so a copy can only be removed if neither the copy
 * nor the original is changed while the other one is still in use.
 *
 * This also removes the code that has no effect once the copies are gone.
 */
object CopyElision : TemplateOptimization {
    private val steps: List<(TemplateAnalysis) -> List<TemplateElement>?> = listOf(
        ::removeUnreachable,
        ::removeTrailingReturn,
        // Merging makes variables live for longer, so copies that can be removed without it should be gone first.
        ::forwardCopies,
        ::removeDeadStores,
        ::mergeVariables,
        ::removeEmptyBranches
    )

    override fun optimize(data: CodeData, templates: List<CodeData>): List<CodeData> =
        listOf(optimize(data, Effects(templates)))

    override fun optimizeAll(templates: List<CodeData>): List<CodeData> {
        val effects = Effects(templates)
        return templates.map { optimize(it, effects) }
    }

    internal fun optimize(data: CodeData, effects: Effects): CodeData {
        var blocks = data.blocks
        do {
            var changed = false
            for(step in steps) {
                val analysis = TemplateAnalysis.of(blocks, effects) ?: return CodeData(blocks)
                val result = step(analysis) ?: continue
                blocks = result
                changed = true
            }
        } while(changed)
        return CodeData(blocks)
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

    /**
     * For `a = b`, uses a single variable for both, if there is no point where both of their values matter.
     *
     * Merging two variables has no effect on what is known about any others, so this merges as many
     * pairs as possible at once, as long as they have no variables in common.
     */
    private fun mergeVariables(analysis: TemplateAnalysis): List<TemplateElement>? {
        val renames = mutableMapOf<String, VariableItem>()
        val merged = mutableSetOf<String>()
        for(element in analysis.blocks) {
            val [target, value] = analysis.effects.copy(element) ?: continue
            if(!value.isLineVar() || value.data == target) continue
            if(target in merged || value.data in merged) {
                // This has to wait for the next analysis. Merging either one with something else before
                // that could make it impossible.
                merged.add(target)
                merged.add(value.data)
                continue
            }

            // Prefer keeping the variable that has a proper name.
            val pairs = listOf(value.data to target, target to value.data).sortedBy { !it.first.startsWith("t-") }
            val [removed, kept] = pairs.find { canMerge(analysis, it.first, it.second) } ?: continue
            renames[removed] = VariableItem(kept, VariableItem.Scope.LINE)
            merged.add(removed)
            merged.add(kept)
        }
        if(renames.isEmpty()) return null

        val affected = renames.keys.flatMapTo(mutableSetOf()) { analysis.mentions[it].orEmpty() }
        return analysis.blocks
            .mapIndexed { idx, element -> if(idx in affected) element.replaceLineVars(renames) else element }
            .filter { !isSelfCopy(analysis.effects, it) }
    }

    private fun canMerge(analysis: TemplateAnalysis, removed: String, kept: String): Boolean {
        if(!removed.isSafeName() || !kept.isSafeName()) return false
        val parameters = analysis.parameters.map { it.name }
        if(removed in parameters) return false
        if(kept in parameters && (kept !in analysis.references || removed in analysis.liveBefore[0])) return false

        return (analysis.mentions[removed].orEmpty() + analysis.mentions[kept].orEmpty()).all { idx ->
            // The function would see a single variable instead of two, or a parameter that others can change.
            val passed = analysis.effects.passedByReference(analysis.blocks[idx])
            if(removed in passed && (kept in passed || kept in analysis.aliases)) return@all false

            val writes = analysis.writes[idx]
            if(removed !in writes && kept !in writes) return@all true
            if(removed in writes && kept in writes) return@all false

            val written = if(removed in writes) removed else kept
            val other = if(removed in writes) kept else removed
            val copied = analysis.effects.copy(analysis.blocks[idx])?.second
            !analysis.isLiveAfter(idx, other) ||
                    copied != null && copied.isLineVar() && copied.data == other && !analysis.isLiveIfSkipped(idx, written)
        }
    }

    private fun isSelfCopy(effects: Effects, element: TemplateElement): Boolean {
        val [target, value] = effects.copy(element) ?: return false
        return value.isLineVar() && value.data == target
    }

    /** After `a = b`, reads `b` directly instead of `a` for as long as neither of them changes. */
    private fun forwardCopies(analysis: TemplateAnalysis): List<TemplateElement>? {
        val copiesBefore = analysis.copiesBefore(forElements = true)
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

            fun forward(item: VarItem, accepts: (VarItem) -> Boolean): VarItem {
                val source = if(item.isLineVar()) copies[item.data]?.takeIf(accepts) else null
                if(source != null) changed = true
                return source ?: item.mapText(forwardText)
            }

            val passed = analysis.effects.passedByReference(element).toMutableSet()

            element.map(forwardText) {
                val item = it.item
                val variable = (item as? BlockTag)?.variable
                when {
                    variable != null -> item.copy(variable = forward(variable) { v -> v is VariableItem } as VariableItem)
                    else -> when(analysis.effects.access(element, it)) {
                        Access.READ -> forward(item) { v -> v !is GameValueItem || !dependsOnTarget(element, v) }
                        // The function must not be given the same variable twice, or one that others can change.
                        Access.READ_VARIABLE -> forward(item) { v ->
                            v.isLineVar() && v.data !in analysis.aliases && passed.add(v.data)
                        }
                        else -> item.mapText(forwardText)
                    }
                }
            }
        }
        return out.takeIf { changed }
    }

    /**
     * Whether the block could use a different value for each of its targets. Blocks that act on
     * a selection evaluate game values once per target, while a variable has a single value for all of them.
     */
    private fun dependsOnTarget(element: TemplateElement, value: GameValueItem): Boolean =
        value.target in setOf("Default", "Selection") &&
                (element is PlayerAction || element is EntityAction || element is IfPlayer || element is IfEntity)

    private fun removeDeadStores(analysis: TemplateAnalysis): List<TemplateElement>? =
        analysis.blocks.keepIf { idx, element ->
            val target = analysis.effects.pureTarget(element)
            target == null || analysis.isLiveAfter(idx, target) && !isSelfCopy(analysis.effects, element)
        }

    private fun removeEmptyBranches(analysis: TemplateAnalysis): List<TemplateElement>? {
        val blocks = analysis.blocks
        val headers = blocks.indices.filter { idx ->
            val open = blocks.getOrNull(idx + 1)
            open is Bracket && open.direction == Bracket.Direction.OPEN &&
                    analysis.flow.closeOf(idx) == idx + 2 &&
                    blocks[idx] !is Repeat &&
                    blocks.getOrNull(idx + 3) !is Else
        }
        if(headers.isEmpty()) return null
        val removed = headers.flatMapTo(mutableSetOf()) { it..it + 2 }
        return blocks.filterIndexed { idx, _ -> idx !in removed }
    }

    /** Returns null if everything is kept. */
    private fun List<TemplateElement>.keepIf(predicate: (Int, TemplateElement) -> Boolean): List<TemplateElement>? =
        this.filterIndexed(predicate).takeIf { it.size != this.size }
}
