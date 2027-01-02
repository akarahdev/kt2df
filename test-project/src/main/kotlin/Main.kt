import diamondfire.collections.Box
import diamondfire.database.Bucket
import diamondfire.database.BucketKey
import diamondfire.events.EventHandler
import diamondfire.events.player.PlayerJoinEvent
import diamondfire.values.Text

@EventHandler
fun onJoin(event: PlayerJoinEvent) {
    val key = BucketKey<String>("mraow")

    val b1 = Bucket.load("meow").await()
    b1[key] = "10"
    b1.unload()

    val b2 = Bucket.load("meow").await()
    event.player().sendMessage(Text(b1[key]))
    b2.unload()
}