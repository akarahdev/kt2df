package dev.akarah.kt2df.compiler.codetemplate.varitem.values

import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

/** [slot] is the chest slot DiamondFire expects this tag in. If null, tags are packed towards the end of the chest. */
data class BlockTag(
    val tag: String,
    val option: String,
    val variable: VariableItem? = null,
    val slot: Int? = null
) : VarItem {
    override fun id(): String = "bl_tag"

    override fun data(codeblockId: String, action: String): JsonElement {
        return buildJsonObject {
            put("option", option)
            put("tag", tag)
            put("action", action)
            put("block", codeblockId)
            if(variable != null) {
                put("variable", variable.json(codeblockId, action))
            }
        }
    }
}