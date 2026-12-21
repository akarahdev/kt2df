package dev.akarah.kt2df.compiler.compiler.codegen.intrinsics

import dev.akarah.kt2df.compiler.codetemplate.block.EntityAction
import dev.akarah.kt2df.compiler.codetemplate.block.PlayerAction
import dev.akarah.kt2df.compiler.codetemplate.block.SetVariable
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.Args
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.BlockTag
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.NumberItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VarItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VariableItem
import dev.akarah.kt2df.compiler.compiler.codegen.CodegenCtx
import org.jetbrains.kotlin.ir.expressions.IrCall
import org.jetbrains.kotlin.ir.util.kotlinFqName
import org.jetbrains.kotlin.ir.util.render
import kotlin.math.exp

object ActionIntrinsic : CallIntrinsicProvider {
    override fun map(
        expression: IrCall,
        data: CodegenCtx,
        params: List<VarItem>,
        returnIn: VariableItem
    ): VarItem? {
        val out = data.tempVar()
        when(expression.symbol.owner.kotlinFqName.asString()) {
            "diamondfire.codeblocks.playeraction.teleport" -> {
                data.emit(PlayerAction(
                    "Teleport",
                    Args.create()
                        .singleton("0", params[0])
                ))
            }
            else -> return null
        }
        return out
    }

}