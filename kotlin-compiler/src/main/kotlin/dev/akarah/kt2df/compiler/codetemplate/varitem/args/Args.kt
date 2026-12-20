package dev.akarah.kt2df.compiler.codetemplate.varitem.args

import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VarItem
import kotlinx.serialization.json.JsonObject

interface Args {
    companion object {
        fun create(): Args {
            return ChestArgs()
        }
    }

    fun singleton(slot: String, item: VarItem): Args
    fun pluralListRef(slot: String, list: VarItem): Args
    fun plural(slot: String, list: List<VarItem>): Args
    fun choice(slot: String, variant: Int, elements: Args): Args

    fun applyToOtherArgs(args: Args)

    fun json(codeblockId: String, action: String): JsonObject
}