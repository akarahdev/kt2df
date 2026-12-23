package dev.akarah.kt2df.compiler.codetemplate.varitem.values

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

@Serializable
sealed interface VarItem {
    fun id(): String

    fun data(codeblockId: String, action: String): JsonElement

    fun version(): Int = 0

    fun json(codeblockId: String, action: String): JsonObject {
        return buildJsonObject {
            put("version", version())
            put("id", id())
            put("data", data(codeblockId, action))
        }
    }
}
