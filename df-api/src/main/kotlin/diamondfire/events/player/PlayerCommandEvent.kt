package diamondfire.events.player

import diamondfire.intrinsics.annotations.NoExport
import diamondfire.values.Player
import diamondfire.values.gval

class PlayerCommandEvent {
    @NoExport
    private constructor()

    fun player(): Player = Player(gval("UUID", "Default"))
    fun command(): String = gval("Event Command", "Default")
}