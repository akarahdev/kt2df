package dev.akarah.kt2df.compiler.codetemplate.block

import dev.akarah.kt2df.compiler.codetemplate.varitem.args.Args
import kotlinx.serialization.Serializable

@Serializable
class IfPlayer(val action: String, val args: Args) : CodeBlock {
    override fun blockId(): String = "if_player"
    override fun action(): String = action
    override fun args(): Args = args
}