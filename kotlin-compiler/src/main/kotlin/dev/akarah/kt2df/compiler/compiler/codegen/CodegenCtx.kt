package dev.akarah.kt2df.compiler.compiler.codegen

import dev.akarah.kt2df.compiler.codetemplate.TemplateElement

class CodegenCtx {
    val blocks = mutableListOf<TemplateElement>()

    fun emit(block: TemplateElement) {
        blocks.add(block)
    }
}