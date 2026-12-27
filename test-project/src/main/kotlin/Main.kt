import diamondfire.component.DataComponent
import diamondfire.events.EventHandler
import diamondfire.events.player.PlayerJoinEvent
import diamondfire.values.Item
import diamondfire.values.Text
import diamondfire.values.listOf

@EventHandler
fun onJoin(event: PlayerJoinEvent) {
    var list = listOf<Text>()
    for(i in 1..10) {
        list = list.append(Text(i))
    }

    val sword = Item("diamond_sword")
        .with(DataComponent.NAME, Text("cool sword"))
        .with(DataComponent.LORE, list)
//        .with(DataComponent.HIDDEN_COMPONENTS, listOf(DataComponent.LORE))

    event.player().inventory().addItem(sword)
    event.player().sendMessage(Text(list))
}