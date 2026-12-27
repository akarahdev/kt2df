package dev.akarah.kt2df.compiler.compiler.optimizations

import dev.akarah.kt2df.compiler.codetemplate.CodeData
import dev.akarah.kt2df.compiler.codetemplate.CodeTemplate

interface TemplateOptimization {
    companion object {
        /** The length limit of a template, in Minecraft blocks. */
        private const val MAX_LENGTH = 300

        /** @param entryPoints The names of functions that are called from outside of the templates. */
        fun pipeline(entryPoints: Set<String>): List<TemplateOptimization> = listOf(
            DeadFunctionElimination(entryPoints),
            ConditionSimplification,
            // Every call that is inlined can show the class of more objects, and which of them are only used locally.
            UntilStable(
                VirtualCallResolution,
                FunctionInlining(maxInlineBlocks = 100, maxTemplateBlocks = MAX_LENGTH / TemplateSplitting.ELEMENT_LENGTH),
                ConditionSimplification,
                ObjectFlattening,
                ExistenceChecks,
                ConditionSimplification,
                // Functions that aren't called anymore could make it look like fields have several classes.
                DeadFunctionElimination(entryPoints)
            ),
            PhantomElimination,
            NativeLoops,
            CopyElision,
            SelectionMerging,
            // Variables that were only used to select something again aren't needed anymore.
            CopyElision,
            TextCodePromotion(),
            // The condition of a loop might only fit into a single block now.
            NativeLoops,
            TextCodePromotion(convertArithmetic = true),
            TemplateSplitting(MAX_LENGTH)
        )
    }

    fun optimize(data: CodeData, templates: List<CodeData>): List<CodeData>

    /** Runs this optimization on the whole program. */
    fun optimizeAll(templates: List<CodeData>): List<CodeData> = templates.flatMap { optimize(it, templates) }
}

/** Repeats [passes] until none of them change anything, or [maxRounds] is reached. */
class UntilStable(private vararg val passes: TemplateOptimization, private val maxRounds: Int = 20) : TemplateOptimization {
    override fun optimize(data: CodeData, templates: List<CodeData>): List<CodeData> =
        passes.fold(listOf(data)) { current, pass -> current.flatMap { pass.optimize(it, templates) } }

    override fun optimizeAll(templates: List<CodeData>): List<CodeData> {
        var current = templates
        repeat(maxRounds) {
            val next = passes.fold(current) { data, pass -> pass.optimizeAll(data) }
            // Passes keep the same elements if there is nothing to change about them.
            if(next.map { it.blocks } == current.map { it.blocks }) return next
            current = next
        }
        return current
    }
}
