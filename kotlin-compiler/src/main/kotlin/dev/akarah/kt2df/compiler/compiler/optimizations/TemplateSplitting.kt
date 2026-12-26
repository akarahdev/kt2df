package dev.akarah.kt2df.compiler.compiler.optimizations

import dev.akarah.kt2df.compiler.codetemplate.CodeData
import dev.akarah.kt2df.compiler.codetemplate.block.Bracket
import dev.akarah.kt2df.compiler.codetemplate.block.CallFunction
import dev.akarah.kt2df.compiler.codetemplate.block.CodeBlock
import dev.akarah.kt2df.compiler.codetemplate.block.Control
import dev.akarah.kt2df.compiler.codetemplate.block.Function
import dev.akarah.kt2df.compiler.codetemplate.block.IfVariable
import dev.akarah.kt2df.compiler.codetemplate.block.SetVariable
import dev.akarah.kt2df.compiler.codetemplate.block.TemplateElement
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.Args
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.DfType
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.args
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.NumberItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.ParameterItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VariableItem
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.EXIT_PREFIX
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.Effects
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.TemplateAnalysis
import java.util.PriorityQueue
import kotlin.math.abs

/**
 * Splits templates that are too long to fit on a plot into multiple functions.
 *
 * Templates are cut between top level statements where possible. Each part ends by calling the next
 * one, which uses the fewest parts possible, with the parts being about the same length:
 *
 *     main:        ..., call main.part2
 *     main.part2:  ..., call main.part3
 *     main.part3:  ...
 *
 * Brackets can't be left open across functions. If a single statement is too long, such as a large
 * loop, code within its brackets is moved into a function that is called in its place.
 *
 * Line variables don't exist outside of the function they were made in, so the ones that are still
 * needed are passed as parameters.
 *
 * This should be the last optimization, since the others could make templates longer again.
 *
 * @param maxLength The length limit of a template, in Minecraft blocks. Every code block and bracket
 * is [ELEMENT_LENGTH] long.
 */
class TemplateSplitting(val maxLength: Int) : TemplateOptimization {
    companion object {
        /** The space that each code block and bracket takes up. */
        const val ELEMENT_LENGTH = 2

        /** Headers have 27 slots, of which the last two are used for the hint and the "Is Hidden" tag. */
        private const val MAX_PARAMETERS = 25

        /** Any less than this, and there might not be enough space for the code that connects the parts. */
        private const val MIN_ELEMENTS = 20
    }

    private val maxElements = maxLength / ELEMENT_LENGTH

    init {
        require(maxElements >= MIN_ELEMENTS) {
            "maxLength must be at least ${MIN_ELEMENTS * ELEMENT_LENGTH}, was $maxLength"
        }
    }

    override fun optimize(data: CodeData, templates: List<CodeData>): List<CodeData> =
        optimize(data, templates, functionNames(templates))

    override fun optimizeAll(templates: List<CodeData>): List<CodeData> {
        // Several templates can have the same name, such as ones for the same event.
        val takenNames = functionNames(templates)
        return templates.flatMap { optimize(it, templates, takenNames) }
    }

    private fun functionNames(templates: List<CodeData>): MutableSet<String> =
        templates.mapNotNullTo(mutableSetOf()) { (it.blocks.firstOrNull() as? Function)?.data }

    private fun optimize(data: CodeData, templates: List<CodeData>, takenNames: MutableSet<String>): List<CodeData> {
        if(data.blocks.size <= maxElements) return listOf(data)
        val result = Splitter(data, templates, takenNames).split()
        check(result.all { it.blocks.size <= maxElements }) { "Split template is still longer than $maxLength" }
        return result
    }

