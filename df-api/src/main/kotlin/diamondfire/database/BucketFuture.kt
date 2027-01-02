package diamondfire.database

import diamondfire.async.Future
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_LoadBucket_svstst
import diamondfire.intrinsics.codeblocks.phantom

class BucketFuture(val id: String) : Future<Bucket> {
    override fun await(): Bucket {
        val result: String = phantom()
        SET_VARIABLE_LoadBucket_svstst(result, id)
        return Bucket(id)
    }
}