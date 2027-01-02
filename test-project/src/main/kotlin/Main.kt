import diamondfire.async.Future
import diamondfire.async.Process
import diamondfire.async.then
import diamondfire.async.map
import diamondfire.events.EventHandler
import diamondfire.events.player.PlayerJoinEvent
import diamondfire.values.Text

@EventHandler
fun onJoin(event: PlayerJoinEvent) {
    event.player.sendMessage(Text("mraow"))
}