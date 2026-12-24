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
    val p = event.player()
    val l = loc()
    l.x = 20.0
    l.y = 51.0
    l.z = 20.0
    p.teleport(l)
    p.inventory().addItem(Item("diamond_sword").setCount(4))
    p.setAttribute(Attribute.SCALE, 10.0)
}

@EventHandler
fun onCommand(event: PlayerCommandEvent) {
    val list = createList<String>()
    list.append("hi")
    list.append("abc")
    list.append("meow")
    event.player().sendMessage(Text(list))
}