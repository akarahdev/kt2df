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
    lambdaTest(event.player()) { it * 2 }
    lambdaTest2(event.player()) { it * 4 }
    lambdaTest2(event.player()) { it * 2 }
}