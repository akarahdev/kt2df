package dev.akarah.kt2df.compiler.compiler.optimizations

import dev.akarah.kt2df.compiler.codetemplate.CodeData
import dev.akarah.kt2df.compiler.codetemplate.block.Bracket
import dev.akarah.kt2df.compiler.codetemplate.block.CallFunction
import dev.akarah.kt2df.compiler.codetemplate.block.Else
import dev.akarah.kt2df.compiler.codetemplate.block.IfVariable
import dev.akarah.kt2df.compiler.codetemplate.block.Repeat
import dev.akarah.kt2df.compiler.codetemplate.block.SetVariable
import dev.akarah.kt2df.compiler.codetemplate.block.TemplateElement
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.ArgsSlot
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.DfType
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.args
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.BlockTag
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.NumberItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.StringItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VarItem
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.Access
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.Argument
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.Effects
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.RANGE
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.TemplateAnalysis
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.arguments
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.isLineVar
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.isSafeName
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.isWhile
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.map
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.mapText
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.mapTextReferences
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.needsTarget

/**
 * Moves the work of Set Variable blocks into text codes, so that
 *
 *     t-1 = GetDictValue(local-p, "x")
 *     t-2 = t-1 + 1
 *     t-3 = t-2 x local-a
 *     SendMessage(t-3)
 *
 * becomes
 *
 *     SendMessage(%math(%math(%entry(local-p,x)+1)*%var(local-a)))
 *
 * A block is only promoted if nothing changes its inputs before its result is used. Text codes take a lot less
 * time than a block, so a result can also be calculated again for every use, as long as there are only a few.
 * The operands of arithmetic blocks are assumed to be numbers.
 *
 * Values with text codes can't be forwarded by [CopyElision], so this should run after it.
 *
 * @param maxTextLength Values are not promoted if that would create a text longer than this.
 * @param convertArithmetic Whether to also turn the remaining arithmetic blocks into `x = %math(...)`, which is
 * faster. Other optimizations don't recognize these as arithmetic, so this should be one of the last things to do.
 */
