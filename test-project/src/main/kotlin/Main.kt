import diamondfire.async.Process
import diamondfire.events.EventHandler
import diamondfire.events.player.PlayerJoinEvent
import diamondfire.values.Text

@EventHandler
fun onJoin(event: PlayerJoinEvent) {
    val p = Process {
        event.player().sendMessage(Text("mraow"))
        15
    }
    p.start()
    val out = p.await()
    event.player().sendMessage(Text(out))
}