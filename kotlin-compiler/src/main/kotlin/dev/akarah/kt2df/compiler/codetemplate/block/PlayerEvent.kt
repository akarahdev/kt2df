package dev.akarah.kt2df.compiler.codetemplate.block

import kotlinx.serialization.Serializable

@Serializable
class PlayerEvent(val event: String) : CodeBlock {
    override fun blockId(): String = "event"
    override fun action(): String = event
}