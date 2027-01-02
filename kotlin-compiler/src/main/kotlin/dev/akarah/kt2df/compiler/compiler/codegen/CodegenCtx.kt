package dev.akarah.kt2df.compiler.compiler.codegen

import dev.akarah.kt2df.compiler.codetemplate.block.TemplateElement
import dev.akarah.kt2df.compiler.codetemplate.block.SetVariable
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.Args
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.StringItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VariableItem

class CodegenCtx : CodeBuilder {
    val blocks = mutableListOf<TemplateElement>()
    val debug = false

    fun returnVar(): VariableItem {
        return VariableItem("return", VariableItem.Scope.LINE)
    }

    private var tempIdx = 0

    override fun tempVar(): VariableItem {
        return VariableItem(
            "t-${++tempIdx}",
            VariableItem.Scope.LINE
        )
    }

    override fun localVar(name: String): VariableItem {
        return VariableItem(
            "local-$name",
            VariableItem.Scope.LINE
        )
    }

    override fun emit(block: TemplateElement) {
        blocks.add(block)
    }
}