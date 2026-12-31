package diamondfire.component

import diamondfire.intrinsics.codeblocks.ENTITY_ACTION__SetName__tsc
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetItemDura_tsvsi
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetMaxAmount_svsi
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_HiddenComponents_tsvsipl
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetItemDura_tsvsisn
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetItemMaxDura_svsisn
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetMaxAmount_svsisn
import diamondfire.intrinsics.codeblocks.SET_VARIABLE__GetItemLore__svsi
import diamondfire.intrinsics.codeblocks.SET_VARIABLE__GetItemName__svsi
import diamondfire.intrinsics.codeblocks.SET_VARIABLE__SetItemLore__svsiv1pl
import diamondfire.intrinsics.codeblocks.SET_VARIABLE__SetItemName__svsip1
import diamondfire.intrinsics.codeblocks.phantom
import diamondfire.values.Entity
import diamondfire.item.Item
import diamondfire.collections.List
import diamondfire.values.Text
import diamondfire.values.gval
import diamondfire.collections.listOf

interface DataComponent<T> {
    companion object {
        val NAME: ItemEntityComponent<Text> = NameComponent
        val LORE: ItemWriteComponent<List<Text>> = LoreComponent
        val HIDDEN_COMPONENTS: ItemWriteComponent<List<DataComponent<*>>> = HiddenComponent
        val DAMAGE: ItemComponent<Int> = DurabilityComponent
        val MAX_DAMAGE: ItemWriteComponent<Int> = MaxDurabilityComponent
    }

    fun id(): String
}

interface ItemComponent<T> : ItemWriteComponent<T>, ItemReadComponent<T> {
}

interface ItemWriteComponent<T> : DataComponent<T> {
    fun applyToItem(item: Item, value: T): Item
}

interface ItemReadComponent<T> : DataComponent<T> {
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
        out = gval("Name ", "Selection")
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

internal object MaxStackSizeComponent : ItemComponent<Int> {
    override fun applyToItem(
        item: Item,
        value: Int
    ): Item {
        val out: Item = phantom()
        SET_VARIABLE_SetMaxAmount_svsisn(out, item, value)
        return out
    }

    override fun getFromItem(item: Item): Int {
        val out: Int = phantom()
        SET_VARIABLE_GetMaxAmount_svsi(out, item)
        return out
    }

    override fun id(): String = "minecraft:max_stack_size"
}

internal object DurabilityComponent : ItemComponent<Int> {
    override fun applyToItem(
        item: Item,
        value: Int
    ): Item {
        val out: Item = phantom()
        SET_VARIABLE_SetItemDura_tsvsisn("Set Damage", out, item, value)
        return out
    }

    override fun getFromItem(item: Item): Int {
        val out: Int = phantom()
        SET_VARIABLE_GetItemDura_tsvsi("Get Damage", out, item)
        return out
    }

    override fun id(): String = "minecraft:damage"
}

internal object MaxDurabilityComponent : ItemWriteComponent<Int> {
    override fun applyToItem(
        item: Item,
        value: Int
    ): Item {
        val out: Item = phantom()
        SET_VARIABLE_SetItemMaxDura_svsisn(out, item, value)
        return out
    }

    override fun id(): String = "minecraft:max_damage"
}

internal object HiddenComponent : ItemWriteComponent<List<DataComponent<*>>> {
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

    override fun id(): String = "minecraft:hidden_components"
}