package diamondfire.values

import diamondfire.component.ItemComponent
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetItemAmount_svsisn
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetItemType_svsist
import diamondfire.intrinsics.codeblocks.phantom

fun Item(material: String): Item {
    val out: Item = phantom()
    SET_VARIABLE_SetItemType_svsist(out, out, material)
    return out
}

abstract class Item {
    fun withAmount(count: Int): Item {
        val out: Item = phantom()
        SET_VARIABLE_SetItemAmount_svsisn(out, this, count)
        return this
    }

    fun <T> with(component: ItemComponent<T>, value: T): Item {
        return component.applyToItem(this, value)
    }

    fun <T> with(component: ItemComponent<T>): T {
        return component.getFromItem(this)
    }
}

