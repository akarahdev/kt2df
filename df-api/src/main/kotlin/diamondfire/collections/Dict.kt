package diamondfire.collections

import diamondfire.intrinsics.annotations.NoExport
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_CreateDict_svslsl
import diamondfire.intrinsics.codeblocks.phantom

fun <K, V> createDict(): Dict<K, V> {
    val list: Dict<K, V> = phantom()
    SET_VARIABLE_CreateDict_svslsl(list)
    return list
}

@NoExport
abstract class Dict<K, V> {

}

