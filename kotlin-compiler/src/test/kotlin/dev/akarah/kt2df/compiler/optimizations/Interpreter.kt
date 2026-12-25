package dev.akarah.kt2df.compiler.optimizations

import dev.akarah.kt2df.compiler.codetemplate.CodeData
import dev.akarah.kt2df.compiler.codetemplate.block.Bracket
import dev.akarah.kt2df.compiler.codetemplate.block.CallFunction
import dev.akarah.kt2df.compiler.codetemplate.block.Control
import dev.akarah.kt2df.compiler.codetemplate.block.Else
import dev.akarah.kt2df.compiler.codetemplate.block.Function
import dev.akarah.kt2df.compiler.codetemplate.block.IfVariable
import dev.akarah.kt2df.compiler.codetemplate.block.PlayerAction
import dev.akarah.kt2df.compiler.codetemplate.block.Repeat
import dev.akarah.kt2df.compiler.codetemplate.block.SelectObject
import dev.akarah.kt2df.compiler.codetemplate.block.SetVariable
import dev.akarah.kt2df.compiler.codetemplate.block.TemplateElement
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.Args
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.ArgsSlot
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.DfType
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.BlockTag
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.GameValueItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.LocationItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.NumberItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.PhantomItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.StringItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VarItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VariableItem

/**
 * Runs templates, supporting just enough of DiamondFire to check that optimizations don't change
 * what a program does. The output is everything passed to a player action,
 * along with the selection it was used on.
 *
 * @param aliasReferences Whether reference parameters share their storage with the caller's variable,
 * instead of being copied back once the function returns. Optimized code should work with either.
 */
class Interpreter(templates: List<CodeData>, private val aliasReferences: Boolean, private val maxSteps: Int = 200_000) {
    class OutOfSteps : RuntimeException()

    private class Cell(var value: Any = 0.0)
    private enum class Exit { STOP, SKIP, RETURN }

    private val functions = templates.associateBy { (it.blocks.first() as Function).data }
    private val shared = sortedMapOf<String, Cell>()
    private val output = mutableListOf<String>()
    private var steps = 0

    /** Functions share this with their caller. */
    private var selection: String? = null

    fun run(function: String): List<String> {
        call(function, listOf(), mutableMapOf())
        // Passing a variable by reference creates it, which can't be told apart from an unset one by its value.
        return output + shared.filter { it.value.value != 0.0 }.map { "${it.key} = ${it.value.value}" }
    }

    private fun call(name: String, args: List<VarItem>, caller: MutableMap<String, Cell>) {
        val blocks = functions[name]?.blocks ?: return
        val line = mutableMapOf<String, Cell>()
        val parameters = (blocks.first() as Function).args
        check(parameters.size == args.size) { "Wrong number of arguments for $name" }

        for([parameter, arg] in parameters.zip(args)) {
            line[parameter.name] = if(parameter.type == DfType.VARIABLE && aliasReferences) {
                cell(arg, caller)
            } else Cell(evaluate(arg, caller))
        }
        execute(blocks, 1, blocks.size, line)
        if(aliasReferences) return
        for([parameter, arg] in parameters.zip(args)) {
            if(parameter.type == DfType.VARIABLE) cell(arg, caller).value = line.getValue(parameter.name).value
        }
    }

    private fun execute(blocks: List<TemplateElement>, start: Int, end: Int, line: MutableMap<String, Cell>): Exit? {
        var idx = start
        while(idx < end) {
            if(++steps > maxSteps) throw OutOfSteps()
            when(val block = blocks[idx]) {
                is IfVariable -> {
                    val close = close(blocks, idx + 1)
                    val hasElse = blocks.getOrNull(close + 1) is Else
                    val elseClose = if(hasElse) close(blocks, close + 2) else close
                    val exit = when {
                        test(block, line) -> execute(blocks, idx + 2, close, line)
                        hasElse -> execute(blocks, close + 3, elseClose, line)
                        else -> null
                    }
                    if(exit != null) return exit
                    idx = elseClose + 1
                    continue
                }
                is Repeat -> {
                    val close = close(blocks, idx + 1)
                    val count = if(block.action == "Forever") Double.MAX_VALUE else number(items(block.args).single(), line)
                    var iteration = 0
                    while(iteration++ < count) {
                        if(++steps > maxSteps) throw OutOfSteps()
                        val exit = execute(blocks, idx + 2, close, line)
                        if(exit == Exit.RETURN) return exit
                        if(exit == Exit.STOP) break
                    }
                    idx = close + 1
                    continue
                }
                is Control -> return when(block.action) {
                    "Return" -> Exit.RETURN
                    "StopRepeat" -> Exit.STOP
                    "Skip" -> Exit.SKIP
                    else -> error("Unsupported control ${block.action}")
                }
                is CallFunction -> call(text(block.data, line), items(block.args), line)
                is SetVariable -> set(block, line)
                is PlayerAction -> {
                    val target = selection?.let { "[$it] " }.orEmpty()
                    output.add(target + items(block.args).joinToString { show(evaluate(it, line)) })
                }
                is SelectObject -> selection = if(block.action == "Reset") null else {
                    items(block.args).joinToString { show(evaluate(it, line)) }
                }
                is Bracket, is Else -> error("Misplaced ${block::class.simpleName} at $idx")
                else -> error("Unsupported block $block")
            }
            idx++
        }
        return null
    }

