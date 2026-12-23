package dev.akarah.kt2df.compiler.codetemplate.block

import dev.akarah.kt2df.compiler.codetemplate.varitem.args.Args
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

@Serializable
sealed interface CodeBlock : TemplateElement {
    fun blockId(): String? = null
    fun action(): String? = null
    fun data(): String? = null
    fun subAction(): String? = null
    fun attribute(): String? = null
    fun args(): Args? = null

    override fun json(): JsonElement {
        return buildJsonObject {
            put("id", "block")
            blockId()?.let { put("block", it) }
            action()?.let { put("action", it) }
            data()?.let { put("data", it) }
            subAction()?.let { put("subAction", it) }
            attribute()?.let { put("attribute", it) }
            args()?.let { put("args", it.json(blockId()!!, action() ?: "dynamic")) }
        }
    }
}