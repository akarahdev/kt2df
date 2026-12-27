package diamondfire.component

import diamondfire.intrinsics.codeblocks.ENTITY_ACTION__SetName__tsc
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_HiddenComponents_tsvsipl
import diamondfire.intrinsics.codeblocks.SET_VARIABLE__GetItemLore__svsi
import diamondfire.intrinsics.codeblocks.SET_VARIABLE__GetItemName__svsi
import diamondfire.intrinsics.codeblocks.SET_VARIABLE__SetItemLore__svsiv1pl
import diamondfire.intrinsics.codeblocks.SET_VARIABLE__SetItemName__svsip1
import diamondfire.intrinsics.codeblocks.phantom
import diamondfire.values.Entity
import diamondfire.values.Item
import diamondfire.values.List
import diamondfire.values.Text
import diamondfire.values.gval
import diamondfire.values.listOf

interface DataComponent<T> {
    companion object {
        val NAME: ItemEntityComponent<Text> = NameComponent
        val LORE: ItemComponent<List<Text>> = LoreComponent
        val HIDDEN_COMPONENTS: ItemComponent<List<DataComponent<*>>> = HiddenComponent
    }

    fun id(): String
}

interface ItemComponent<T> : DataComponent<T> {
    fun applyToItem(item: Item, value: T): Item
    fun getFromItem(item: Item): T
}

interface EntityComponent<T> : DataComponent<T> {
    fun applyToEntity(entity: Entity, value: T)
    fun getFromEntity(entity: Entity): T
}

interface ItemEntityComponent<T> : ItemComponent<T>, EntityComponent<T>

internal object NameComponent : ItemEntityComponent<Text> {
    override fun applyToItem(item: Item, value: Text): Item {
        val out: Item = phantom()
        SET_VARIABLE__SetItemName__svsip1(out, item, value)
        return out
    }

    override fun getFromItem(item: Item): Text {
        val out: Text = phantom()
        SET_VARIABLE__GetItemName__svsi(out, item)
        return out
    }

    override fun applyToEntity(entity: Entity, value: Text) {
        entity.select()
        ENTITY_ACTION__SetName__tsc("Default", value)
        entity.deselect()
    }

    override fun getFromEntity(entity: Entity): Text {
        var out: Text = phantom()
        entity.select()
        out = gval("Name", "Selection")
        entity.deselect()
        return out
    }

    override fun id(): String = "minecraft:item_name"
}

internal object LoreComponent : ItemComponent<List<Text>> {
    override fun applyToItem(
        item: Item,
        value: List<Text>
    ): Item {
        val out: Item = phantom()
        SET_VARIABLE__SetItemLore__svsiv1pl(out, item, value)
        return out
    }

    override fun getFromItem(item: Item): List<Text> {
        val out: List<Text> = phantom()
        SET_VARIABLE__GetItemLore__svsi(out, item)
        return out
    }

    override fun id(): String = "minecraft:lore"
}

internal object HiddenComponent : ItemComponent<List<DataComponent<*>>> {
    override fun applyToItem(
        item: Item,
        value: List<DataComponent<*>>
    ): Item {
        var idList = listOf<String>()
        for(component in value) {
            idList = idList.append(component.id())
        }

        val out: Item = phantom()
        SET_VARIABLE_HiddenComponents_tsvsipl("Hide", out, item, idList)
        return out
    }

    override fun getFromItem(item: Item): List<DataComponent<*>> {
        return listOf()
    }

    override fun id(): String = "minecraft:hidden_components"

}