package dev.akarah.kt2df.compiler.compiler.optimizations

import dev.akarah.kt2df.compiler.codetemplate.CodeData
import dev.akarah.kt2df.compiler.codetemplate.block.CallFunction
import dev.akarah.kt2df.compiler.codetemplate.block.Function
import dev.akarah.kt2df.compiler.codetemplate.block.SetVariable
import dev.akarah.kt2df.compiler.codetemplate.block.TemplateElement
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.StringItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VarItem
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.Effects
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.TemplateAnalysis
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.arguments
import dev.akarah.kt2df.compiler.compiler.optimizations.analysis.isLineVar

/**
 * Replaces virtual calls (`%entry(t-1,__class).name`) with a call to the function they always end up at, which
 * allows [FunctionInlining] to inline it. This is possible if the class of the object is known, or if there is
 * only a single method with that name.
 *
 * This needs to see the whole program, since other templates could have more methods or change fields.
 */
object VirtualCallResolution : TemplateOptimization {
    private const val CLASS_KEY = "__class"
    private val VIRTUAL_CALL = Regex("%entry\\(([^%(),]+),$CLASS_KEY\\)\\.([^%]+)")

    /** Set Variable actions that could put values into a dictionary without it being clear which keys are used. */
    private val UNKNOWN_KEYS = setOf("AppendDict", "JsonToValue")

    override fun optimize(data: CodeData, templates: List<CodeData>): List<CodeData> {
        val resolver = Resolver(templates)
        return listOf(resolver.resolve(data, resolver.fieldClasses()))
    }

    override fun optimizeAll(templates: List<CodeData>): List<CodeData> {
        if(templates.none { data -> data.blocks.any { it is CallFunction && VIRTUAL_CALL.matches(it.data) } }) return templates
        val resolver = Resolver(templates)
        val fields = resolver.fieldClasses()
        return templates.map { resolver.resolve(it, fields) }
    }

    private class Resolver(private val templates: List<CodeData>) {
        private val effects = Effects(templates)
        private val functions: Map<String, List<CodeData>> = templates
            .filter { it.blocks.firstOrNull() is Function }
            .groupBy { header(it).data }
        private val methods: Map<String, List<CodeData>> = functions.values.flatten()
            .filter { function -> header(function).args.any { it.name == "local-<this>" } }
            .groupBy { methodName(header(it).data) }

        /** For each function, the parameters whose object might be replaced with one of another class. */
        private val changedClasses: Map<CodeData, MutableSet<String>> =
            functions.values.flatten().associateWith { mutableSetOf() }

        init {
            do {
                var changed = false
                for([function, parameters] in changedClasses) {
                    val names = header(function).args.map { it.name }
                    for(element in function.blocks) {
                        for(name in effects.writes(element)) {
                            if(name in names && name !in parameters && !keepsClass(element, name)) {
                                parameters.add(name)
                                changed = true
                            }
                        }
                    }
                }
            } while(changed)
        }

        /** The name without its class. The types in the signature contain dots as well, so those have to be skipped. */
        private fun methodName(name: String): String {
            val signature = name.indexOf('(').let { if(it == -1) name.length else it }
            return name.substring(name.lastIndexOf('.', signature) + 1)
        }

        private fun header(function: CodeData) = function.blocks.first() as Function

        fun resolve(data: CodeData, fields: Map<String, String>): CodeData {
            if(data.blocks.none { it is CallFunction && VIRTUAL_CALL.matches(it.data) }) return data
            val classes = TemplateAnalysis.of(data.blocks, effects)?.let { classesBefore(it, fields) }
            return CodeData(data.blocks.mapIndexed { idx, element ->
                val call = (element as? CallFunction)?.let { VIRTUAL_CALL.matchEntire(it.data) } ?: return@mapIndexed element
                val [receiver, method] = call.destructured
                val target = classes?.get(idx)?.get(receiver)?.let { "$it.$method" }?.takeIf { it in functions }
                    ?: methods[method]?.singleOrNull()?.let { header(it).data }
                if(target == null) element else CallFunction(target, element.args)
            })
        }

