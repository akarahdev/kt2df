package dev.akarah.kt2df.compiler.codetemplate.varitem.values

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

@Serializable
data class VectorItem(val x: Double, val y: Double, val z: Double) : VarItem {
    override fun id(): String = "vec"

    override fun data(codeblockId: String, action: String): JsonElement {
        return buildJsonObject {
            put("x", x)
            put("y", y)
            put("z", z)
        }
    }
}