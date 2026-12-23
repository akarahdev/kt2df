package dev.akarah.kt2df.compiler.compiler.codegen.intrinsics.value

import dev.akarah.kt2df.compiler.codetemplate.varitem.args.args
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.StringItem
import dev.akarah.kt2df.compiler.compiler.codegen.intrinsics.IntrinsicRegistry

fun IntrinsicRegistry.values() {
    registerInlining("diamondfire.values.gval") {
        gameValue(
            (params[0] as StringItem).data,
            (params[1] as StringItem).data
        )
    }

    register("diamondfire.values.loc") {
        setVar("SetAllCoords", args {
            singleton(returnIn)
            singleton(params.getOrNull(0) ?: num(0))
            singleton(params.getOrNull(1) ?: num(0))
            singleton(params.getOrNull(2) ?: num(0))
            singleton(params.getOrNull(3) ?: num(0))
            singleton(params.getOrNull(4) ?: num(0))
        })
    }
}