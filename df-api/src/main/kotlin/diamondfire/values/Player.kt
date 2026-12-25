package diamondfire.values

import diamondfire.intrinsics.codeblocks.PLAYER_ACTION_GiveItems_p1sn
import diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SendMessage_tttp1
import diamondfire.intrinsics.codeblocks.PLAYER_ACTION_Teleport_ttsl
import diamondfire.intrinsics.codeblocks.SELECT_OBJECT_PlayerName_p1
import diamondfire.intrinsics.codeblocks.SELECT_OBJECT_Reset_

class Player(val name: String) : Selection, Audience {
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

    fun inventory(): Inventory {
        return PlayerInventory(this.name)
    }

    fun setAttribute(attribute: PlayerAttribute, value: Double) {
        attribute.applyToPlayer(this, value)
    }

    internal fun select() {
        SELECT_OBJECT_PlayerName_p1(this.name)
    }

    internal fun deselect() {
        SELECT_OBJECT_Reset_()
    }
}

internal class PlayerInventory(val name: String) : Inventory {
    override fun addItem(item: Item) {
        select()
        PLAYER_ACTION_GiveItems_p1sn(item, 1)
        deselect()
    }

    internal fun select() {
        SELECT_OBJECT_PlayerName_p1(this.name)
    }

    internal fun deselect() {
        SELECT_OBJECT_Reset_()
    }
}