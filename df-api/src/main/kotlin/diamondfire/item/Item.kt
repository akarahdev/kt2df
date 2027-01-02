package diamondfire.item

import diamondfire.collections.Key
import diamondfire.component.ItemReadComponent
import diamondfire.component.ItemWriteComponent
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetItemAmount_svsisn
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetItemType_svv1st
import diamondfire.intrinsics.codeblocks.phantom

fun Item(material: String): Item {
    val out: Item = phantom()
    SET_VARIABLE_SetItemType_svv1st(out, material)
    return out
}

fun Item(material: Key): Item {
    val out: Item = phantom()
    SET_VARIABLE_SetItemType_svv1st(out, material.toString())
    return out
}

abstract class Item {
    fun setAmount(count: Int): Item {
        SET_VARIABLE_SetItemAmount_svsisn(this, this, count)
        return this
    }

    fun <T> set(component: ItemWriteComponent<T>, value: T) {
        component.applyToItem(this, value)
    }

    fun <T> get(component: ItemReadComponent<T>): T {
        return component.getFromItem(this)
    }
}

