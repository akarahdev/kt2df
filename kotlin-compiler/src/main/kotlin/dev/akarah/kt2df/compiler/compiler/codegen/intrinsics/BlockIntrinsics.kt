package dev.akarah.kt2df.compiler.compiler.codegen.intrinsics

import dev.akarah.kt2df.compiler.codetemplate.block.Bracket
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.args
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.PhantomItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.StringItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VariableItem
import dev.akarah.kt2df.compiler.compiler.codegen.intrinsics.IntrinsicRegistry

fun IntrinsicRegistry.blocks() {
    register("diamondfire.intrinsics.codeblocks.BRACKET_Open_Norm") {
        emit(Bracket(Bracket.Direction.OPEN, Bracket.Kind.NORMAL))
    }
    register("diamondfire.intrinsics.codeblocks.BRACKET_Close_Norm") {
        emit(Bracket(Bracket.Direction.CLOSE, Bracket.Kind.NORMAL))
    }
    register("diamondfire.intrinsics.codeblocks.BRACKET_Open_Repeat") {
        emit(Bracket(Bracket.Direction.OPEN, Bracket.Kind.REPEAT))
    }
    register("diamondfire.intrinsics.codeblocks.BRACKET_Close_Repeat") {
        emit(Bracket(Bracket.Direction.CLOSE, Bracket.Kind.REPEAT))
    }
    registerInlining("diamondfire.intrinsics.codeblocks.phantom") { PhantomItem }
    registerInlining("diamondfire.intrinsics.codeblocks.gameVar") {
        return@registerInlining when(val vi = params[0]) {
            is StringItem -> VariableItem(vi.data, VariableItem.Scope.GAME)
            is VariableItem -> VariableItem("%var(${vi.data})", VariableItem.Scope.GAME)
            else -> TODO("um wat")
        }
    }
    registerInlining("diamondfire.intrinsics.codeblocks.localVar") {
        return@registerInlining when(val vi = params[0]) {
            is StringItem -> VariableItem(vi.data, VariableItem.Scope.LOCAL)
            is VariableItem -> VariableItem("%var(${vi.data})", VariableItem.Scope.LOCAL)
            else -> TODO("um wat")
        }
    }
}