package dev.akarah.kt2df.compiler.codetemplate.block

import dev.akarah.kt2df.compiler.codetemplate.varitem.args.Args
import kotlinx.serialization.Serializable

@Serializable
class GameAction(val action: String, val args: Args) : CodeBlock {
    override fun blockId(): String = "game_action"
    override fun action(): String = action
    override fun args(): Args = args
}