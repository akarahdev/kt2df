package dev.akarah.kt2df.compiler.codetemplate.varitem.values

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

@Serializable
data class GameValueItem(val type: String, val target: String = "Default") : VarItem {
    override fun id(): String = "g_val"

    override fun data(codeblockId: String, action: String): JsonElement {
        return buildJsonObject {
            put("type", type)
            put("target", target)
        }
    }
}