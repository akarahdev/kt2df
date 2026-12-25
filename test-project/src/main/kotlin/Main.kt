import diamondfire.events.EventHandler
import diamondfire.events.player.PlayerCommandEvent
import diamondfire.events.player.PlayerJoinEvent
import diamondfire.values.Attribute
import diamondfire.values.Item
import diamondfire.values.Text
import diamondfire.values.createList
import diamondfire.values.loc
import org.w3c.dom.Attr

@EventHandler
fun onJoin(event: PlayerJoinEvent) {
    var tmp = 10
    val p = event.player()
    p.sendMessage(Text("mraow"))
    p.setAttribute(Attribute.ATTACK_SPEED, 1024.0)
}

@EventHandler
fun onCommand(event: PlayerCommandEvent) {
    val list = createList<String>()
    list.append("hi")
    list.append("abc")
    list.append("meow")
    event.player().sendMessage(Text(list))
}