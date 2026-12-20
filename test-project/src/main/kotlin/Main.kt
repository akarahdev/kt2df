import diamondfire.playeraction.sendMessage
import diamondfire.values.text

interface Animal {
    fun speak()
}

class Dog : Animal {
    override fun speak() {
        sendMessage(text("bark!! arf!! :3"))
    }
}

class Cat : Animal {
    override fun speak() {
        sendMessage(text("mrraooow :3"))
    }
}

fun getAnimal(): Animal {
    return Cat()
}

fun main() {
    getAnimal().speak()
}