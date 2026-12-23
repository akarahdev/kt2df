package dev.akarah.kt2df.compiler.codetemplate.block

import dev.akarah.kt2df.compiler.codetemplate.varitem.args.Args
import kotlinx.serialization.Serializable

@Serializable
class SelectObject(val action: String, val subAction: String? = null, val args: Args) : CodeBlock {
    constructor(action: String, args: Args) : this(action, null, args)

    override fun blockId(): String = "select_obj"
    override fun action(): String = action
    override fun subAction(): String? = subAction
    override fun args(): Args = args
}