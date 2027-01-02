package diamondfire.async

interface Future<T> {
    fun await(): T
}