class TextCodePromotion(
    private val maxTextLength: Int = 256,
    private val convertArithmetic: Boolean = false
) : TemplateOptimization {
    private enum class Kind {
        /** `%math` only calculates inside of number items. Everywhere else, it joins its operands. */
        MATH,

        /** A number that works in any kind of text. */
        NUMBER,

        /** A value taken out of a list or dictionary. It can have any type, but turns into text wherever it's used. */
        ELEMENT,

        STRING
    }

    private class Promoted(val kind: Kind, val text: String)

    override fun optimize(data: CodeData, templates: List<CodeData>): List<CodeData> =
        listOf(optimize(data, Effects(templates).let { Program(it, plainFields(templates, it)) }))

    override fun optimizeAll(templates: List<CodeData>): List<CodeData> {
        val effects = Effects(templates)
        val program = Program(effects, plainFields(templates, effects))
        return templates.map { optimize(it, program) }
    }

    /** @property plainFields Keys of dictionaries that only ever hold strings and numbers. */
    private class Program(val effects: Effects, val plainFields: Set<String>)

    private fun optimize(data: CodeData, program: Program): CodeData {
        var blocks = data.blocks
        while(true) {
            val analysis = TemplateAnalysis.of(blocks, program.effects) ?: return CodeData(blocks)
            blocks = promote(analysis, program.plainFields)
                ?: return CodeData(if(convertArithmetic) blocks.map { toMath(it) } else blocks)
        }
    }

    private fun toMath(element: TemplateElement): TemplateElement {
        if(element !is SetVariable || element.action !in setOf("+", "-", "x", "/")) return element
        val arguments = element.arguments()
        // It's not clear if a negative number can follow an operator.
        if(arguments.any { (it.item as? NumberItem)?.data?.startsWith("-") == true }) return element
        val value = arithmetic(element)?.takeIf { it.text.length <= maxTextLength } ?: return element
        return SetVariable("=", args {
            singleton(arguments.first { it.index == 0 }.item)
            singleton(NumberItem(value.text))
        })
    }

    /** Promotes as many blocks as possible at once, as long as they don't affect each other. */
    private fun promote(analysis: TemplateAnalysis, plainFields: Set<String>): List<TemplateElement>? {
        val replaced = mutableMapOf<Int, TemplateElement?>()
        for([idx, element] in analysis.blocks.withIndex()) {
            if(idx in replaced) continue
            val target = analysis.effects.pureTarget(element) ?: continue
            if(target in analysis.aliases) continue
            val uses = findUses(analysis, idx, target) ?: continue
            if(uses.any { it in replaced }) continue
            val value = promote(analysis, element as SetVariable, plainFields) ?: continue
            val isPlain = value.kind != Kind.ELEMENT || isPlain(analysis, target, plainFields)
            val results = uses.map { substitute(analysis, analysis.blocks[it], target, value, isPlain) ?: continue }
            if(!isWorthRepeating(value, results.sumOf { it.uses })) continue
            replaced[idx] = null
            for([use, result] in uses.zip(results)) replaced[use] = result.element
        }
        if(replaced.isEmpty()) return null
        return analysis.blocks.withIndex().mapNotNull { [idx, element] -> if(idx in replaced) replaced[idx] else element }
    }

    /** The blocks that use the value [target] is given at [start], if the value can be calculated there instead. */
    private fun findUses(analysis: TemplateAnalysis, start: Int, target: String): List<Int>? {
        val flow = analysis.flow
        val blocks = analysis.blocks
        val mentions = analysis.mentions[target].orEmpty()
        val scopeEnd = flow.scopeEnd(start)
        val uses = mutableListOf<Int>()
        for(position in mentions.binarySearch(start) + 1..<mentions.size) {
            val use = mentions[position]
            // Every use has to come after this block, without being repeated more often than it.
            if(use >= scopeEnd || flow.enclosingRepeat[use] != flow.enclosingRepeat[start]) break
            if(target !in analysis.reads[use]) break
            uses.add(use)
            if(uses.size > MAX_USES || target in analysis.writes[use]) break
        }
        if(uses.isEmpty() || uses.size > MAX_USES || !areOnlyUses(analysis, start, target, uses)) return null

        // The value wouldn't have changed if nobody is selected, so it can only be used by what is skipped as well.
        if(analysis.couldBeEmpty[start]) {
            if(uses.any { !blocks[it].needsTarget() }) return null
            if((start..uses.last()).any { analysis.effects.selections.changesSelection(blocks[it]) }) return null
        }

        val inputs = analysis.reads[start]
        fun changesInputs(idx: Int) = analysis.writes[idx].any { it in inputs }
        if((start + 1..<uses.last()).any { changesInputs(it) }) return null
        for(use in uses) {
            val loop = blocks[use] as? Repeat ?: continue
            // These might look at their arguments again after the loop has changed something.
            if(loop.isWhile() || (use..flow.closeOf(use)).any { changesInputs(it) }) return null
        }
        return uses
    }

    /** Whether the value of [target] after [start] can't reach anything except for [uses]. */
    private fun areOnlyUses(analysis: TemplateAnalysis, start: Int, target: String, uses: List<Int>): Boolean {
        val seen = mutableSetOf<Int>()
        val queue = ArrayDeque(analysis.flow.successors[start].toList())
        while(queue.isNotEmpty()) {
            val idx = queue.removeLast()
            if(target !in analysis.liveBefore[idx] || !seen.add(idx)) continue
            if(idx == analysis.flow.end || idx !in uses && target in analysis.reads[idx]) return false
            if(target in analysis.overwrites(idx)) continue
            analysis.flow.successors[idx].forEach { queue.add(it) }
        }
        return true
    }

    // ---- turning blocks into text codes ----

    private fun promote(analysis: TemplateAnalysis, block: SetVariable, plainFields: Set<String>): Promoted? {
        // A single item could stand for a whole list of values in here.
        if(block.args.keys().any { block.args.lookup(it) !is ArgsSlot.Singleton && block.args.lookup(it) !is ArgsSlot.Plural }) {
            return null
        }
        val tags = block.arguments().map { it.item }.filterIsInstance<BlockTag>()
        val items = block.arguments().filter { it.index != null && it.index > 0 }.map { it.item }
        fun hasTag(tag: String, option: String) = tags.all { it.tag == tag && it.option == option && it.variable == null }

        val promoted = when(block.action) {
            "+", "-", "x", "/" -> arithmetic(block)
            "RandomNumber" -> {
                val bounds = items.map { (it as? NumberItem)?.data?.takeIf(INTEGER::matches) ?: return null }
                if(bounds.size != 2 || !hasTag("Rounding Mode", "Whole number")) return null
                Promoted(Kind.NUMBER, "%random(${bounds[0]},${bounds[1]})")
            }
            "GetDictValue" -> {
                val [dict, key] = items.takeIf { it.size == 2 } ?: return null
                val name = nameOf(dict) ?: return null
                if(key !is StringItem || key.data.isEmpty() || !key.data.isSafeName()) return null
                Promoted(Kind.ELEMENT, "%entry($name,${key.data})")
            }
            "GetListValue" -> {
                val [list, index] = items.takeIf { it.size == 2 } ?: return null
                val name = nameOf(list) ?: return null
                val number = when(index) {
                    is NumberItem if '%' !in index.data -> index.data.takeIf(INTEGER::matches)
                    else -> operand(index)
                } ?: return null
                // It's not clear if arithmetic works in here, since this could end up in a string.
                if("%math(" in number) return null
                Promoted(Kind.ELEMENT, "%index($name,$number)")
            }
            "String" -> if(hasTag("Text Value Merging", "No spaces")) string(analysis, items, plainFields) else null
            else -> null
        }
        return promoted?.takeIf { it.text.length <= maxTextLength }
    }

    private fun arithmetic(block: SetVariable): Promoted? {
        if(block.args.keys().any { block.args.lookup(it) !is ArgsSlot.Singleton && block.args.lookup(it) !is ArgsSlot.Plural }) {
            return null
        }
        val tags = block.arguments().map { it.item }.filterIsInstance<BlockTag>()
        val items = block.arguments().filter { it.index != null && it.index > 0 }.map { it.item }
        return when(block.action) {
            // The remainder is left out, since `%math` could treat negative numbers in another way.
            "+", "-", "x" -> if(tags.isEmpty()) math(block.action, items) else null
            // `%round` rounds towards zero, so it can't replace the other division mode.
            "/" if tags.all { it.tag == "Division Mode" && it.option == "Default" && it.variable == null } -> math("/", items)
            else -> null
        }
    }

    /** `%math` goes from left to right, just like the blocks do with their arguments. */
    private fun math(action: String, items: List<VarItem>): Promoted? {
        if(items.size < 2) return null
        val operator = if(action == "x") "*" else action
        val operands = items.map { operand(it) ?: return null }
        return Promoted(Kind.MATH, "%math(${operands.joinToString(operator)})")
    }

    private fun operand(item: VarItem): String? = when(item) {
        is NumberItem -> item.data.takeIf { DECIMAL.matches(it) || isSingleCode(it) }
        else -> nameOf(item)?.let { "%var($it)" }
    }

    private fun string(analysis: TemplateAnalysis, items: List<VarItem>, plainFields: Set<String>): Promoted? {
        val text = items.map { item ->
            when(item) {
                // Joining the halves of a tag or a text code must not create one.
                is StringItem -> item.data.takeIf { text ->
                    hasOnlyKnownCodes(text) && "%math(" !in text && text.count { it == '<' } == text.count { it == '>' }
                }
                is NumberItem -> item.data.takeIf(INTEGER::matches)
                else -> nameOf(item)?.takeIf { isPlain(analysis, it, plainFields) }?.let { "%var($it)" }
            } ?: return null
        }.joinToString("")
        return if(text.isEmpty()) null else Promoted(Kind.STRING, text)
    }

    /** Whether a variable only ever holds strings and numbers. Other values might look different inside of a text. */
    private fun isPlain(analysis: TemplateAnalysis, name: String, plainFields: Set<String>): Boolean {
        if(name in analysis.references) return false
        val parameter = analysis.parameters.find { it.name == name }
        if(parameter != null && (parameter.plural || parameter.type != DfType.STRING && parameter.type != DfType.NUMBER)) {
            return false
        }
        return analysis.mentions[name].orEmpty().filter { name in analysis.writes[it] }.all { idx ->
            val element = analysis.blocks[idx]
            val copied = analysis.effects.copy(element)?.second
            copied is StringItem || copied is NumberItem || element is SetVariable && element.action in PLAIN_RESULTS ||
                    element is Repeat && element.action == RANGE ||
                    element is SetVariable && element.action == "GetDictValue" && constantKey(element, 2) in plainFields
        }
    }

    /** Fields that aren't set at all are 0, so only the values that are put into them matter. */
    private fun plainFields(templates: List<CodeData>, effects: Effects): Set<String> {
        val writes = mutableListOf<Triple<String, TemplateAnalysis?, VarItem>>()
        for(data in templates) {
            val setters = data.blocks.filterIsInstance<SetVariable>()
            // It isn't clear which fields these write to.
            if(setters.any { it.action in UNKNOWN_KEYS || it.action == "CreateDict" && it.arguments().size > 1 }) return setOf()
            val fields = setters.filter { it.action == "SetDictValue" }
            if(fields.isEmpty()) continue
            val analysis = TemplateAnalysis.of(data.blocks, effects)
            for(field in fields) {
                val key = constantKey(field, 1) ?: return setOf()
                val value = field.arguments().find { it.index == 2 }?.item ?: return setOf()
                writes.add(Triple(key, analysis, value))
            }
        }

        // Fields can be copied from each other, so knowing one of them can help with the next.
        var plain = setOf<String>()
        while(true) {
            val next = writes.groupBy { it.first }.filterValues { values ->
                values.all { [_, analysis, value] ->
                    value is StringItem || value is NumberItem ||
                            value.isLineVar() && analysis != null && isPlain(analysis, value.data, plain)
                }
            }.keys
            if(next == plain) return plain
            plain = next
        }
    }

    private fun constantKey(element: SetVariable, index: Int): String? =
        (element.arguments().find { it.index == index }?.item as? StringItem)?.data?.takeIf { '%' !in it }

    private fun nameOf(item: VarItem): String? =
        if(item.isLineVar() && item.data.isSafeName()) item.data else null

    // ---- using the text codes ----

    private class Substituted(val element: TemplateElement, val uses: Int)

    /**
     * Replaces every usage of [name], or returns null if there is one that has to stay a variable.
     *
     * @param isPlain Whether the value is known to be a string or number.
     */
    private fun substitute(
        analysis: TemplateAnalysis,
        element: TemplateElement,
        name: String,
        value: Promoted,
        isPlain: Boolean
    ): Substituted? {
        // Other blocks could roll a new number for each of their targets.
        if("%random(" in value.text && element !is SetVariable && element !is CallFunction) return null

        val code = "%var($name)"
        var uses = 0
        var valid = true

        fun substituteText(text: String, isNumber: Boolean): String {
            val count = text.split(code).size - 1
            // Other codes need the variable itself, such as `%entry(name,key)`.
            mapTextReferences(text.replace(code, "")) { if(it == name) valid = false; it }
            if(count == 0) return text
            uses += count
            if(value.kind == Kind.STRING || value.kind == Kind.MATH && !isNumber) valid = false
            return text.replace(code, value.text).also { if(it.length > maxTextLength) valid = false }
        }

        val result = element.map({ substituteText(it, false) }) { argument ->
            val item = argument.item
            when {
                item.isLineVar() && item.data == name -> when(analysis.effects.access(element, argument)) {
                    Access.WRITE -> item
                    Access.READ -> {
                        uses++
                        when(value.kind) {
                            Kind.MATH, Kind.NUMBER -> NumberItem(value.text)
                            Kind.STRING -> StringItem(value.text)
                            Kind.ELEMENT -> {
                                if(isPlain && takesText(element, argument)) StringItem(value.text) else {
                                    if(!takesNumber(element, argument)) valid = false
                                    NumberItem(value.text)
                                }
                            }
                        }
                    }
                    else -> item.also { valid = false }
                }
                item is BlockTag && item.variable?.data == name -> item.also { valid = false }
                item is NumberItem -> NumberItem(substituteText(item.data, true))
                item is StringItem -> StringItem(substituteText(item.data, false))
                else -> item.also { if(refersTo(it, name)) valid = false }
            }
        }
        return if(valid && uses > 0) Substituted(result, uses) else null
    }

    /**
     * Whether calculating a value for every use is faster than storing it. The times were measured in-game, and are
     * in steps of about 0.01 microseconds. Setting a variable takes 6 of them, on top of the value itself.
     */
    private fun isWorthRepeating(value: Promoted, uses: Int): Boolean {
        if(uses == 1) return true
        if("%random(" in value.text) return false
        val time = SLOW_CODE.findAll(value.text).count() * 3 + FAST_CODE.findAll(value.text).count()
        return time * (uses - 1) < 6
    }

    /** Whether the text of an item, such as the name of a variable, refers to a variable. */
    private fun refersTo(item: VarItem, name: String): Boolean {
        var found = false
        item.mapText { text -> mapTextReferences(text) { if(it == name) found = true; it } }
        return found
    }

    /** Whether the block turns this argument into text, no matter if it is given a string or a number. */
    private fun takesText(element: TemplateElement, argument: Argument): Boolean =
        element is SetVariable && element.action in setOf("String", "StyledText") && argument.index != null && argument.index > 0

    /** Whether the block turns this argument into a number, no matter what it is given. */
    private fun takesNumber(element: TemplateElement, argument: Argument): Boolean = when(element) {
        is SetVariable -> element.action in ARITHMETIC || element.action == "GetListValue" && argument.index == 2
        is IfVariable -> element.action in setOf("<", "<=", ">", ">=")
        else -> false
    }

    private companion object {
        const val MAX_USES = 3

        val INTEGER = Regex("-?[1-9][0-9]*|0")
        val SLOW_CODE = Regex("%(?:entry|index)\\(")
        val FAST_CODE = Regex("%(?:var|math)\\(")

        /** Set Variable actions that could put values into a dictionary without it being clear which keys are used. */
        val UNKNOWN_KEYS = setOf("AppendDict", "JsonToValue")

        val DECIMAL = Regex("-?[0-9]+(\\.[0-9]+)?")

        val ARITHMETIC = setOf("+", "-", "x", "/", "%", "+=", "-=")

        /** Actions that always result in a number or a string. */
        val PLAIN_RESULTS = setOf("+", "-", "x", "/", "%", "RandomNumber", "String", "StringLength")

        /** Codes whose value only depends on line variables, as long as those have a fixed name. */
        val KNOWN_CODE = Regex("%(?:(?:var|index|entry)\\([^%(),]+(?=[,)])|math\\(|random\\()")

        fun hasOnlyKnownCodes(text: String) = '%' !in KNOWN_CODE.replace(text, "")

        /** Whether the text is a single text code from start to end. */
        fun isSingleCode(text: String): Boolean {
            if(KNOWN_CODE.find(text)?.range?.first != 0 || !hasOnlyKnownCodes(text)) return false
            var depth = 0
            for([idx, char] in text.withIndex()) {
                if(char == '(') depth++
                if(char == ')' && --depth == 0) return idx == text.length - 1
            }
            return false
        }
    }
}
