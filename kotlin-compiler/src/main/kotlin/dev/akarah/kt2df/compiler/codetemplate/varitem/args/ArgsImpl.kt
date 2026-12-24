package dev.akarah.kt2df.compiler.codetemplate.varitem.args

import dev.akarah.kt2df.compiler.codetemplate.varitem.values.BlockTag
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.SkippedItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VarItem
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.buildJsonArray
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

@Serializable
class ArgsImpl(
    val slots: MutableMap<String, ArgsSlot> = linkedMapOf(),
    val mode: Mode = Mode.CHEST
) : Args {
    data class ChestSlot(val slot: Int, val item: VarItem) {
        fun json(codeblockId: String, action: String): JsonObject {
            return buildJsonObject {
                put("slot", slot)
                put("item", item.json(codeblockId, action))
            }
        }
    }

    companion object {
        fun toItemArray(args: ArgsImpl, itemOffset: Int): Pair<List<ChestSlot>, Int> {
            val slots = mutableListOf<ChestSlot>()

            var count = 0
            var idx = itemOffset
            for(entry in args.slots) {
                val slot = entry.value
                when(slot) {
                    is ArgsSlot.Choice -> {
                        val comb = toItemArray(
                            slot.value as ArgsImpl,
                            idx
                        )
                        slots.addAll(comb.first)
                        idx += comb.second
                        count += comb.second
                    }
                    is ArgsSlot.Plural -> {
                        for(elem in slot.values) {
                            slots.add(ChestSlot(idx, elem))
                            idx++
                            count++
                        }
                    }
                    is ArgsSlot.PluralListRef -> {
                        slots.add(ChestSlot(idx, slot.value))
                        idx++
                        count++
                    }
                    is ArgsSlot.Singleton if slot.value is SkippedItem -> {}
                    is ArgsSlot.Singleton if slot.value !is BlockTag -> {
                        slots.add(ChestSlot(idx, slot.value))
                        idx++
                        count++
                    }
                    else -> {}
                }
            }

            var idx2 = 26
            val rv = args.slots.entries.reversed().associate { it.toPair() }
            for(entry in rv) {
                val slot = entry.value
                if(slot is ArgsSlot.Singleton && slot.value is BlockTag) {
                    slots.add(ChestSlot(slot.value.slot ?: idx2, slot.value))
                    idx2--
                }
            }

            return Pair(slots, count)
        }
    }
    enum class Mode {
        CHEST,
        SLOTS
    }

    override fun keys(): Set<String> {
        return this.slots.keys
    }

    override fun skip(): Args {
        slots["${slots.size}"] = ArgsSlot.Singleton(SkippedItem)
        return this
    }

    override fun singleton(
        item: VarItem
    ): Args {
        slots["${slots.size}"] = ArgsSlot.Singleton(item)
        return this
    }

    override fun singleton(
        slot: String,
        item: VarItem
    ): Args {
        slots[slot] = ArgsSlot.Singleton(item)
        return this
    }

    override fun pluralListRef(
        slot: String,
        list: VarItem
    ): Args {
        slots[slot] = ArgsSlot.PluralListRef(list)
        return this
    }

    override fun plural(list: List<VarItem>): Args {
        slots["${slots.size}"] = ArgsSlot.Plural(list)
        return this
    }

    override fun plural(
        slot: String,
        list: List<VarItem>
    ): Args {
        slots[slot] = ArgsSlot.Plural(list)
        return this
    }

    override fun choice(
        slot: String,
        variant: Int,
        elements: Args
    ): Args {
        slots[slot] = ArgsSlot.Choice(variant, elements)
        return this
    }

    override fun lookup(slot: String): ArgsSlot? {
        return this.slots[slot]
    }

    override fun json(codeblockId: String, action: String): JsonObject {
        val t = this
        when(mode) {
            Mode.CHEST -> {
                return buildJsonObject {
                    put("items", buildJsonArray {
                        for(slot in toItemArray(t, 0).first) {
                            add(slot.json(codeblockId, action))
                        }
                    })
                }
            }
            Mode.SLOTS -> TODO()
        }
    }
}