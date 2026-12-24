package diamondfire.values

import diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetItemAmount_svsisn
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetItemType_svsist
import diamondfire.intrinsics.codeblocks.SET_VARIABLE__AddItemAttribute__tttsvsisnst
import diamondfire.intrinsics.codeblocks.phantom

fun Item(material: String): Item {
    val out: Item = phantom()
    SET_VARIABLE_SetItemType_svsist(out, out, material)
    return out
}

abstract class Item {
    fun setCount(count: Int): Item {
        SET_VARIABLE_SetItemAmount_svsisn(this, this, count)
        return this
    }

    fun addAttribute(attribute: Attribute, slot: EquipmentSlot, value: Double): Item {
        SET_VARIABLE__AddItemAttribute__tttsvsisnst(
            attribute.dfId,
            "Add number",
            slot.id,
            this,
            this,
            value
        )
        return this
    }
}

