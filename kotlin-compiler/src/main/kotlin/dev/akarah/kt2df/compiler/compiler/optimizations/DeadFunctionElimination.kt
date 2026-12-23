package dev.akarah.kt2df.compiler.compiler.optimizations

import dev.akarah.kt2df.compiler.codetemplate.CodeData
import dev.akarah.kt2df.compiler.codetemplate.block.CallFunction
import dev.akarah.kt2df.compiler.codetemplate.block.Function
import dev.akarah.kt2df.compiler.codetemplate.block.Process
import dev.akarah.kt2df.compiler.codetemplate.block.StartProcess
import dev.akarah.kt2df.compiler.codetemplate.block.TemplateElement

/**
 * Removes functions and processes that can't be reached from [entryPoints], or from any template
 * that isn't a function or process, such as an event.
 *
 * Virtual calls pick a function by name at runtime (`%entry(%var(x),__class).name`), so they keep
 * every function whose name matches the parts that are known.
 *
 * If there is nothing to start from, the templates are a library that is called from another
 * module, and all of them are kept.
 *
 * This should run after [FunctionInlining], which leaves behind functions that are no longer called.
 */
class DeadFunctionElimination(val entryPoints: Set<String>) : TemplateOptimization {
    override fun optimize(data: CodeData, templates: List<CodeData>): List<CodeData> =
        if(data in findLive(templates)) listOf(data) else listOf()

    override fun optimizeAll(templates: List<CodeData>): List<CodeData> {
        val live = findLive(templates)
        return templates.filter { it in live }
    }

    private fun findLive(templates: List<CodeData>): Set<CodeData> {
        // Overloads share a name, so a single name can lead to multiple templates.
        val definitions = templates.groupBy { definitionOf(it) }
        val live = mutableSetOf<CodeData>()
        val queue = ArrayDeque<CodeData>()
        val visited = mutableSetOf<Reference>()

        fun reach(templates: List<CodeData>) {
            for(template in templates) if(live.add(template)) queue.add(template)
        }

        fun reach(reference: Reference) {
            if(!visited.add(reference)) return
            if('%' !in reference.name) {
                reach(definitions[reference].orEmpty())
                return
            }
            val pattern = namePattern(reference.name)
            for([definition, matching] in definitions) {
                if(definition != null && definition.kind == reference.kind && pattern.matches(definition.name)) {
                    reach(matching)
                }
            }
        }

        reach(definitions[null].orEmpty())
        entryPoints.forEach { reach(Reference(Kind.FUNCTION, it)) }
        if(live.isEmpty()) return templates.toSet()

        while(queue.isNotEmpty()) {
            queue.removeFirst().blocks.forEach { element -> referenceIn(element)?.let { reach(it) } }
        }
        return live
    }

    private enum class Kind { FUNCTION, PROCESS }
    private data class Reference(val kind: Kind, val name: String)

    private fun definitionOf(template: CodeData): Reference? = when(val header = template.blocks.firstOrNull()) {
        is Function -> Reference(Kind.FUNCTION, header.data)
        is Process -> Reference(Kind.PROCESS, header.data)
        else -> null
    }

    private fun referenceIn(element: TemplateElement): Reference? = when(element) {
        is CallFunction -> Reference(Kind.FUNCTION, element.data)
        is StartProcess -> Reference(Kind.PROCESS, element.data)
        else -> null
    }

    /** Matches every name that this one could turn into once its text codes are evaluated. */
    private fun namePattern(name: String): Regex {
        val pattern = StringBuilder()
        var idx = 0
        while(idx < name.length) {
            if(name[idx] != '%') {
                pattern.append(Regex.escape(name[idx++].toString()))
                continue
            }
            pattern.append(".*")
            idx++
            while(idx < name.length && name[idx].isLetter()) idx++
            if(name.getOrNull(idx) != '(') continue
            var depth = 0
            do {
                when(name[idx++]) {
                    '(' -> depth++
                    ')' -> depth--
                }
            } while(depth > 0 && idx < name.length)
        }
        return Regex(pattern.toString(), RegexOption.DOT_MATCHES_ALL)
    }
}
