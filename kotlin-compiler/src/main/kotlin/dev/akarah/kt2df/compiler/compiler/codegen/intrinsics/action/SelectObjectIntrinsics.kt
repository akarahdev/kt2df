package dev.akarah.kt2df.compiler.compiler.codegen.intrinsics.action

import dev.akarah.kt2df.compiler.codetemplate.varitem.args.args
import dev.akarah.kt2df.compiler.compiler.codegen.intrinsics.IntrinsicRegistry

fun IntrinsicRegistry.selectObjectActions() {
    register("diamondfire.codeblocks.selectobject.selectPlayerByName") {
        selectObject("PlayerName", args { singleton(params[0]) })
    }
    register("diamondfire.codeblocks.selectobject.selectNone") {
        selectObject("Reset", args {})
    }
}