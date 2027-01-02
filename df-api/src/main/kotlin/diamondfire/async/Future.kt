package diamondfire.async

import diamondfire.collections.Tuple2

interface Future<T> {
    companion object {
        fun <R1, R2, F1: StartableFuture<R1>, F2: StartableFuture<R2>> allOf(f1: F1, f2: F2): Tuple2<R1, R2> {
            f1.start()
            f2.start()
            val r1 = f1.await()
            val r2 = f2.await()
            return Tuple2(r1, r2)
        }
    }

    fun await(): T
}

interface StartableFuture<T> : Future<T> {
    fun start()
}