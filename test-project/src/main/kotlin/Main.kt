import diamondfire.async.Process
import diamondfire.async.andThen
import diamondfire.events.EventHandler
import diamondfire.events.player.PlayerJoinEvent
import diamondfire.values.Text

@EventHandler
fun onJoin(event: PlayerJoinEvent) {
    val player = event.player()
    val p = Process {
        player.sendMessage(Text("mraow 1"))
    }.andThen(Process {
        player.sendMessage(Text("mraow 2"))
    }).andThen(Process {
        player.sendMessage(Text("mraow 3"))
    }).andThen(Process {
        player.sendMessage(Text("mraow 4"))
    }).andThen(Process {
        player.sendMessage(Text("mraow 5"))
    })
    p.start()
}