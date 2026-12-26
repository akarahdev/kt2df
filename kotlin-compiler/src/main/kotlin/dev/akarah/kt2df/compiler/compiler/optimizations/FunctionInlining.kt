package dev.akarah.kt2df.compiler.compiler.optimizations

import dev.akarah.kt2df.compiler.codetemplate.CodeData
import dev.akarah.kt2df.compiler.codetemplate.block.Bracket
import dev.akarah.kt2df.compiler.codetemplate.block.CallFunction
import dev.akarah.kt2df.compiler.codetemplate.block.Control
import dev.akarah.kt2df.compiler.codetemplate.block.Function
import dev.akarah.kt2df.compiler.codetemplate.block.IfVariable
import dev.akarah.kt2df.compiler.codetemplate.block.Repeat
import dev.akarah.kt2df.compiler.codetemplate.block.SetVariable
import dev.akarah.kt2df.compiler.codetemplate.block.TemplateElement
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.Args
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.ArgsSlot
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.args
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.BlockTag
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VarItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VariableItem
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.ControlFlow
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.Effects
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.TemplateAnalysis
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.arguments
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.isLineVar
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.isSafeName
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.replaceLineVars

/**
 * Replaces calls to small functions with a copy of the function's code. The function itself is
 * kept, since it may still be called from elsewhere.
 *
 * Functions share their selection with their caller, so selections only matter for passing arguments.
 *
 * Objects are passed to their methods by reference, so the method's code uses the caller's variable
 * directly. Other arguments are copied into new variables, so this should be followed by [CopyElision].
 *
 * @param maxInlineBlocks The most template elements (blocks and brackets, not counting the function's
 * header) that a single call can be replaced with. This includes any calls inlined into the
 * function's own code, but not any `a = phantom()`.
 * @param maxTemplateBlocks Calls are kept if inlining them would make a template longer than this. Calls inside
 * of loops are inlined first, since they run the most.
 */
