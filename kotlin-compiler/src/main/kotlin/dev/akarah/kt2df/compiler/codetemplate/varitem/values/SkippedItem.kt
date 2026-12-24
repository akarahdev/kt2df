package dev.akarah.kt2df.compiler.codetemplate.varitem.values

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable
object SkippedItem : VarItem {
    override fun id(): String {
        throw IllegalStateException()
    }

    override fun data(codeblockId: String, action: String): JsonElement {
        throw IllegalStateException()
    }
}