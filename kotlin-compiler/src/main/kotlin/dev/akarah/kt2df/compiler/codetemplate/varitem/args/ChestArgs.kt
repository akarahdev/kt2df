package dev.akarah.kt2df.compiler.codetemplate.varitem.args

import dev.akarah.kt2df.compiler.codetemplate.varitem.values.BlockTag
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VarItem
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.buildJsonArray
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

class ChestArgs : Args {
    data class Slot(val slot: Int, val item: VarItem) {
        fun json(codeblockId: String, action: String): JsonObject {
            return buildJsonObject {
                put("slot", slot)
                put("item", item.json(codeblockId, action))
            }
        }
    }

    val items: MutableList<VarItem> = mutableListOf()
    val tags: MutableList<BlockTag> = mutableListOf()
    val slots: MutableMap<String, Any> = mutableMapOf()

    override fun singleton(slot: String, item: VarItem): Args {
        if(item is BlockTag) {
            tags.add(item)
        } else {
            items.add(item)
        }
        slots[slot] = item
        return this
    }

    override fun pluralListRef(
        slot: String,
        list: VarItem
    ): Args {
        items.add(list)
        slots[slot] = list
        return this
    }

    override fun plural(
        slot: String,
        list: List<VarItem>
    ): Args {
        list.forEach { items.add(it) }
        slots[slot] = list
        return this
    }

    override fun choice(
        slot: String,
        variant: Int,
        elements: Args
    ): Args {
        elements.applyToOtherArgs(this)
        slots[slot] = Pair(variant, elements)
        return this
    }

    override fun applyToOtherArgs(args: Args) {
        this.tags.forEach { args.singleton("0", it) }
        this.items.forEach { args.singleton("0", it) }
    }

    override fun lookupSingleton(slot: String): VarItem? {
        return this.slots[slot] as VarItem?
    }

    override fun lookupPluralListRef(slot: String): VarItem? {
        return this.slots[slot] as VarItem?
    }

    override fun lookupPlural(slot: String): List<VarItem>? {
        return this.slots[slot] as List<VarItem>?
    }

    override fun lookupChoice(slot: String): Pair<Int, Args>? {
        return this.slots[slot] as Pair<Int, Args>?
    }

    override fun json(codeblockId: String, action: String): JsonObject {
        val items = items
        val slots = mutableListOf<Slot>()

        var idx = 0
        for(item in items) {
            slots.add(Slot(idx, item))
            idx++
        }

        var idx2 = 26
        for(item in tags.reversed()) {
            slots.add(Slot(idx2, item))
            idx2--
        }

        return buildJsonObject {
            put("items", buildJsonArray {
                for(slot in slots) {
                    add(slot.json(codeblockId, action))
                }
            })
        }
    }
}