    private fun close(blocks: List<TemplateElement>, open: Int): Int {
        var depth = 0
        for(idx in open..<blocks.size) {
            val bracket = blocks[idx] as? Bracket
            if(bracket?.direction == Bracket.Direction.OPEN) depth++
            if(bracket?.direction == Bracket.Direction.CLOSE && --depth == 0) return idx
        }
        error("Unclosed bracket at $open")
    }

    private fun set(block: SetVariable, line: MutableMap<String, Cell>) {
        val args = items(block.args)
        val values = args.drop(1)
        val target = cell(args[0], line)
        fun numbers() = values.map { number(it, line) }

        @Suppress("UNCHECKED_CAST")
        fun dict(value: Any) = value as? Map<String, Any> ?: mapOf()

        target.value = when(block.action) {
            "=" -> evaluate(values.single(), line)
            "+=" -> (target.value as? Double ?: 0.0) + if(values.isEmpty()) 1.0 else numbers().sum()
            "+" -> numbers().sum()
            "-" -> numbers().reduce { a, b -> a - b }
            "x" -> numbers().reduce { a, b -> a * b }
            "/" -> numbers().reduce { a, b -> if(b == 0.0) 0.0 else a / b }
            "%" -> numbers().reduce { a, b -> if(b == 0.0) 0.0 else a % b }
            "String" -> values.joinToString("") { show(evaluate(it, line)) }
            "CreateDict" -> mapOf<String, Any>()
            "GetDictValue" -> dict(evaluate(values[0], line))[show(evaluate(values[1], line))] ?: 0.0
            "SetDictValue" -> dict(target.value) + (show(evaluate(values[0], line)) to evaluate(values[1], line))
            "SetAllCoords" -> numbers().joinToString(prefix = "loc(", postfix = ")")
            "GetCoord" -> {
                val tag = block.args.keys().firstNotNullOf { key ->
                    ((block.args.lookup(key) as? ArgsSlot.Singleton)?.value as? BlockTag)?.takeIf { it.tag == "Coordinate" }
                }
                val coords = show(evaluate(values.single(), line)).removeSurrounding("loc(", ")").split(", ")
                coords.getOrNull(listOf("X", "Y", "Z", "Pitch", "Yaw").indexOf(tag.option))?.toDoubleOrNull() ?: 0.0
            }
            "CreateList" -> values.map { evaluate(it, line) }
            "AppendValue" -> (target.value as? List<*> ?: listOf<Any>()) + values.map { evaluate(it, line) }
            else -> error("Unsupported set variable ${block.action}")
        }
    }

    private fun test(block: IfVariable, line: MutableMap<String, Cell>): Boolean {
        val args = items(block.args)
        val result = when(block.action) {
            "=" -> args.drop(1).any { evaluate(it, line) == evaluate(args[0], line) }
            ">" -> number(args[0], line) > number(args[1], line)
            ">=" -> number(args[0], line) >= number(args[1], line)
            "<" -> number(args[0], line) < number(args[1], line)
            "<=" -> number(args[0], line) <= number(args[1], line)
            "VarExists" -> text((args[0] as VariableItem).data, line) in shared
            else -> error("Unsupported if variable ${block.action}")
        }
        return result != (block.attribute == "NOT")
    }

    private fun items(args: Args): List<VarItem> = args.keys().flatMap {
        when(val slot = args.lookup(it)!!) {
            is ArgsSlot.Singleton -> listOf(slot.value)
            is ArgsSlot.PluralListRef -> listOf(slot.value)
            is ArgsSlot.Plural -> slot.values
            is ArgsSlot.Choice -> items(slot.value)
        }
    }.filter { it !is BlockTag }

    private fun cell(item: VarItem, line: MutableMap<String, Cell>): Cell {
        val variable = item as VariableItem
        val scope = if(variable.scope == VariableItem.Scope.LINE) line else shared
        return scope.getOrPut(text(variable.data, line)) { Cell() }
    }

    private fun evaluate(item: VarItem, line: MutableMap<String, Cell>): Any = when(item) {
        is NumberItem -> text(item.data, line).toDouble()
        is StringItem -> text(item.data, line)
        is LocationItem -> listOf(item.x, item.y, item.z, item.pitch, item.yaw).joinToString(prefix = "loc(", postfix = ")")
        is VariableItem -> {
            val name = text(item.data, line)
            (if(item.scope == VariableItem.Scope.LINE) line[name] else shared[name])?.value ?: 0.0
        }
        is PhantomItem -> 0.0
        // Anything that could change the value also changes this.
        is GameValueItem -> "${item.type}(${item.target}, $selection, ${output.size})"
        else -> error("Unsupported item $item")
    }

    private fun number(item: VarItem, line: MutableMap<String, Cell>): Double = evaluate(item, line) as? Double ?: 0.0

    private fun show(value: Any): String = when(value) {
        is Double -> if(value % 1.0 == 0.0) value.toLong().toString() else value.toString()
        else -> value.toString()
    }

    /** Resolves text codes from the inside out. */
    private fun text(text: String, line: MutableMap<String, Cell>): String {
        fun lookup(name: String): Any = (line[name] ?: shared[name])?.value ?: 0.0

        var out = text
        while(true) {
            val start = maxOf(out.lastIndexOf("%var("), out.lastIndexOf("%entry("))
            if(start == -1) return out
            val open = out.indexOf('(', start)
            val end = out.indexOf(')', open)
            val content = out.substring(open + 1, end)
            val value = if(out.startsWith("%var(", start)) lookup(content) else {
                val [name, key] = content.split(",")
                (lookup(name) as? Map<*, *>)?.get(key) ?: 0.0
            }
            out = out.replaceRange(start, end + 1, show(value))
        }
    }
}
