package dev.akarah.kt2df.compiler.compiler.codegen.intrinsics

import dev.akarah.kt2df.compiler.codetemplate.block.EntityAction
import dev.akarah.kt2df.compiler.codetemplate.block.PlayerAction
import dev.akarah.kt2df.compiler.codetemplate.block.SetVariable
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.Args
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.args
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.BlockTag
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.NumberItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VarItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VariableItem
import dev.akarah.kt2df.compiler.compiler.codegen.CodegenCtx
import org.jetbrains.kotlin.ir.expressions.IrCall
import org.jetbrains.kotlin.ir.util.kotlinFqName
import org.jetbrains.kotlin.ir.util.render
import kotlin.math.exp

fun IntrinsicRegistry.actions() {
    register("diamondfire.codeblocks.playeraction.playerTeleport") {
        playerAction("Teleport", args { singleton(params[0]) })
    }
    register("diamondfire.codeblocks.selectobject.selectPlayerByName") {
        selectObject("PlayerName", args { singleton(params[0]) })
    }
    register("diamondfire.codeblocks.selectobject.selectNone") {
        selectObject("Reset", args {})
    }
}
