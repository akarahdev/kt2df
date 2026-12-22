package dev.akarah.kt2df.compiler.compiler.codegen.intrinsics

import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VarItem
import dev.akarah.kt2df.compiler.compiler.codegen.intrinsics.action.gameValues
import dev.akarah.kt2df.compiler.compiler.codegen.intrinsics.action.locationActions
import dev.akarah.kt2df.compiler.compiler.codegen.intrinsics.action.playerActions
import dev.akarah.kt2df.compiler.compiler.codegen.intrinsics.action.selectObjectActions

object IntrinsicRegistry {
    val intrinsics: MutableMap<String, IntrinsicCtx.() -> VarItem?> = mutableMapOf()

    init {
        this.comparisons()
        this.arithmetic()
        this.gameValues()

        this.locationActions()

        this.selectObjectActions()
        this.playerActions()

    }

    fun register(id: String, func: IntrinsicCtx.() -> Unit) {
        intrinsics[id] = { it -> func(it); null }
    }

    /** Like [register], but [func] can return an item to use as the result instead of setting `returnIn`. */
    fun registerInlining(id: String, func: IntrinsicCtx.() -> VarItem?) {
        intrinsics[id] = func
    }

    fun lookup(id: String): (IntrinsicCtx.() -> VarItem?)? {
        return intrinsics[id]
    }
}