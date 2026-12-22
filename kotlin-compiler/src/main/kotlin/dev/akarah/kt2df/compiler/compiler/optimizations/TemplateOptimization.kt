package dev.akarah.kt2df.compiler.compiler.optimizations

import dev.akarah.kt2df.compiler.codetemplate.CodeData
import dev.akarah.kt2df.compiler.codetemplate.CodeTemplate

interface TemplateOptimization {
    companion object {
        fun pipeline(): List<TemplateOptimization> = listOf(
            CopyElision,
            FunctionInlining(maxInlineBlocks = 12),
            CopyElision,
            TemplateSplitting(maxLength = 300)
        )
    }

    fun optimize(data: CodeData, templates: List<CodeData>): List<CodeData>
}