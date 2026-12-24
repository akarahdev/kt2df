import diamondfire.events.EventHandler
import diamondfire.events.player.PlayerCommandEvent
import diamondfire.events.player.PlayerJoinEvent
import diamondfire.values.Item
import diamondfire.values.Text
import diamondfire.values.createList
import diamondfire.values.loc

@EventHandler
fun onJoin(event: PlayerJoinEvent) {
    val p = event.player()
    p.teleport(loc(20.0, 50.0, 20.0))
    p.inventory().addItem(Item("diamond_sword").setCount(4))
}

@EventHandler
fun onCommand(event: PlayerCommandEvent) {
    val list = createList<String>()
    list.append("hi")
    list.append("abc")
    list.append("meow")
    event.player().sendMessage(Text(list))
}