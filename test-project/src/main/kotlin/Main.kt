import diamondfire.events.EventHandler
import diamondfire.events.player.PlayerCommandEvent
import diamondfire.events.player.PlayerJoinEvent
import diamondfire.values.loc

@EventHandler
fun onJoin(event: PlayerJoinEvent) {
    event.player.teleport(loc(20.0, 50.0, 20.0))
}

@EventHandler
fun onCommand(event: PlayerCommandEvent) {

}