    private inner class Splitter(
        data: CodeData,
        private val templates: List<CodeData>,
        private val takenNames: MutableSet<String>
    ) {
        private var blocks = data.blocks
        private val extracted = mutableListOf<CodeData>()
        private var analysis = analyze()

        /** The amount of control blocks before each element. */
        private var controls = countControls()

        private fun countControls() = IntArray(blocks.size + 1).also {
            for([idx, element] in blocks.withIndex()) it[idx + 1] = it[idx] + if(element is Control) 1 else 0
        }

        private val name = (blocks.first() as CodeBlock).let { it.data() ?: it.action() ?: "template" }
        private var lastPart = 1

        fun split(): List<CodeData> {
            // A part can have this much code next to its header and the call to the next part.
            val maxStatement = maxElements - 2

            while(true) {
                val statements = analysis.flow.statementBoundaries(1, blocks.size).zipWithNext()
                val tooLong = statements.find { [start, end] -> end - start > maxStatement } ?: break
                if(!extractFrom(tooLong.first, tooLong.second, maxStatement)) fail()
            }

            while(blocks.size > maxElements) {
                findCuts(allowSelections = false)?.let { return cutAt(it) + extracted }

                // Too many variables are in use at once to pass them all to the next part. Code that is
                // moved out of the middle only needs the variables that it uses itself.
                if(extractFrom(0, blocks.size, maxElements, allowSelections = false)) continue

                findCuts(allowSelections = true)?.let { return cutAt(it) + extracted }
                if(!extractFrom(0, blocks.size, maxElements)) fail()
            }
            return listOf(CodeData(blocks)) + extracted
        }

        private fun fail(): Nothing = error("Can't split $name into templates of length $maxLength")

        private fun analyze() = TemplateAnalysis.of(blocks, Effects(templates + extracted))
            ?: error("Can't split a template with malformed brackets or dynamic line variables")

        private fun nextName(): String {
            while(true) {
                val candidate = "$name.part${++lastPart}"
                if(takenNames.add(candidate)) return candidate
            }
        }

        /** The parameters that a function needs to run the code between [start] and [end] in place of this template. */
        private fun parametersFor(start: Int, end: Int): List<ParameterItem> {
            val range = start..<end
            val liveAfter = range.flatMap { idx -> analysis.flow.successors[idx].filter { it !in range } }
                .flatMapTo(mutableSetOf()) { analysis.liveBefore[it] }

            val writes = range.flatMapTo(linkedSetOf()) { analysis.writes[it] }
            val reads = range.flatMapTo(linkedSetOf()) { analysis.reads[it] }
            val liveBefore = analysis.liveBefore[start]
            val outputs = writes intersect (liveAfter + liveBefore)
            val inputs = (reads intersect liveBefore intersect analysis.lineVars) - outputs - analysis.aliases
            // These have to stay connected to the variable they are an alias of.
            val aliases = (reads intersect analysis.aliases) - outputs

            return (outputs + aliases).map { ParameterItem(it, DfType.VARIABLE) } + inputs.map { ParameterItem(it, DfType.ANY) }
        }

        private fun callWith(name: String, parameters: List<ParameterItem>) = CallFunction(name, args {
            parameters.forEach { singleton(it.name, lineVar(it.name)) }
        })

        /** For each element, the size of `parametersFor(it, blocks.size)`, found in a single pass from the end. */
        private fun suffixParameterCounts(): IntArray {
            val counts = IntArray(blocks.size)
            val writes = mutableSetOf<String>()
            val reads = mutableSetOf<String>()
            val liveAtEnd = mutableSetOf<String>()
            for(idx in blocks.indices.reversed()) {
                writes.addAll(analysis.writes[idx])
                reads.addAll(analysis.reads[idx])
                if(blocks.size in analysis.flow.successors[idx]) liveAtEnd.addAll(analysis.liveBefore[blocks.size])
                val live = analysis.liveBefore[idx]
                fun isOutput(name: String) = name in writes && (name in live || name in liveAtEnd)
                counts[idx] = liveAtEnd.count { it in writes && it !in live } +
                        analysis.aliases.count { it in reads && !isOutput(it) } +
                        live.count { it in writes || it in reads && it in analysis.lineVars && it !in analysis.aliases }
            }
            return counts
        }

        // ---- cutting between top level statements ----

        /**
         * Finds where to cut the template, using as few parts as possible, and then making the longest
         * part as short as possible.
         */
        private fun findCuts(allowSelections: Boolean): List<Int>? {
            val boundaries = analysis.flow.statementBoundaries(1, blocks.size)
            val counts = suffixParameterCounts()
            val cuttable = boundaries.filter {
                it == 1 || it == blocks.size ||
                        (allowSelections || !analysis.selectionBefore[it]) &&
                        counts[it] <= MAX_PARAMETERS
            }

            var best = findCuts(cuttable, maxElements) ?: return null
            var low = 1
            var high = maxElements
            while(low < high) {
                val limit = (low + high) / 2
                val cuts = findCuts(cuttable, limit)
                if(cuts != null && cuts.size == best.size) {
                    best = cuts
                    high = limit
                } else {
                    low = limit + 1
                }
            }
            return best
        }

        /** Finds the fewest cuts so that no part has more than [limit] elements, or null if that isn't possible. */
        private fun findCuts(cuttable: List<Int>, limit: Int): List<Int>? {
            val cuts = mutableListOf<Int>()
            var start = cuttable.first()
            while(1 + blocks.size - start > limit) {
                // Going as far as possible each time always results in the fewest parts.
                val next = cuttable.lastOrNull { it < blocks.size && 1 + it - start + 1 <= limit } ?: return null
                if(next <= start) return null
                cuts.add(next)
                start = next
            }
            return cuts
        }

        private fun cutAt(cuts: List<Int>): List<CodeData> {
            val names = cuts.map { nextName() }
            val parameters = cuts.map { parametersFor(it, blocks.size) }
            val starts = listOf(1) + cuts
            val ends = cuts + blocks.size

            return starts.indices.map { part ->
                CodeData(buildList {
                    add(if(part == 0) blocks.first() else Function(names[part - 1], parameters[part - 1]))
                    addAll(blocks.subList(starts[part], ends[part]))
                    if(part < cuts.size) add(callWith(names[part], parameters[part]))
                })
            }
        }

        // ---- moving code from within brackets ----

        /**
         * Code that could be moved into its own function. That function can't exit from loops or functions
         * around the call, so if the code does that, the caller has to be told to do it instead.
         */
        private inner class Region(val start: Int, val end: Int) {
            val exits: List<Int> = if(controls[start] == controls[end]) listOf() else (start..<end).filter { idx ->
                val element = blocks[idx]
                element is Control && when(element.action) {
                    "Return", "ReturnNTimes" -> true
                    "StopRepeat", "Skip" -> analysis.flow.enclosingRepeat[idx] !in start..<end
                    else -> false
                }
            }
            val exitActions: List<String> =
                if(exits.isEmpty()) listOf() else exits.map { (blocks[it] as Control).action }.distinct()

            val size = end - start

            /** The header, and setting the exit variable at the start and before each exit. */
            val functionSize = 1 + size + if(exits.isEmpty()) 0 else 1 + exits.size

            /** The call, and an if with an exit inside of its brackets for each kind of exit. */
            val saved = size - (1 + 4 * exitActions.size)

            val cutsSelection = analysis.selectionBefore[start] || analysis.selectionBefore[end]

            /** The function couldn't tell its caller about an exit if setting the variable for it is skipped. */
            val losesExit = exits.isNotEmpty() && (analysis.couldBeEmpty[start] || exits.any { analysis.couldBeEmpty[it] })

            val parameters by lazy { parametersFor(start, end) }

            val parameterCount get() = parameters.size + if(exits.isEmpty()) 0 else 1
        }

        /** A region along with how good of a choice it is. The best one comes first. */
        private inner class Candidate(
            val region: Region,
            val group: Int,
            val cost: Int,
            val imbalance: Int,
            val order: Int
        ) : Comparable<Candidate> {
            override fun compareTo(other: Candidate): Int = when {
                group != other.group -> group.compareTo(other.group)
                cost != other.cost -> cost.compareTo(other.cost)
                imbalance != other.imbalance -> imbalance.compareTo(other.imbalance)
                else -> order.compareTo(other.order)
            }
        }

        /**
         * Moves parts of the code between [start] and [end] into functions, to get it closer to [target] elements.
         *
         * This moves multiple parts at once, since analyzing the template again after each one is slow. Every time,
         * it only goes about half of the way, because there might be a better way to split what is left by then.
         */
        private fun extractFrom(start: Int, end: Int, target: Int, allowSelections: Boolean = true): Boolean {
            val length = end - start
            val excess = length - target
            // There are a lot of regions, and usually one of the first few can be used, so they aren't fully sorted.
            val candidates = PriorityQueue<Candidate>()
            for([order, region] in regionsIn(start, end).withIndex()) {
                if(region.saved <= 0 || region.functionSize > maxElements || "ReturnNTimes" in region.exitActions) continue
                if(!allowSelections && region.cutsSelection) continue
                // If moving one region is enough, split evenly. Otherwise, move as much as possible.
                val isEnough = region.saved >= excess
                candidates.add(Candidate(
                    region,
                    group = (if(region.losesExit) 4 else 0) + (if(region.cutsSelection) 2 else 0) + (if(isEnough) 0 else 1),
                    cost = if(isEnough) region.exitActions.size else -region.saved,
                    imbalance = abs(length - 2 * region.size),
                    order
                ))
            }
            val chosen = mutableListOf<Region>()
            var saved = 0
            while(chosen.isEmpty() || 2 * saved < excess) {
                val region = (candidates.poll() ?: break).region
                if(chosen.any { region.start < it.end && it.start < region.end }) continue
                if(region.parameterCount > MAX_PARAMETERS) continue
                chosen.add(region)
                saved += region.saved
            }
            if(chosen.isEmpty()) return false

            extract(chosen)
            return true
        }

        private fun regionsIn(start: Int, end: Int): Sequence<Region> = sequence {
            val bodies = mutableListOf<Pair<Int, Int>>()
            if(start == 0) bodies.add(1 to end)
            for(idx in start..<end) {
                val element = blocks[idx]
                if(element is Bracket && element.direction == Bracket.Direction.OPEN) {
                    bodies.add(idx + 1 to analysis.flow.closeOf(idx - 1))
                }
            }

            for([bodyStart, bodyEnd] in bodies) {
                val boundaries = analysis.flow.statementBoundaries(bodyStart, bodyEnd)
                for([idx, regionStart] in boundaries.withIndex()) {
                    for(next in idx + 1..<boundaries.size) {
                        val regionEnd = boundaries[next]
                        if(regionEnd - regionStart >= maxElements) break
                        yield(Region(regionStart, regionEnd))
                    }
                }
            }
        }

        /** Moves each of the regions into its own function. They must not overlap. */
        private fun extract(regions: List<Region>) {
            // Moving code doesn't change which variables the code around it needs, so the regions don't affect each other.
            val calls = regions.sortedBy { it.start }.map { it to moveToFunction(it) }
            blocks = buildList {
                var position = 0
                for([region, call] in calls) {
                    addAll(blocks.subList(position, region.start))
                    addAll(call)
                    position = region.end
                }
                addAll(blocks.subList(position, blocks.size))
            }
            analysis = analyze()
            controls = countControls()
        }

        /** Makes a function out of the region, and returns the code that takes its place. */
        private fun moveToFunction(region: Region): List<TemplateElement> {
            val function = nextName()
            val exitVariable = lineVar("$EXIT_PREFIX$lastPart")
            val parameters = region.parameters +
                    if(region.exits.isEmpty()) listOf() else listOf(ParameterItem(exitVariable.data, DfType.VARIABLE))

            fun setExit(value: Int) = SetVariable("=", args {
                singleton(exitVariable)
                singleton(NumberItem("$value"))
            })

            extracted.add(CodeData(buildList {
                add(Function(function, parameters))
                if(region.exits.isNotEmpty()) add(setExit(0))
                for(idx in region.start..<region.end) {
                    if(idx in region.exits) {
                        add(setExit(1 + region.exitActions.indexOf((blocks[idx] as Control).action)))
                        add(Control("Return", Args.create()))
                    } else {
                        add(blocks[idx])
                    }
                }
            }))

            return buildList {
                add(callWith(function, parameters))
                for([idx, action] in region.exitActions.withIndex()) {
                    add(IfVariable("=", args {
                        singleton(exitVariable)
                        plural(NumberItem("${idx + 1}"))
                    }))
                    add(Bracket(Bracket.Direction.OPEN, Bracket.Kind.NORMAL))
                    add(Control(action, Args.create()))
                    add(Bracket(Bracket.Direction.CLOSE, Bracket.Kind.NORMAL))
                }
            }
        }
    }
}

private fun lineVar(name: String) = VariableItem(name, VariableItem.Scope.LINE)
