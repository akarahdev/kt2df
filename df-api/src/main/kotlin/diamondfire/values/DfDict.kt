package diamondfire.values

import diamondfire.intrinsicImplementation
import diamondfire.intrinsics.annotations.NoExport
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_CreateDict_svslsl
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_CreateList_sv

fun <K, V> createList(): DfDict<K, V> {
    val list: DfDict<K, V> = gval("Current Health", "Default")
    SET_VARIABLE_CreateDict_svslsl(list)
    return list
}

@NoExport
abstract class DfDict<K, V> {

}

