package dev.akarah.kt2df.compiler.codetemplate.block

class PlayerEvent(val event: String) : CodeBlock {
    override fun blockId(): String = "event"
    override fun action(): String = event
}