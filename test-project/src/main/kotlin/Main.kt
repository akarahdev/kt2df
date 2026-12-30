import diamondfire.component.DataComponent
import diamondfire.events.EventHandler
import diamondfire.events.player.PlayerJoinEvent
import diamondfire.values.Item
import diamondfire.values.Player
import diamondfire.values.Text
import diamondfire.values.listOf

fun lambdaTest(player: Player, lambda: (Int) -> Int) {
    player.sendMessage(Text(lambda(5)))
}

fun lambdaTest2(player: Player, lambda: (Int) -> Int) {
    player.sendMessage(Text(lambda(5)))
}

@EventHandler
fun onJoin(event: PlayerJoinEvent) {
    val incoming = 5
    lambdaTest(event.player()) { it * incoming }
}