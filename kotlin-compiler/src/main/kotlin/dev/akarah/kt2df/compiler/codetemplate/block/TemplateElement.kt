package dev.akarah.kt2df.compiler.codetemplate.block

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable
sealed interface TemplateElement {
    fun json(): JsonElement
}