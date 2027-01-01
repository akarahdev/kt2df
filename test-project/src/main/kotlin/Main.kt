import diamondfire.collections.Box
import diamondfire.events.EventHandler
import diamondfire.events.player.PlayerJoinEvent
import diamondfire.values.Text

class TestClass {

}

class TestClass2 {

}

fun g(): Any {
    return TestClass()
}

@EventHandler
fun onJoin(event: PlayerJoinEvent) {
    val t = g()
    when(t) {
        is TestClass2 -> {
            event.player().sendMessage(Text("woa 2"))
        }
        is TestClass -> {
            event.player().sendMessage(Text("woa 1"))
        }
    }
}