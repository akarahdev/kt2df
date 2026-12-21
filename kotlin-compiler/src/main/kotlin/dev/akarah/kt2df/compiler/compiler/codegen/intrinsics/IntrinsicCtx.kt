package dev.akarah.kt2df.compiler.compiler.codegen.intrinsics

import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VarItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VariableItem
import dev.akarah.kt2df.compiler.compiler.codegen.CodeBuilder
import dev.akarah.kt2df.compiler.compiler.codegen.CodegenCtx
import org.jetbrains.kotlin.ir.expressions.IrCall

data class IntrinsicCtx(
    val expression: IrCall,
    val data: CodegenCtx,
    val params: List<VarItem>,
    val returnIn: VariableItem
) : CodeBuilder by data
