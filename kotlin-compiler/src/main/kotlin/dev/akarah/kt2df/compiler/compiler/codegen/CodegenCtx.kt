package dev.akarah.kt2df.compiler.compiler.codegen

import dev.akarah.kt2df.compiler.codetemplate.TemplateElement
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VariableItem
import kotlin.uuid.Uuid

class CodegenCtx {
    val blocks = mutableListOf<TemplateElement>()

    fun tempVar(): VariableItem {
        return VariableItem(
            Uuid.random().toHexString(),
            VariableItem.Scope.LINE
        )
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