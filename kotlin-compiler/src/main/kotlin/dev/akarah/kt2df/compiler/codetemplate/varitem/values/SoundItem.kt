package dev.akarah.kt2df.compiler.codetemplate.varitem.values

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

@Serializable
data class SoundItem(val sound: String, val pitch: Double, val volume: Double) : VarItem {
    override fun id(): String = "snd"

    override fun version(): Int = 1

    override fun data(codeblockId: String, action: String): JsonElement {
        return buildJsonObject {
            put("mappingVersion", 0)
            put("sound", sound)
            put("pitch", pitch)
            put("vol", volume)
        }
    }
}