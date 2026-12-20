import diamondfire.playeraction.sendMessage
import diamondfire.values.text

fun main() {
    var i = 0;
    while(i < 10) {
        sendMessage(text("$i"))
        i++;
    }
}