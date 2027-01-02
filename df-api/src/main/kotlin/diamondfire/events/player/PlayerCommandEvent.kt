package diamondfire.events.player

import diamondfire.intrinsics.annotations.NoExport
import diamondfire.values.Player
import diamondfire.values.gval

class PlayerCommandEvent(
    val player: Player,
    val command: String
) {
    companion object {
        fun create(): PlayerCommandEvent {
            return PlayerCommandEvent(
                Player(gval("UUID", "Default")),
                gval("Event Command", "Default")
            )
        }
    }
}