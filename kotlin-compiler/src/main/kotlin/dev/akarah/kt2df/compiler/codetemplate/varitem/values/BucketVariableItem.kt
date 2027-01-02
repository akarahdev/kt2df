package dev.akarah.kt2df.compiler.codetemplate.varitem.values

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

@Serializable
data class BucketVariableItem(
    val name: String,
    val bucket: String,
    val namespace: Namespace
) : VarItem {
    @Serializable
    sealed interface Namespace {
        val id: String
        val alias: String

        @Serializable
        data object Default : Namespace {
            override val id: String
                get() = "DEFAULT"
            override val alias: String
                get() = ""
        }

        @Serializable
        data class Alias(override val alias: String) : Namespace {
            override val id: String
                get() = "ALIAS"
        }
    }

    override fun id(): String = "bucket_var"

    override fun data(codeblockId: String, action: String): JsonElement {
        return buildJsonObject {
            put("name", name)
            put("key", bucket)
            put("namespace_type", namespace.id)
            put("namespace_alias", namespace.alias)
        }
    }
}