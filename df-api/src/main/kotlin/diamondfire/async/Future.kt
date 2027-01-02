package diamondfire.async

import diamondfire.collections.Tuple2
import diamondfire.intrinsics.annotations.Process
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_eq_svsa
import diamondfire.intrinsics.codeblocks.gameVar

interface Suspend<T> {
    companion object {
        fun <R1, R2, F1: Future<R1>, F2: Future<R2>> allOf(f1: F1, f2: F2): Tuple2<R1, R2> {
            f1.start()
            f2.start()
            val r1 = f1.await()
            val r2 = f2.await()
            return Tuple2(r1, r2)
        }
    }

    fun await(): T
}

interface Future<T> : Suspend<T> {
    fun start()
}

@Process
internal fun <T> runAsProcess(storeIn: String, func: () -> T) {
    SET_VARIABLE_eq_svsa(gameVar(storeIn), func())
}