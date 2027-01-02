package diamondfire.entity

import diamondfire.async.Future
import diamondfire.collections.List
import diamondfire.collections.listOf
import diamondfire.database.Bucket
import diamondfire.intrinsics.codeblocks.PLAYER_ACTION_GiveItems_p1sn
import diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SendMessage_tttp1
import diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetSlotItem_sisn
import diamondfire.intrinsics.codeblocks.PLAYER_ACTION_Teleport_ttsl
import diamondfire.intrinsics.codeblocks.SELECT_OBJECT_PlayerName_p1
import diamondfire.intrinsics.codeblocks.SELECT_OBJECT_Reset_
import diamondfire.item.Inventory
import diamondfire.item.Item
import diamondfire.math.Location
import diamondfire.values.Audience
import diamondfire.values.PlayerAttribute
import diamondfire.values.Selection
import diamondfire.values.Text
import diamondfire.values.gval

class Player(val uuid: String) : Selection, Audience {
    override fun teleport(loc: Location) {
        select()
        PLAYER_ACTION_Teleport_ttsl("False", "False", loc)
        deselect()
    }

    override fun sendMessage(message: Text) {
        select()
        PLAYER_ACTION_SendMessage_tttp1("Regular", "Add spaces", "True", message)
        deselect()
    }

    fun health(): Double {
        select()
        val o = gval<Double>("Current Health", "Selection")
        deselect()
        return o
    }

    val inventory: Inventory
        get() = PlayerInventory(this.uuid)

    fun openInventory(inventory: Inventory) {
        inventory.open(this)
    }

    fun setAttribute(attribute: PlayerAttribute, value: Double) {
        attribute.applyToPlayer(this, value)
    }

    fun data(): Future<Bucket> {
        return Bucket.load("player-data/${this.uuid}")
    }

    internal fun select() {
        SELECT_OBJECT_PlayerName_p1(this.uuid)
    }

    internal fun deselect() {
        SELECT_OBJECT_Reset_()
    }
}

internal class PlayerInventory(val name: String) : Inventory {
    override val items: List<Item>
        get() {
            select()
            val out = gval<List<Item>>("Full Inventory Items", "Selection")
            deselect()
            return out
        }

    override fun addItem(item: Item) {
        select()
        PLAYER_ACTION_GiveItems_p1sn(item, 1)
        deselect()
    }

    override fun setItemInSlot(item: Item, slot: Int) {
        select()
        PLAYER_ACTION_SetSlotItem_sisn(item, slot)
        deselect()
    }

    internal fun select() {
        SELECT_OBJECT_PlayerName_p1(this.name)
    }

    internal fun deselect() {
        SELECT_OBJECT_Reset_()
    }
}

internal class CustomMenu(val rows: Int, override var items: List<Item>) : Inventory {
    constructor(rows: Int) : this(rows, listOf()) {
        for(_ in 1..(rows * 9)) {
            items.append(Item("air"))
        }
    }

    override fun addItem(item: Item) {
        TODO("Not yet implemented")
    }

    override fun setItemInSlot(item: Item, slot: Int) {
        items.set(slot, item)
    }
}