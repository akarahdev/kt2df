import diamondfire.playeraction.sendMessage
import diamondfire.values.text

class MyClass(val x: Int, val y: Int, val z: Int) {
    fun doWork(): Int {
        sendMessage(text("<rainbow>${this.x} ${this.y} ${this.z}"))
        return this.x
    }
}

fun main() {
    val instance = MyClass(10, 15, 20)
    instance.doWork()
}