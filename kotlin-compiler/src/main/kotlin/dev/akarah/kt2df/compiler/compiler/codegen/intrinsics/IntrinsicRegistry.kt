package dev.akarah.kt2df.compiler.compiler.codegen.intrinsics

object IntrinsicRegistry {
    val intrinsics: MutableMap<String, IntrinsicCtx.() -> Unit> = mutableMapOf()

    init {
        this.comparisons()
        this.arithmetic()
        this.actions()
        this.locationActions()
    }

    fun register(id: String, func: IntrinsicCtx.() -> Unit) {
        intrinsics[id] = func
    }

    fun lookup(id: String): (IntrinsicCtx.() -> Unit)? {
        return intrinsics[id]
    }
}