import diamondfire.events.EventHandler
import diamondfire.events.player.PlayerCommandEvent
import diamondfire.events.player.PlayerJoinEvent
import diamondfire.values.Text
import diamondfire.values.createList
import diamondfire.values.loc

@EventHandler
fun onJoin(event: PlayerJoinEvent) {
    val p = event.player()
    p.teleport(loc(20.0, 50.0, 20.0))

    val x = 4
    val y = ((x + 11) / 3) / 2
    val z = ((y + 3) - 2)
    if(x > (y + z)) {
        p.sendMessage(Text("true"))
    } else {
        p.sendMessage(Text("false"))
    }
}

@EventHandler
fun onCommand(event: PlayerCommandEvent) {
    val list = createList<String>()
    list.append("hi")
    list.append("abc")
    list.append("meow")
    event.player().sendMessage(Text(list))
}