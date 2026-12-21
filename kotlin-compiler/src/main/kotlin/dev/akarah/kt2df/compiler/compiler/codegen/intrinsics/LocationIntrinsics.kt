package dev.akarah.kt2df.compiler.compiler.codegen.intrinsics

import dev.akarah.kt2df.compiler.codetemplate.varitem.args.args

fun IntrinsicRegistry.locationActions() {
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