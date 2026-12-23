package dev.akarah.kt2df.compiler.codetemplate.block

import dev.akarah.kt2df.compiler.codetemplate.varitem.args.Args
import kotlinx.serialization.Serializable

@Serializable
class StartProcess(val data: String, val args: Args) : CodeBlock {
    override fun blockId(): String = "start_process"
    override fun data(): String = data
    override fun args(): Args = args
}