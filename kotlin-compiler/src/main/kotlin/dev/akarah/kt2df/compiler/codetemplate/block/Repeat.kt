package dev.akarah.kt2df.compiler.codetemplate.block

import dev.akarah.kt2df.compiler.codetemplate.varitem.args.Args
import kotlinx.serialization.Serializable

@Serializable
class Repeat(val action: String, val args: Args, val subAction: String? = null, val attribute: String? = null) : CodeBlock {
    override fun blockId(): String = "repeat"
    override fun action(): String = action
    override fun subAction(): String? = subAction
    override fun attribute(): String? = attribute
    override fun args(): Args = args
}