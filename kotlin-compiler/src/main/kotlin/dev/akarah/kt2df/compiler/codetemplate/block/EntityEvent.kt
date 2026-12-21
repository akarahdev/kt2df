package dev.akarah.kt2df.compiler.codetemplate.block

class EntityEvent(val event: String) : CodeBlock {
    override fun blockId(): String = "entity_event"
    override fun action(): String = event
}