package diamondfire.async

fun <T> Future<T>.startAndAwait(): T {
    this.start()
    return this.await()
}

fun <T, U> Future<T>.compose(fut: Future<U>): Future<U> {
    val outer = this
    return Process {
        outer.start()
        outer.await()

        fut.start()
        fut.await()
    }
}

fun <T, U> Future<T>.then(func: (T) -> U): Future<U> {
    val outer = this
    return Process {
        outer.start()
        func(outer.await())
    }
}

fun <T, U> Future<T>.map(func: (T) -> U): Future<U> {
    val outer = this
    return Process {
        outer.start()
        func(outer.await())
    }
}