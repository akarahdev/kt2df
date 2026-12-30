package diamondfire.values

import diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ExpandInv_p1
import diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ExpandInv_pl
import diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetMenuItem_snsi
import diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetSlotItem_sisn
import diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ShowInv_p1
import diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ShowInv_pl

interface Inventory {
    val items: List<Item>

    fun addItem(item: Item)

    fun setItemInSlot(item: Item, slot: Int)

    fun getItemInSlot(slot: Int): Item? {
        return items[slot]
    }

    fun open(player: Player) {
        player.select()
        PLAYER_ACTION_ShowInv_p1(Item("air"))
        PLAYER_ACTION_ExpandInv_p1(Item("air"))
        player.deselect()

        var idx = 1
        for(item in this.items) {
            PLAYER_ACTION_SetMenuItem_snsi(idx, item)
            idx++
        }
    }
}