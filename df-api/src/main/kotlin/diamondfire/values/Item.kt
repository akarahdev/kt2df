package diamondfire.values

import diamondfire.component.ItemComponent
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

abstract class Item {
    fun withAmount(count: Int): Item {
        val out: Item = phantom()
        SET_VARIABLE_SetItemAmount_svsisn(out, this, count)
        return this
    }

    fun <T> with(component: ItemWriteComponent<T>, value: T): Item {
        return component.applyToItem(this, value)
    }

    fun <T> with(component: ItemReadComponent<T>): T {
        return component.getFromItem(this)
    }
}

