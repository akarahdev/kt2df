package dev.akarah.kt2df.compiler.codetemplate.block

import kotlinx.serialization.Serializable

@Serializable
class GameEvent(val event: String) : CodeBlock {
    override fun blockId(): String = "game_event"
    override fun action(): String = event
}