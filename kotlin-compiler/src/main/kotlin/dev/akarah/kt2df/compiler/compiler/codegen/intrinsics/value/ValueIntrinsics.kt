package dev.akarah.kt2df.compiler.compiler.codegen.intrinsics.value

import dev.akarah.kt2df.compiler.codetemplate.varitem.args.args
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.BucketVariableItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.StringItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VarItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VariableItem
import dev.akarah.kt2df.compiler.compiler.codegen.intrinsics.IntrinsicRegistry

private fun toVarStr(varItem: VarItem): String {
    return when(varItem) {
        is StringItem -> varItem.data
        is VariableItem -> "%var(${varItem.data})"
        else -> TODO()
    }
}

fun IntrinsicRegistry.values() {
    registerInlining("diamondfire.values.gval") {
        gameValue(
            toVarStr(params[0]),
            toVarStr(params[1])
        )
    }
    registerInlining("diamondfire.values.bvar") {
        bucketVar(
            toVarStr(params[0]),
            toVarStr(params[1])
        )
    }
}