package dev.akarah.kt2df.compiler.compiler.codegen.intrinsics.action

import dev.akarah.kt2df.compiler.codetemplate.varitem.args.args
import dev.akarah.kt2df.compiler.compiler.codegen.intrinsics.IntrinsicRegistry

fun IntrinsicRegistry.selectObjectActions() {
    val pkg = "diamondfire.intrinsics.codeblocks.selectobject"

    register("$pkg.selectPlayerName") {
        selectObject("PlayerName", args { singleton(params[0]) })
    }
    register("$pkg.selectReset") {
        selectObject("Reset", args {})
    }
}