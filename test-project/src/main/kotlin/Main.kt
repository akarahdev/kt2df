import diamondfire.component.DataComponent
import diamondfire.events.EventHandler
import diamondfire.events.player.PlayerJoinEvent
import diamondfire.values.Item
import diamondfire.values.Player
import diamondfire.values.Text
import diamondfire.values.listOf

fun lambdaTest(player: Player, lambda: () -> Int) {
    player.sendMessage(Text(lambda()))
}

@EventHandler
fun onJoin(event: PlayerJoinEvent) {
    lambdaTest(event.player()) { 5 }
    lambdaTest(event.player()) { 10 }
    lambdaTest(event.player()) { 15 }
}