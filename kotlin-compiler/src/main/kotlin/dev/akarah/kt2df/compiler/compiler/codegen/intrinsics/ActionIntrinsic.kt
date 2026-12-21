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
            "diamondfire.values.dftext" -> {
                data.emit(SetVariable(
                    "ParseMiniMessage",
                    Args.create()
                        .singleton("0", BlockTag("Parse Legacy Color Codes", "False"))
                        .singleton("1", BlockTag("Allowed Tags", "Full"))
                        .singleton("2", out)
                        .singleton("3", params[0])
                ))
            }
            "diamondfire.values.dfloc" -> {
                data.emit(SetVariable(
                    "SetAllCoords",
                    Args.create()
                        .singleton("0", BlockTag("Coordinate Type", "Plot coordinate"))
                        .singleton("1", out)
                        .singleton("2", params.getOrElse(0) { NumberItem("0") })
                        .singleton("3", params.getOrElse(1) { NumberItem("0") })
                        .singleton("4", params.getOrElse(2) { NumberItem("0") })
                        .singleton("5", params.getOrElse(3) { NumberItem("0") })
                        .singleton("6", params.getOrElse(4) { NumberItem("0") })
                ))
            }
            "diamondfire.codeblocks.playeraction.sendMessage" -> {
                data.emit(PlayerAction(
                    "SendMessage",
                    Args.create()
                        .singleton("0", BlockTag("Inherit Styles", "True"))
                        .singleton("1", BlockTag("Text Value Merging", "Add spaces"))
                        .singleton("2", BlockTag("Alignment Mode", "Regular"))
                        .plural("3", params)
                ))
            }
            "diamondfire.codeblocks.playeraction.teleport" -> {
                data.emit(PlayerAction(
                    "Teleport",
                    Args.create()
                        .singleton("0", params[0])
                ))
            }
            "diamondfire.codeblocks.entityaction.teleport" -> {
                data.emit(EntityAction(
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