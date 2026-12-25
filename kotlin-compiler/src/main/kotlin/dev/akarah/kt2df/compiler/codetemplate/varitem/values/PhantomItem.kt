package dev.akarah.kt2df.compiler.codetemplate.varitem.values

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * The value of a variable that will be initialized later, which is what `phantom()` returns.
 *
 * Optimizations can rely on nothing needing this value. Blocks that are given it anyway, such as
 * `SetItemType(out, out, "stone")`, see a variable that is never set.
 */
@Serializable
data object PhantomItem : VarItem {
    private val unset = VariableItem("€kt2df.phantom", VariableItem.Scope.LINE)

    override fun id(): String = unset.id()

    override fun data(codeblockId: String, action: String): JsonElement = unset.data(codeblockId, action)
}
