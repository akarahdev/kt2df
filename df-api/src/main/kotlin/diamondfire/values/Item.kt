package diamondfire.values

import diamondfire.component.DataComponent
import diamondfire.component.ItemComponent
import diamondfire.intrinsicImplementation
import diamondfire.intrinsics.annotations.NoExport
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetItemAmount_svsisn
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetItemType_svsist
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetItemType_svst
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

    fun <T> set(component: ItemComponent<T>, value: T): Item {
        return component.applyToItem(this, value)
    }

    fun <T> get(component: ItemComponent<T>): T {
        return component.getFromItem(this)
    }
}

