package dev.akarah.kt2df.compiler.compiler.codegen.intrinsics

import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VarItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VariableItem
import dev.akarah.kt2df.compiler.compiler.codegen.CodegenCtx
import org.jetbrains.kotlin.ir.expressions.IrCall

interface CallIntrinsicProvider {
    companion object {
        fun providers(): List<CallIntrinsicProvider> {
            return listOf(
                ArithmeticIntrinsic,
                ActionIntrinsic,
                ComparisonIntrinsic
            )
        }
    }

    fun map(
        expression: IrCall,
        data: CodegenCtx,
        params: List<VarItem>,
        returnIn: VariableItem
    ): VarItem?
}