package dev.akarah.kt2df.compiler.codetemplate.block

import kotlinx.serialization.Serializable

@Serializable
class EntityEvent(val event: String) : CodeBlock {
    override fun blockId(): String = "entity_event"
    override fun action(): String = event
}