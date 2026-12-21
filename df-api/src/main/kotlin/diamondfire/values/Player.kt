package diamondfire.values

import diamondfire.codeblocks.playeraction.playerTeleport
import diamondfire.codeblocks.selectobject.selectNone
import diamondfire.codeblocks.selectobject.selectPlayerByName

class Player(val name: String) {
    fun teleport(loc: Location) {
        selectPlayerByName(name)
        playerTeleport(loc)
        selectNone()
    }
}