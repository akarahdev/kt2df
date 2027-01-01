import diamondfire.collections.Box
import diamondfire.events.EventHandler
import diamondfire.events.player.PlayerJoinEvent
import diamondfire.values.Text

class TestClass {

}

@EventHandler
fun onJoin(event: PlayerJoinEvent) {
    val t = TestClass()
    if(t is TestClass) {
        event.player().sendMessage(Text("woa"))
    }
}