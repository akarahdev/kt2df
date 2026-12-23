package dev.akarah.kt2df.compiler.codetemplate.block

import kotlinx.serialization.Serializable

@Serializable
object Else : CodeBlock {
    override fun blockId(): String = "else"
}