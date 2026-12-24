package dev.akarah.kt2df.compiler.codetemplate.varitem.values

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** An optional argument that was not passed to an intrinsic. `Args` leaves these out, so they never reach a template. */
@Serializable
data object OmittedItem : VarItem {
    override fun id(): String = error("Omitted arguments have no item")

    override fun data(codeblockId: String, action: String): JsonElement = error("Omitted arguments have no item")
}
