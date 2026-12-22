package diamondfire.values

import diamondfire.intrinsics.codeblocks.playeraction.playerTeleport
import diamondfire.intrinsics.codeblocks.selectobject.selectPlayerName
import diamondfire.intrinsics.codeblocks.selectobject.selectReset

class Player(val name: String) {
    fun teleport(loc: Location) {
        selectPlayerName(name)
        playerTeleport(loc)
        selectReset()
    }

    fun health(): Double {
        selectPlayerName(name)
        val o = gval<Double>("Current Health", "Selection")
        selectReset()
        return o
    }
}