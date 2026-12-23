package dev.akarah.kt2df.compiler.codetemplate.varitem.values

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

@Serializable
data class LocationItem(val x: Double, val y: Double, val z: Double, val pitch: Double = 0.0, val yaw: Double = 0.0) : VarItem {
    override fun id(): String = "loc"

    override fun data(codeblockId: String, action: String): JsonElement {
        return buildJsonObject {
            put("isBlock", false)
            put("loc", buildJsonObject {
                put("x", x)
                put("y", y)
                put("z", z)
                put("pitch", pitch)
                put("yaw", yaw)
            })
        }
    }
}