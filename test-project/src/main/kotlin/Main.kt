import diamondfire.component.DataComponent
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
    val sword = Item("diamond_sword")
        .set(DataComponent.NAME, Text("cool sword"))
    event.player().inventory().addItem(sword)
}