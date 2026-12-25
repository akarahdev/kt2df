package dev.akarah.kt2df.compiler.compiler.optimizations

import dev.akarah.kt2df.compiler.codetemplate.CodeData
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.Effects
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.TemplateAnalysis

/**
 * Removes `a = phantom()` if `a` is given to a block that initializes it before anything uses its value.
 *
 * Until then, these assignments show that a variable has no value from before, which is what allows
 * [FunctionInlining] to inline the function. This should only be used once all functions are inlined.
 */
object PhantomElimination : TemplateOptimization {
    override fun optimize(data: CodeData, templates: List<CodeData>): List<CodeData> =
        listOf(optimize(data, Effects(templates)))

    override fun optimizeAll(templates: List<CodeData>): List<CodeData> {
        val effects = Effects(templates)
        return templates.map { optimize(it, effects) }
    }

    private fun optimize(data: CodeData, effects: Effects): CodeData {
        if(data.blocks.none { effects.isPhantom(it) }) return data
        val analysis = TemplateAnalysis.of(data.blocks, effects) ?: return data
        return CodeData(data.blocks.filterIndexed { idx, element ->
            !effects.isPhantom(element) || isUsed(analysis, idx, effects.copy(element)!!.first)
        })
    }

    /** Whether the value that [name] has after the element at [start] could be used by anything. */
    private fun isUsed(analysis: TemplateAnalysis, start: Int, name: String): Boolean {
        val flow = analysis.flow
        if(name in analysis.aliases) return true

        val seen = mutableSetOf<Int>()
        val queue = ArrayDeque(flow.successors[start].toList())
        while(queue.isNotEmpty()) {
            val idx = queue.removeLast()
            if(!seen.add(idx)) continue
            if(idx == flow.end) {
                if(name in analysis.references) return true
                continue
            }
            if(name in analysis.effects.initializes(analysis.blocks[idx])) continue
            if(name in analysis.reads[idx]) return true
            if(name in analysis.effects.overwrites(analysis.blocks[idx])) continue
            flow.successors[idx].forEach { queue.add(it) }
        }
        return false
    }
}
