package dev.akarah.kt2df.compiler.compiler.codegen.intrinsics

import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VarItem
import dev.akarah.kt2df.compiler.compiler.codegen.intrinsics.generated.generatedIntrinsics
import dev.akarah.kt2df.compiler.compiler.codegen.intrinsics.value.values

object IntrinsicRegistry {
    val intrinsics: MutableMap<String, IntrinsicCtx.() -> VarItem?> = mutableMapOf()

    init {
        this.comparisons()
        this.arithmetic()
        this.values()

        this.generatedIntrinsics()
        this.blocks()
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