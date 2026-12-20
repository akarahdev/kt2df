package dev.akarah.kt2df.compiler.codetemplate

import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject

interface TemplateElement {
    fun json(): JsonElement
}