package dev.akarah.kt2df.compiler.compiler.optimizations

import dev.akarah.kt2df.compiler.codetemplate.CodeData
import dev.akarah.kt2df.compiler.codetemplate.CodeTemplate

interface TemplateOptimization {
    companion object {
        /** @param entryPoints The names of functions that are called from outside of the templates. */
        fun pipeline(entryPoints: Set<String>): List<TemplateOptimization> = listOf(
            ConditionSimplification,
            FunctionInlining(maxInlineBlocks = 12),
            ConditionSimplification,
            PhantomElimination,
            DeadFunctionElimination(entryPoints),
            TemplateSplitting(maxLength = 300)
        )
    }

    fun optimize(data: CodeData, templates: List<CodeData>): List<CodeData>

    /** Runs this optimization on the whole program. */
    fun optimizeAll(templates: List<CodeData>): List<CodeData> = templates.flatMap { optimize(it, templates) }
}