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
import diamondfire.intrinsics.annotations.PassThisByRef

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
    fun applyToItem(@PassThisByRef item: Item, value: T)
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
    override fun applyToItem(item: Item, value: Text) {
        SET_VARIABLE__SetItemName__svsip1(item, item, value)
    }

    override fun getFromItem(item: Item): Text {
        val out = phantom<Text>()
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
        @PassThisByRef item: Item,
        value: List<Text>
    ) {
        SET_VARIABLE__SetItemLore__svsiv1pl(item, item, value)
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
        @PassThisByRef item: Item,
        value: Int
    ) {
        SET_VARIABLE_SetMaxAmount_svsisn(item, item, value)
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
        @PassThisByRef item: Item,
        value: Int
    ) {
        SET_VARIABLE_SetItemDura_tsvsisn("Set Damage", item, item, value)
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
        @PassThisByRef item: Item,
        value: Int
    ) {
        SET_VARIABLE_SetItemMaxDura_svsisn(item, item, value)
    }

    override fun id(): String = "minecraft:max_damage"
}

internal object HiddenComponent : ItemWriteComponent<List<DataComponent<*>>> {
    override fun applyToItem(
        @PassThisByRef item: Item,
        value: List<DataComponent<*>>
    ) {
        val idList = listOf<String>()
        for(component in value) {
            idList.append(component.id())
        }

        SET_VARIABLE_HiddenComponents_tsvsipl("Hide", item, item, idList)
    }

    override fun id(): String = "minecraft:hidden_components"
}