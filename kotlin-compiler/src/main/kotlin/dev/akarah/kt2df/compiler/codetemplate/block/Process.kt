package dev.akarah.kt2df.compiler.codetemplate.block

import dev.akarah.kt2df.compiler.codetemplate.varitem.args.Args
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.ParameterItem
import kotlinx.serialization.Serializable

@Serializable
class Process(val data: String, val args: List<ParameterItem>) : CodeBlock {
    override fun blockId(): String = "process"
    override fun data(): String = data
    override fun args(): Args = Args.create()
        .plural("1", args)
}