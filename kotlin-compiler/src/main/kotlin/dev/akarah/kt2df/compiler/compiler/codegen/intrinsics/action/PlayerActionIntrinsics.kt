package dev.akarah.kt2df.compiler.compiler.codegen.intrinsics.action

import dev.akarah.kt2df.compiler.codetemplate.varitem.args.Args
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.args
import dev.akarah.kt2df.compiler.compiler.codegen.intrinsics.IntrinsicCtx
import dev.akarah.kt2df.compiler.compiler.codegen.intrinsics.IntrinsicRegistry
import dev.akarah.kt2df.compiler.compiler.codegen.intrinsics.IntrinsicRegistry.register


fun IntrinsicRegistry.playerActions() {
    val pkg = "diamondfire.intrinsics.codeblocks.playeraction"

    register("$pkg.playerTeleport") {
        playerAction("Teleport", args {
            singleton(blockTag("Keep Velocity", "False"))
            singleton(blockTag("Keep Current Rotation", "False"))
            singleton(params[0])
        })
    }
}