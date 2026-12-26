package dev.akarah.kt2df.compiler.compiler.optimizations

import dev.akarah.kt2df.compiler.codetemplate.CodeData
import dev.akarah.kt2df.compiler.codetemplate.block.SetVariable
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.args
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.NumberItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.StringItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VarItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VariableItem
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.Effects
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.TemplateAnalysis
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.arguments
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.isLineVar
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.isSafeName
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.refersToInText

/**
 * Gives each field of an object its own variable, if the object is never used as a whole, so that
 *
 *     CreateDict(t-1)
 *     SetDictValue(t-1, "name", "a")
 *     GetDictValue(t-2, t-1, "name")
 *
 * becomes
 *
 *     t-1.name = "a"
 *     t-2 = t-1.name
 *
 * This should be followed by [CopyElision], which removes most of these variables again.
 */
object ObjectFlattening : TemplateOptimization {
    override fun optimize(data: CodeData, templates: List<CodeData>): List<CodeData> =
        listOf(optimize(data, Effects(templates)))

    override fun optimizeAll(templates: List<CodeData>): List<CodeData> {
        val effects = Effects(templates)
        return templates.map { optimize(it, effects) }
    }

    private fun optimize(data: CodeData, effects: Effects): CodeData {
        if(data.blocks.none { it is SetVariable && it.action == "CreateDict" }) return data
        val analysis = TemplateAnalysis.of(data.blocks, effects) ?: return data
        val taken = (analysis.lineVars + analysis.reads.flatten()).toMutableSet()

        // For each object, the variables of its fields.
        val objects = mutableMapOf<String, Map<String, VariableItem>>()
        for(name in analysis.lineVars - analysis.parameters.map { it.name }.toSet()) {
            val uses = analysis.mentions[name].orEmpty().map { useOf(analysis, it, name) }
            if(null in uses || Use.Create !in uses) continue
            objects[name] = uses.filterIsInstance<Use.Field>().map { it.key }.distinct().associateWith { key ->
                val candidates = sequenceOf("$name.$key").filter { it.isSafeName() } + generateSequence(1) { it + 1 }.map { "t-$it" }
                VariableItem(candidates.first { taken.add(it) }, VariableItem.Scope.LINE)
            }
        }
        if(objects.isEmpty()) return data

        return CodeData(data.blocks.flatMapIndexed { idx, element ->
            // There is at most one, since storing an object somewhere else uses all of it.
            val name = (analysis.reads[idx] + analysis.writes[idx]).find { it in objects } ?: return@flatMapIndexed listOf(element)
            val fields = objects.getValue(name)
            when(val use = useOf(analysis, idx, name)!!) {
                // Fields that aren't set yet are read as 0. Most of these are dead stores.
                Use.Create -> fields.values.map { set(it, NumberItem("0")) }
                is Use.Get -> listOf(set(use.target, fields.getValue(use.key)))
                is Use.Set -> listOf(set(fields.getValue(use.key), use.value))
            }
        })
    }

    private sealed interface Use {
        data object Create : Use
        sealed interface Field : Use { val key: String }
        class Get(override val key: String, val target: VarItem) : Field
        class Set(override val key: String, val value: VarItem) : Field
    }

    /** How an element uses the object in a variable, or null if it does anything that needs the entire object. */
    private fun useOf(analysis: TemplateAnalysis, idx: Int, name: String): Use? {
        val element = analysis.blocks[idx] as? SetVariable ?: return null
        val items = element.arguments().map { it.item }
        fun isObject(item: VarItem) = item.isLineVar() && item.data == name
        if(items.count { isObject(it) } != 1 || element.refersToInText(name)) return null
        return when(element.action) {
            "CreateDict" if items.size == 1 -> Use.Create
            "GetDictValue" if items.size == 3 && isObject(items[1]) -> keyOf(items[2])?.let { Use.Get(it, items[0]) }
            "SetDictValue" if items.size == 3 && isObject(items[0]) -> keyOf(items[1])?.let { Use.Set(it, items[2]) }
            else -> null
        }
    }

    private fun keyOf(item: VarItem): String? = (item as? StringItem)?.data?.takeIf { '%' !in it }

    private fun set(target: VarItem, value: VarItem) = SetVariable("=", args { singleton(target); singleton(value) })
}
