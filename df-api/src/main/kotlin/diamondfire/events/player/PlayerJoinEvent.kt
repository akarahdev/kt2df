package diamondfire.events.player

import diamondfire.entity.Player
import diamondfire.values.gval

class PlayerJoinEvent(
    val player: Player
) {
    companion object {
        fun create(): PlayerJoinEvent {
            return PlayerJoinEvent(Player(gval("UUID", "Default")))
        }
    }
}