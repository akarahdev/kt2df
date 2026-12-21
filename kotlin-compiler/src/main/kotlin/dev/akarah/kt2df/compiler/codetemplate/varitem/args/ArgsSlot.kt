package dev.akarah.kt2df.compiler.codetemplate.varitem.args

import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VarItem

sealed interface ArgsSlot {
    data class Singleton(val value: VarItem) : ArgsSlot
    data class PluralListRef(val value: VarItem) : ArgsSlot
    data class Plural(val values: List<VarItem>) : ArgsSlot
    data class Choice(val variant: Int, val value: Args) : ArgsSlot

}