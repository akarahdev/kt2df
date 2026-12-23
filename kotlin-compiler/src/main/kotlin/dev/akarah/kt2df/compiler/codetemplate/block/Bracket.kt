package dev.akarah.kt2df.compiler.codetemplate.block

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

@Serializable
data class Bracket(val direction: Direction, val kind: Kind) : TemplateElement {
    override fun json(): JsonElement {
        return buildJsonObject {
            put("id", "bracket")
            put("direct", direction.id)
            put("type", kind.id)
        }
    }

    @Serializable
    enum class Direction(val id: String) {
        OPEN("open"),
        CLOSE("close")
    }

    @Serializable
    enum class Kind(val id: String) {
        NORMAL("norm"),
        REPEAT("repeat")
    }
}