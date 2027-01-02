import diamondfire.collections.Box
import diamondfire.database.Bucket
import diamondfire.database.BucketKey
import diamondfire.events.EventHandler
import diamondfire.events.player.PlayerJoinEvent
import diamondfire.values.Text

fun execute(func: () -> Unit) {
    func()
}

@EventHandler
fun onJoin(event: PlayerJoinEvent) {
    execute {
        event.player().sendMessage(Text("mraow"))
    }
}