class FunctionInlining(
    val maxInlineBlocks: Int,
    val maxTemplateBlocks: Int = Int.MAX_VALUE
) : TemplateOptimization {
    init {
        require(maxInlineBlocks >= 0) { "maxInlineBlocks must not be negative, was $maxInlineBlocks" }
    }

    override fun optimize(data: CodeData, templates: List<CodeData>): List<CodeData> =
        listOf(CodeData(Inliner(templates, Effects(templates)).inlineCalls(data.blocks)))

    override fun optimizeAll(templates: List<CodeData>): List<CodeData> {
        val effects = Effects(templates)
        return templates.map { CodeData(Inliner(templates, effects).inlineCalls(it.blocks)) }
    }

    private inner class Inliner(templates: List<CodeData>, private val effects: Effects) {
        /** Overloads share a name, so it's not possible to tell which one of them is being called. */
        private val functions: Map<String, CodeData> = templates
            .filter { it.blocks.firstOrNull() is Function }
            .groupBy { (it.blocks.first() as Function).data }
            .filterValues { it.size == 1 }
            .mapValues { it.value.single() }

        /** The code to use in place of calls to a function, or null for functions that can't be inlined. */
        private val bodies = mutableMapOf<String, InlineBody?>()

        /** Functions that are being worked on, which are part of a cycle if they are reached again. */
        private val active = mutableSetOf<String>()

        fun inlineCalls(blocks: List<TemplateElement>): List<TemplateElement> {
            val name = (blocks.firstOrNull() as? Function)?.data
            if(name != null && !active.add(name)) return blocks
            try {
                val analysis = TemplateAnalysis.of(blocks, effects) ?: return blocks
                val names = NameAllocator(analysis.lineVars + analysis.reads.flatten())
                val inlined = mutableMapOf<Int, List<TemplateElement>>()
                var size = blocks.size
                for(idx in callsByPriority(analysis)) {
                    val replacement = inline(idx, analysis, names, maxTemplateBlocks - size + 1) ?: continue
                    inlined[idx] = replacement
                    size += replacement.size - 1
                }
                if(inlined.isEmpty()) return blocks
                return blocks.flatMapIndexed { idx, element -> inlined[idx] ?: listOf(element) }
            } finally {
                if(name != null) active.remove(name)
            }
        }

        /** The calls that could be inlined, starting with the ones in the most loops, and then the shortest ones. */
        private fun callsByPriority(analysis: TemplateAnalysis): List<Int> {
            val flow = analysis.flow
            return analysis.blocks.indices
                .filter { idx ->
                    val call = analysis.blocks[idx]
                    call is CallFunction && bodyOf(call.data) != null && !runsOnce(flow, idx)
                }
                .sortedWith(compareBy(
                    { idx -> -generateSequence(flow.enclosingRepeat[idx]) { flow.enclosingRepeat[it] }.takeWhile { it != -1 }.count() },
                    { idx -> bodyOf((analysis.blocks[idx] as CallFunction).data)!!.size }
                ))
        }

        /** Whether this is the call that creates a singleton. There is no point in making a template longer for it. */
        private fun runsOnce(flow: ControlFlow, idx: Int): Boolean {
            val guard = flow.blocks.getOrNull(idx - 3)
            return guard is IfVariable && guard.action == "VarExists" && guard.attribute == "NOT" &&
                    flow.blocks[idx - 2] is Bracket
        }

        private fun inline(
            idx: Int,
            caller: TemplateAnalysis,
            names: NameAllocator,
            maxSize: Int
        ): List<TemplateElement>? {
            val call = caller.blocks[idx] as CallFunction
            val body = bodyOf(call.data) ?: return null
            val code = when {
                !caller.flow.fallsThroughToEnd(idx + 1) -> body.blocks
                // Nothing is left to do after the call, so the function can end the caller as well.
                caller.blocks.first() is Function -> body.tailBlocks
                // Events and processes have nothing to return to.
                else -> body.tailBlocks.map { if(it is Control && it.action == "Return") Control("End", Args.create()) else it }
            } ?: return null
            if(body.unknownNames.any { it in caller.lineVars }) return null

            val arguments = call.args.keys().map { slot ->
                val value = (call.args.lookup(slot) as? ArgsSlot.Singleton)?.value
                if(value == null || value is BlockTag) return null
                value
            }
            val parameters = body.analysis.parameters
            if(arguments.size != parameters.size || parameters.any { it.plural || it.optional }) return null

            val copies = mutableListOf<TemplateElement>()
            val renames = mutableMapOf<String, VariableItem>()
            for([parameter, argument] in parameters.zip(arguments)) {
                if(parameter.name in body.analysis.references && argument is VariableItem) {
                    if(!argument.data.isSafeName() || argument in renames.values) return null
                    if(!argument.isLineVar() && (argument.data in caller.lineVars || body.mayUseShared(argument.data))) {
                        return null
                    }
                    renames[parameter.name] = argument
                } else {
                    val variable = names.next()
                    renames[parameter.name] = variable
                    copies.add(set(variable, argument))
                }
            }
            for(name in body.analysis.lineVars) {
                if(name !in renames) renames[name] = names.next()
            }
            if(copies.size + code.size > maxSize) return null
            // Arguments are always passed, but setting a variable is skipped if nobody is selected.
            if(caller.couldBeEmpty[idx] && copies.any { !effects.isPhantom(it) }) return null
            return copies + code.map { it.replaceLineVars(renames) }
        }

        private fun bodyOf(name: String): InlineBody? {
            if(name in active) return null
            if(name in bodies) return bodies[name]

            val original = functions[name]?.blocks ?: return null
            val body = InlineBody.of(inlineCalls(original), effects)?.takeIf { it.size <= maxInlineBlocks }
                ?: InlineBody.of(original, effects)?.takeIf { it.size <= maxInlineBlocks }
            bodies[name] = body
            return body
        }
    }

    private class NameAllocator(existing: Set<String>) {
        private var last = existing.maxOfOrNull { it.removePrefix("t-").toIntOrNull() ?: 0 } ?: 0

        fun next(): VariableItem = VariableItem("t-${++last}", VariableItem.Scope.LINE)
    }

    /**
     * The code of a function without its header.
     *
     * @param blocks The code, changed so that it can be placed in the middle of other code. Null if that isn't possible.
     * @param tailBlocks The code, for use in places where the caller ends right after it.
     */
    private class InlineBody(
        val analysis: TemplateAnalysis,
        val blocks: List<TemplateElement>?,
        val tailBlocks: List<TemplateElement>
    ) {
        /** Names used in text codes that aren't variables here, but could be in the function this is placed in. */
        val unknownNames: Set<String> = analysis.reads.flatMapTo(mutableSetOf()) { it } - analysis.lineVars

        /** The amount of elements this adds, without the ones that [PhantomElimination] gets rid of. */
        val size: Int = (blocks ?: tailBlocks).count { !analysis.effects.isPhantom(it) }

        /** Whether this could use a game variable in any way other than through a parameter. */
        fun mayUseShared(name: String): Boolean = name in unknownNames || tailBlocks.any { element ->
            element is CallFunction || element.arguments().any {
                it.item is VariableItem && !it.item.isLineVar() && (it.item.data == name || '%' in it.item.data)
            }
        }

        companion object {
            fun of(function: List<TemplateElement>, effects: Effects): InlineBody? {
                val analysis = TemplateAnalysis.of(function, effects) ?: return null
                if(!analysis.lineVars.all { it.isSafeName() }) return null

                // Recursive functions would only have one of their many calls inlined.
                val name = (function.first() as Function).data
                if(function.any { it is CallFunction && it.data == name }) return null

                // Line variables are only cleared by an actual call. If one is used before it is set, it
                // could have a value left over from a previous iteration of a loop around the call.
                if((analysis.liveBefore[0] - analysis.parameters.map { it.name }.toSet()).isNotEmpty()) return null

                if(function.any { it is Control && it.action == "ReturnNTimes" }) return null
                val tail = function.filterIndexed { idx, element ->
                    element !is Function &&
                            (element !is Control || element.action != "Return" || !analysis.flow.fallsThroughToEnd(idx + 1))
                }
                return InlineBody(analysis, lowerReturns(analysis), tail)
            }

            /**
             * Replaces returns with something that continues after the inlined code instead. Returns null
             * if there is no way to do that, which is the case when returning from nested loops.
             */
            private fun lowerReturns(analysis: TemplateAnalysis): List<TemplateElement>? {
                val flow = analysis.flow
                var needsLoop = false

                val body = flow.blocks.flatMapIndexed { idx, element ->
                    val repeat = flow.enclosingRepeat[idx]
                    when {
                        element is Function -> listOf()
                        element !is Control -> listOf(element)
                        element.action != "Return" -> listOf(element)
                        flow.fallsThroughToEnd(idx + 1) -> listOf()
                        repeat == -1 -> {
                            needsLoop = true
                            listOf(stopRepeat())
                        }
                        // Nothing is left to do after the loop, so leaving the loop is enough.
                        flow.fallsThroughToEnd(flow.closeOf(repeat) + 1) -> listOf(stopRepeat())
                        else -> return null
                    }
                }
                if(!needsLoop) return body

                return buildList {
                    add(Repeat("Forever", Args.create()))
                    add(Bracket(Bracket.Direction.OPEN, Bracket.Kind.REPEAT))
                    addAll(body)
                    add(stopRepeat())
                    add(Bracket(Bracket.Direction.CLOSE, Bracket.Kind.REPEAT))
                }
            }

            private fun stopRepeat() = Control("StopRepeat", Args.create())
        }
    }
}

private fun set(variable: VariableItem, value: VarItem) =
    SetVariable("=", args { singleton(variable); singleton(value) })
