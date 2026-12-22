package diamondfire.events.player

import diamondfire.intrinsics.annotations.NoExport
import diamondfire.values.Player
import diamondfire.values.gval

class PlayerCommandEvent {
    @NoExport
    private constructor()

    val player: Player
        get() = Player(gval("UUID", "Default"))
    val command: String
        get() = gval("Event Command", "Default")
}