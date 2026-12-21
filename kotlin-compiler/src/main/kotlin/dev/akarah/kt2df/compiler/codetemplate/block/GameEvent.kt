package dev.akarah.kt2df.compiler.codetemplate.block

class GameEvent(val event: String) : CodeBlock {
    override fun blockId(): String = "game_event"
    override fun action(): String = event
}