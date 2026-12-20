package dev.akarah.kt2df.compiler.compiler.codegen

import dev.akarah.kt2df.compiler.codetemplate.TemplateElement
import dev.akarah.kt2df.compiler.codetemplate.block.SetVariable
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.Args
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.StringItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VariableItem

class CodegenCtx {
    val blocks = mutableListOf<TemplateElement>()

    fun returnVar(): VariableItem {
        return VariableItem("return", VariableItem.Scope.LINE)
    }

    private var tempIdx = 0

    fun tempVar(): VariableItem {
        return VariableItem(
            (++tempIdx).toString(),
            VariableItem.Scope.LINE
        )
    }

    fun allocateAtRuntime(): VariableItem {
        val variable = tempVar()
        this.emit(SetVariable(
            "=",
            Args.create()
                .singleton("0", variable)
                .singleton("1", StringItem("%random(1,10000000000)"))
        ))
        return variable
    }

    fun localVar(name: String): VariableItem {
        return VariableItem(
            "local-$name",
            VariableItem.Scope.LINE
        )
    }

    fun emit(block: TemplateElement) {
        blocks.add(block)
    }
}