package dev.akarah.kt2df.compiler.codetemplate.block

import dev.akarah.kt2df.compiler.codetemplate.varitem.args.Args
import kotlinx.serialization.Serializable

@Serializable
class IfVariable(val action: String, val args: Args, val attribute: String? = null) : CodeBlock {
    override fun blockId(): String = "if_var"
    override fun action(): String = action
    override fun args(): Args = args
    override fun attribute(): String? = attribute
}