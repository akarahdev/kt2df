package dev.akarah.kt2df.compiler.codetemplate.block

class PlayerEvent(val event: String) : CodeBlock {
    override fun blockId(): String = "player_event"
    override fun action(): String = event
}