import diamondfire.async.Future
import diamondfire.async.Process
import diamondfire.async.then
import diamondfire.async.map
import diamondfire.events.EventHandler
import diamondfire.events.player.PlayerJoinEvent
import diamondfire.values.Text

@EventHandler
fun onJoin(event: PlayerJoinEvent) {
    val player = event.player()
    var p: Future<Int> = Process { 10 }

    for(idx in 1..25) {
        p = p.map { it * 2 }
    }

    val p2 = p.then { player.sendMessage(Text(it)) }
    p2.start()
}