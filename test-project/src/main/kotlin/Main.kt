import diamondfire.events.EventHandler
import diamondfire.events.player.PlayerCommandEvent
import diamondfire.events.player.PlayerJoinEvent
import diamondfire.values.Attribute
import diamondfire.values.Item
import diamondfire.values.Text
import diamondfire.values.createList
import diamondfire.values.loc

@EventHandler
fun onJoin(event: PlayerJoinEvent) {
    var tmp = 10
    val p = event.player()
    p.sendMessage(Text(-tmp))
    p.sendMessage(Text(tmp == tmp))
    p.sendMessage(Text(tmp != tmp))
    p.sendMessage(Text(tmp === tmp))
    p.sendMessage(Text(tmp--))
    p.sendMessage(Text(!true))
    p.sendMessage(Text(null ?: tmp))
    p.sendMessage(Text(tmp.toString()))
    p.sendMessage(Text(tmp.toDouble()))
    p.sendMessage(Text("a" + tmp))
    p.sendMessage(Text("a".length))
    for(idx in 1..5) {

    }

    p.sendMessage(Text(tmp is Int))
}

@EventHandler
fun onCommand(event: PlayerCommandEvent) {
    val list = createList<String>()
    list.append("hi")
    list.append("abc")
    list.append("meow")
    event.player().sendMessage(Text(list))
}