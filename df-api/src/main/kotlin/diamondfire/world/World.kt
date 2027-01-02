package diamondfire.values

import diamondfire.collections.List
import diamondfire.entity.CustomMenu
import diamondfire.entity.Player
import diamondfire.intrinsics.codeblocks.CONTROL_Wait_tsn
import diamondfire.intrinsics.codeblocks.SELECT_OBJECT_AllEntities_
import diamondfire.intrinsics.codeblocks.SELECT_OBJECT_Reset_
import diamondfire.item.Inventory

interface World {
    companion object {
        fun get(): World {
            return WorldImpl
        }
    }

    fun createCustomMenu(rows: Int): Inventory {
        return CustomMenu(rows)
    }

    fun allPlayers(): List<Player> {
        val plist = gval<List<String>>("Plot Player UUIDs", "Default")
        return plist.map { Player(it) }
    }

    fun allEntities(): List<Entity> {
        SELECT_OBJECT_AllEntities_()
        val plist = gval<List<String>>("Selection Target UUIDs", "Default")
        SELECT_OBJECT_Reset_()
        return plist.map { Entity(it) }
    }

    fun wait(ticks: Int) {
        CONTROL_Wait_tsn("Ticks", ticks)
    }
}

internal object WorldImpl : World {

}