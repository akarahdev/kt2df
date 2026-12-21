package dev.akarah.kt2df.compiler.compiler.codegen.intrinsics

import dev.akarah.kt2df.compiler.compiler.codegen.intrinsics.action.playerActions
import dev.akarah.kt2df.compiler.compiler.codegen.intrinsics.action.selectObjectActions

object IntrinsicRegistry {
    val intrinsics: MutableMap<String, IntrinsicCtx.() -> Unit> = mutableMapOf()

    init {
        this.comparisons()
        this.arithmetic()

        this.locationActions()
        this.selectObjectActions()
        this.playerActions()
    }

    fun register(id: String, func: IntrinsicCtx.() -> Unit) {
        intrinsics[id] = func
    }

    fun lookup(id: String): (IntrinsicCtx.() -> Unit)? {
        return intrinsics[id]
    }
}