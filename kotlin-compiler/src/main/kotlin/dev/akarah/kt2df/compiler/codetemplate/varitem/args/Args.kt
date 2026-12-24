package dev.akarah.kt2df.compiler.codetemplate.varitem.args

import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VarItem
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

fun args(block: Args.() -> Unit): Args {
    val a = Args.create()
    block(a)
    return a
}

@Serializable
sealed interface Args {
    companion object {
        fun create(): Args {
            return ArgsImpl()
        }
    }

    fun keys(): Set<String>

    fun skip(): Args
    fun singleton(item: VarItem): Args
    fun singleton(slot: String, item: VarItem): Args
    fun pluralListRef(slot: String, list: VarItem): Args

    fun plural(list: List<VarItem>): Args
    fun plural(vararg list: VarItem): Args = plural(list.toList())

    fun plural(slot: String, list: List<VarItem>): Args

    fun choice(slot: String, variant: Int, elements: Args): Args
    fun lookup(slot: String): ArgsSlot?

    fun json(codeblockId: String, action: String): JsonObject
}