package dev.akarah.kt2df.compiler.codetemplate.block

import dev.akarah.kt2df.compiler.codetemplate.varitem.args.Args
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.DfType
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.ParameterItem

class Function(val data: String) : CodeBlock {
    override fun blockId(): String = "func"
    override fun data(): String = data
    override fun args(): Args = Args.create()
        .plural("0", listOf(
            ParameterItem("return", DfType.VARIABLE)
        ))
}