package dev.akarah.kt2df.compiler.codetemplate

import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

data class CodeTemplate(
    val author: String,
    val name: String,
    val version: Int,
    val code: CodeData
) : TemplateElement {
    override fun json(): JsonElement {
        return buildJsonObject {
            put("author", author)
            put("name", name)
            put("version", version)
            put("code", code.encode())
        }
    }

    fun codeJson(): JsonElement {
        return code.json()
    }
}