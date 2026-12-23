package dev.akarah.kt2df.compiler.codetemplate.varitem.values

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

@Serializable
data class VariableItem(val data: String, val scope: Scope) : VarItem {
    enum class Scope(val id: String) {
        LINE("line"),
        LOCAL("local"),
        GAME("unsaved"),
        SAVED("saved")
    }

    override fun id(): String = "var"

    override fun data(codeblockId: String, action: String): JsonElement {
        return buildJsonObject {
            put("name", data)
            put("scope", scope.id)
        }
    }
}