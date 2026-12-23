package dev.akarah.kt2df.compiler.codetemplate.varitem.args

import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VarItem
import kotlinx.serialization.Serializable

@Serializable
sealed interface ArgsSlot {
    @Serializable
    data class Singleton(val value: VarItem) : ArgsSlot
    @Serializable
    data class PluralListRef(val value: VarItem) : ArgsSlot
    @Serializable
    data class Plural(val values: List<VarItem>) : ArgsSlot
    @Serializable
    data class Choice(val variant: Int, val value: Args) : ArgsSlot

}