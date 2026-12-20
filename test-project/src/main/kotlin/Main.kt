import diamondfire.playeraction.sendMessage
import diamondfire.values.text

fun main() {
    for(i in 1..10) {
        sendMessage(text("$i"))
    }
}

