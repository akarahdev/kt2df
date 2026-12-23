package dev.akarah.kt2df.compiler.codetemplate.varitem.values

import dev.akarah.kt2df.compiler.codetemplate.varitem.args.DfType
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

@Serializable
data class ParameterItem(
    val name: String,
    val type: DfType,
    val plural: Boolean = false,
    val optional: Boolean = false,
) : VarItem {
    override fun id(): String = "pn_el"

    override fun data(codeblockId: String, action: String): JsonElement {
        return buildJsonObject {
            put("name", name)
            put("type", type.id)
            put("plural", plural)
            put("optional", optional)
        }
    }
}