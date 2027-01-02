package diamondfire.database

import diamondfire.async.Future
import diamondfire.async.Suspend
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_SaveBucket_svstst
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_SaveUnloadBucket_svstst
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_eq_svsa
import diamondfire.intrinsics.codeblocks.phantom
import diamondfire.values.bvar

class Bucket internal constructor(val id: String) {
    companion object {
        fun load(id: String): Suspend<Bucket> {
            return BucketFuture(id)
        }
    }

    operator fun <T> get(key: BucketKey<T>): T {
        return bvar(key.id, this.id)
    }

    operator fun <T> set(key: BucketKey<T>, value: T) {
        SET_VARIABLE_eq_svsa(
            bvar(key.id, this.id),
            value
        )
    }

    fun save() {
        val out: String = phantom()
        SET_VARIABLE_SaveBucket_svstst(
            out,
            this.id
        )
    }

    fun unload() {
        val out: String = phantom()
        SET_VARIABLE_SaveUnloadBucket_svstst(
            out,
            this.id
        )
    }
}