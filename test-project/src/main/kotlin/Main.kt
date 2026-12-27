import diamondfire.component.DataComponent
import diamondfire.events.EventHandler
import diamondfire.events.player.PlayerJoinEvent
import diamondfire.values.Item
import diamondfire.values.Text
import diamondfire.values.listOf

@EventHandler
fun onJoin(event: PlayerJoinEvent) {
    val sword = Item("diamond_sword")
        .with(DataComponent.NAME, Text("cool sword"))

    val list = listOf<String>()
        .append("5")
        .append("10")

    event.player().inventory().addItem(sword)
    event.player().sendMessage(Text(list))
}