class MyThing(val x: Int) {

}

fun main() {
    for(i in 1..1000) {
        val x = MyThing(5)
    }
}

