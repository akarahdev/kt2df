package dev.akarah.kt2df.compiler.codetemplate.varitem.values

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

@Serializable
data class PotionItem(val potion: String, val duration: Int, val amplifier: Int) : VarItem {
    override fun id(): String = "pot"

    override fun version(): Int = 1

    override fun data(codeblockId: String, action: String): JsonElement {
        return buildJsonObject {
            put("mappingVersion", 0)
            put("pot", potion)
            put("dur", duration)
            put("amp", amplifier)
        }
    }
}