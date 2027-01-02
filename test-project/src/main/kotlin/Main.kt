import diamondfire.async.Future
import diamondfire.async.Process
import diamondfire.async.then
import diamondfire.async.map
import diamondfire.collections.dictOf
import diamondfire.collections.listOf
import diamondfire.component.DataComponent
import diamondfire.events.EventHandler
import diamondfire.events.player.PlayerJoinEvent
import diamondfire.item.Item
import diamondfire.values.Text

@EventHandler
fun onJoin(event: PlayerJoinEvent) {
    val dict = dictOf<String, Int>()
    dict["abc"] = 10
    dict["def"] = 20

    event.player.sendMessage(Text(dict))

    val i = Item("diamond")
    i.set(DataComponent.LORE, listOf(
        Text("676767")
    ))

    event.player.inventory.addItem(i)
}