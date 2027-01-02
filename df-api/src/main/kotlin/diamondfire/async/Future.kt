package diamondfire.async

interface Future<T> {
    fun await(): T
}

interface StartableFuture<T> : Future<T> {
    fun start()
}