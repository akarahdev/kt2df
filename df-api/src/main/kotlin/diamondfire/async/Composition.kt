package diamondfire.async

fun <T, U> Future<T>.andThen(fut: Future<U>): Future<U> {
    val outer = this
    return Process {
        outer.start()
        outer.await()

        fut.start()
        fut.await()
    }
}