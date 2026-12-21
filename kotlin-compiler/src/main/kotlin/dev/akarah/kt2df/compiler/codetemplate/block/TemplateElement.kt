package dev.akarah.kt2df.compiler.codetemplate.block

import kotlinx.serialization.json.JsonElement

sealed interface TemplateElement {
    fun json(): JsonElement
}