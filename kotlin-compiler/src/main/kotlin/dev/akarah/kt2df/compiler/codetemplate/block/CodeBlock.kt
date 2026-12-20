package dev.akarah.kt2df.compiler.codetemplate.block

import dev.akarah.kt2df.compiler.codetemplate.TemplateElement
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.Args
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

interface CodeBlock : TemplateElement {
    fun blockId(): String
    fun action(): String = ""
    fun data(): String = ""
    fun subAction(): String = ""
    fun attribute(): String = ""
    fun args(): Args = Args.create()

    override fun json(): JsonElement {
        return buildJsonObject {
            put("id", "block")
            put("block", blockId())
            put("action", action())
            put("data", data())
            put("subAction", subAction())
            put("attribute", attribute())
            put("args", args().json(blockId(), action()))
        }
    }
}