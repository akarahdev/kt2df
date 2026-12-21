package dev.akarah.kt2df.compiler.compiler.optimizations

import dev.akarah.kt2df.compiler.codetemplate.CodeData
import dev.akarah.kt2df.compiler.codetemplate.CodeTemplate

interface TemplateOptimization {
    companion object {
        fun pipeline(): List<TemplateOptimization> = listOf()
    }

    fun optimize(data: CodeData): CodeData

    fun combine(other: TemplateOptimization): TemplateOptimization {
        val t = this

        return object : TemplateOptimization {
            override fun optimize(data: CodeData): CodeData {
                return other.optimize(this.optimize(data))
            }
        }
    }
}