package diamondfire.values

import diamondfire.intrinsics.codeblocks.PLAYER_ACTION_Teleport_ttsl
import diamondfire.intrinsics.codeblocks.SELECT_OBJECT_EntityUUID_p1
import diamondfire.intrinsics.codeblocks.SELECT_OBJECT_Reset_

class Entity(val name: String) : Selection {
    override fun teleport(loc: Location) {
        select()
        PLAYER_ACTION_Teleport_ttsl("False", "False", loc)
        deselect()
    }

    internal fun select() {
        SELECT_OBJECT_EntityUUID_p1(this.name)
    }

    internal fun deselect() {
        SELECT_OBJECT_Reset_()
    }
}