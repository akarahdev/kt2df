package diamondfire.values

import diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SendMessage_ttt
import diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SendMessage_tttp1
import diamondfire.intrinsics.codeblocks.PLAYER_ACTION_Teleport_ttsl
import diamondfire.intrinsics.codeblocks.SELECT_OBJECT_PlayerName_p1
import diamondfire.intrinsics.codeblocks.SELECT_OBJECT_Reset_

class Player(val name: String) {
    fun teleport(loc: Location) {
        SELECT_OBJECT_PlayerName_p1(this.name)
        PLAYER_ACTION_Teleport_ttsl("False", "False", loc)
        SELECT_OBJECT_Reset_()
    }

    fun sendMessage(text: Text) {
        SELECT_OBJECT_PlayerName_p1(this.name)
        PLAYER_ACTION_SendMessage_tttp1("Regular", "Add spaces", "True", text)
        SELECT_OBJECT_Reset_()
    }

    fun health(): Double {
        SELECT_OBJECT_PlayerName_p1(this.name)
        val o = gval<Double>("Current Health", "Selection")
        SELECT_OBJECT_Reset_()
        return o
    }
}