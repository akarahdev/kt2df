package diamondfire.values

import diamondfire.intrinsicImplementation
import diamondfire.intrinsics.annotations.NoExport
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_CreateDict_svslsl
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_CreateList_sv
import diamondfire.intrinsics.codeblocks.phantom

fun <K, V> createDict(): DfDict<K, V> {
    val list: DfDict<K, V> = phantom()
    SET_VARIABLE_CreateDict_svslsl(list)
    return list
}

@NoExport
abstract class DfDict<K, V> {

}

