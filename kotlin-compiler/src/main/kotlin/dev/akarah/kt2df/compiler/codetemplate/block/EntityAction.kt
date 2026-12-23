package dev.akarah.kt2df.compiler.codetemplate.block

import dev.akarah.kt2df.compiler.codetemplate.varitem.args.Args
import kotlinx.serialization.Serializable

@Serializable
class EntityAction(val action: String, val args: Args) : CodeBlock {
    override fun blockId(): String = "entity_action"
    override fun action(): String = action
    override fun args(): Args = args
}