package dev.akarah.kt2df.compiler.compiler.codegen.intrinsics.action

import dev.akarah.kt2df.compiler.codetemplate.varitem.args.args
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.NumberItem
import dev.akarah.kt2df.compiler.compiler.codegen.intrinsics.IntrinsicRegistry

fun IntrinsicRegistry.locationActions() {
    val pkg = "diamondfire.intrinsics.codeblocks.setvariable"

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


    register("$pkg.setVarGetCoord") {
        setVar("GetCoord", args {
            singleton(blockTag("Coordinate Type", "Plot coordinate"))
            singleton(blockTag("Coordinate", "X", params[1]))
            singleton(returnIn)
            singleton(params[0])
        })
    }
}