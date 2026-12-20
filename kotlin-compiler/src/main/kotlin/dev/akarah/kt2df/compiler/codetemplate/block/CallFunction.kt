package dev.akarah.kt2df.compiler.codetemplate.block

import dev.akarah.kt2df.compiler.codetemplate.varitem.args.Args
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.DfType
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.ParameterItem

class CallFunction(val data: String, val args: Args) : CodeBlock {
    override fun blockId(): String = "call_func"
    override fun data(): String = data
    override fun args(): Args = args
}