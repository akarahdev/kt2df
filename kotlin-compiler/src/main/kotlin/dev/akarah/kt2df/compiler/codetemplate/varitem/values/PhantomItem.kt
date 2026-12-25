package dev.akarah.kt2df.compiler.codetemplate.varitem.values

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable
data object PhantomItem : VarItem {
    private val unset = VariableItem("€kt2df.phantom", VariableItem.Scope.LINE)

    override fun id(): String = unset.id()

    override fun data(codeblockId: String, action: String): JsonElement = unset.data(codeblockId, action)
}

