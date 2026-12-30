import diamondfire.collections.Box
import diamondfire.events.EventHandler
import diamondfire.events.player.PlayerJoinEvent
import diamondfire.values.Item
import diamondfire.values.Plot
import diamondfire.values.Text

@EventHandler
fun onJoin(event: PlayerJoinEvent) {
    val b = Box(10)
    event.player().sendMessage(Text(b))
    event.player().sendMessage(Text(b.get()))
    b.set(15)
    event.player().sendMessage(Text(b))
    event.player().sendMessage(Text(b.get()))
    b.set(30)
    event.player().sendMessage(Text(b))
    event.player().sendMessage(Text(b.get()))
    b.free()
    event.player().sendMessage(Text(b))
    event.player().sendMessage(Text(b.get()))
}