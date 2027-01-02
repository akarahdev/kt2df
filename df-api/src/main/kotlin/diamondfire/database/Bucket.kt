package diamondfire.database

import diamondfire.async.Future
import diamondfire.async.Process
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_LoadBucket_svstst
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_SaveBucket_svstst
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_SaveUnloadBucket_svstst
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_eq_svsa
import diamondfire.intrinsics.codeblocks.phantom
import diamondfire.values.bvar

class Bucket internal constructor(val id: String) {
    companion object {
        fun load(id: String): Future<Bucket> {
            return Process {
                val result: String = phantom()
                SET_VARIABLE_LoadBucket_svstst(result, id)
                Bucket(id)
            }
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

    fun save(): Future<Unit> {
        return Process {
            val out: String = phantom()
            SET_VARIABLE_SaveBucket_svstst(
                out,
                this.id
            )
        }
    }

    fun unload(): Future<Unit> {
        return Process {
            val out: String = phantom()
            SET_VARIABLE_SaveUnloadBucket_svstst(
                out,
                this.id
            )
        }
    }
}