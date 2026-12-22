package dev.akarah.kt2df.compiler.compiler.codegen.intrinsics.action

import dev.akarah.kt2df.compiler.codetemplate.varitem.args.args
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.NumberItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.StringItem
import dev.akarah.kt2df.compiler.compiler.codegen.intrinsics.IntrinsicRegistry

fun IntrinsicRegistry.gameValues() {
    registerInlining("diamondfire.values.gval") {
        gameValue(
            (params[0] as StringItem).data,
            (params[1] as StringItem).data
        )
    }
}