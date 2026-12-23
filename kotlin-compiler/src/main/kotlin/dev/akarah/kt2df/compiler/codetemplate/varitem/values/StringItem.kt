package dev.akarah.kt2df.compiler.codetemplate.varitem.values

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

@Serializable
data class StringItem(val data: String) : VarItem {
    override fun id(): String = "txt"

    override fun data(codeblockId: String, action: String): JsonElement {
        return buildJsonObject {
            put("name", data)
        }
    }
}