        /** The fields that only ever hold objects of a single class, which includes the ones of singletons. */
        fun fieldClasses(): Map<String, String> {
            val classes = mutableMapOf<String, MutableSet<String?>>()
            for(data in templates) {
                val writesFields = data.blocks.any { it is SetVariable && (it.action == "SetDictValue" || it.action in UNKNOWN_KEYS) }
                if(!writesFields) continue
                val before = TemplateAnalysis.of(data.blocks, effects)?.let { classesBefore(it, mapOf()) } ?: return mapOf()
                for([idx, element] in data.blocks.withIndex()) {
                    if(element !is SetVariable) continue
                    if(element.action in UNKNOWN_KEYS || element.action == "CreateDict" && element.arguments().size > 1) return mapOf()
                    if(element.action != "SetDictValue") continue
                    val key = constantKey(element) ?: return mapOf()
                    if(!classes.containsKey(key)) classes[key] = mutableSetOf()
                    val value = argument(element, 2)
                    // Code that can't be reached doesn't store anything.
                    val known = before[idx] ?: continue
                    classes.getValue(key).add(if(value != null && value.isLineVar()) known[value.data] else null)
                }
            }
            return classes.mapNotNull { [key, values] -> values.singleOrNull()?.let { key to it } }.toMap()
        }

        /** For each element, the classes of the objects in line variables. Null for elements that can't be reached. */
        private fun classesBefore(analysis: TemplateAnalysis, fields: Map<String, String>): List<Map<String, String>?> {
            val before = MutableList<Map<String, String>?>(analysis.flow.end + 1) { null }
            before[0] = mapOf()
            var changed = true
            while(changed) {
                changed = false
                for([idx, element] in analysis.blocks.withIndex()) {
                    val known = before[idx] ?: continue
                    val after = known.filterTo(mutableMapOf()) { it.key !in analysis.writes[idx] || keepsClass(element, it.key) }
                    // It would still have its old class if this is skipped because nobody is selected.
                    if(!analysis.couldBeEmpty[idx]) newClass(element, known, fields)?.let { after[it.first] = it.second }
                    for(next in analysis.flow.successors[idx]) {
                        val merged = before[next]?.filter { after[it.key] == it.value } ?: after
                        if(merged != before[next]) {
                            before[next] = merged
                            changed = true
                        }
                    }
                }
            }
            return before
        }

        private fun newClass(element: TemplateElement, known: Map<String, String>, fields: Map<String, String>): Pair<String, String>? {
            val target = effects.pureTarget(element) ?: return null
            val name = when((element as SetVariable).action) {
                "=" -> argument(element, 1)?.let { if(it.isLineVar()) known[it.data] else null }
                "GetDictValue" -> (argument(element, 2) as? StringItem)?.let { fields[it.data] }
                "SetDictValue" if constantKey(element) == CLASS_KEY ->
                    (argument(element, 2) as? StringItem)?.data?.takeIf { '%' !in it }
                else -> null
            } ?: return null
            return Pair(target, name)
        }

        /** Whether an object that is changed by the element still has the same class afterwards. */
        private fun keepsClass(element: TemplateElement, name: String): Boolean = when(element) {
            is SetVariable -> element.action == "SetDictValue" && constantKey(element).let { it != null && it != CLASS_KEY }
            is CallFunction -> {
                val virtual = VIRTUAL_CALL.matchEntire(element.data)
                val targets = when {
                    virtual != null -> methods[virtual.groupValues[2]].orEmpty()
                    '%' in element.data -> null
                    else -> functions[element.data].orEmpty()
                }
                targets != null && element.arguments().filter { it.item.isLineVar() && it.item.data == name }.all { argument ->
                    targets.all { target ->
                        val parameter = header(target).args.getOrNull(argument.index!!)
                        parameter != null && parameter.name !in changedClasses.getValue(target)
                    }
                }
            }
            else -> false
        }

        private fun argument(element: TemplateElement, index: Int): VarItem? =
            element.arguments().find { it.index == index }?.item

        private fun constantKey(element: TemplateElement): String? =
            (argument(element, 1) as? StringItem)?.data?.takeIf { '%' !in it }
    }
}
