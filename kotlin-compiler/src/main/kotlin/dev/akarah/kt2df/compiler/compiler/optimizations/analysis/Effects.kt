package dev.akarah.kt2df.compiler.compiler.optimizations.analysis

import dev.akarah.kt2df.compiler.codetemplate.CodeData
import dev.akarah.kt2df.compiler.codetemplate.block.Bracket
import dev.akarah.kt2df.compiler.codetemplate.block.CallFunction
import dev.akarah.kt2df.compiler.codetemplate.block.CodeBlock
import dev.akarah.kt2df.compiler.codetemplate.block.Control
import dev.akarah.kt2df.compiler.codetemplate.block.Else
import dev.akarah.kt2df.compiler.codetemplate.block.Function
import dev.akarah.kt2df.compiler.codetemplate.block.IfVariable
import dev.akarah.kt2df.compiler.codetemplate.block.Repeat
import dev.akarah.kt2df.compiler.codetemplate.block.SetVariable
import dev.akarah.kt2df.compiler.codetemplate.block.StartProcess
import dev.akarah.kt2df.compiler.codetemplate.block.TemplateElement
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.DfType
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.BlockTag
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.ParameterItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VarItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VariableItem

/** What a block does with a variable in one of its argument positions. */
internal enum class Access {
    /** Only the variable's value matters, so any item with the same value could take its place. */
    READ,

    /** The variable is always overwritten, and its previous value is not used. */
    WRITE,

    /** The variable itself matters: it may be read, written, or both. */
    REFERENCE
}

/**
 * Set Variable actions that update their first argument in place, using the values of the others.
 *
 * Any action that isn't listed here or in [OPAQUE] is assumed to only overwrite its first argument, using
 * the values of the others. Many actions also work in place if their optional input is left out, such as
 * `SetCoord(loc, 5)` instead of `SetCoord(loc, loc, 5)`. Intrinsics must always pass that input, or the
 * previous value of the variable is considered unused.
 */
private val IN_PLACE = setOf(
    "+=", "-=", "RmText",
    // Lists
    "AppendValue", "AppendList", "SetListValue", "InsertListValue", "RemoveListValue", "RemoveListIndex",
    // Dictionaries
    "SetDictValue", "AppendDict", "RemoveDictEntry", "ClearDict",
    // Dialogs
    "DialogTitle", "DialogColumns", "SetDialogType", "DialogBodyText", "DialogBodyItem", "AddDialogButton",
    "DialogInputText", "DialogInputOption", "DialogInputBool", "DialogInputRange", "RemDialogInputID"
)

/** Set Variable actions that write to several variables, or do more than setting variables. */
private val OPAQUE = setOf(
    "PopListValue", "DestructureList", "RaycastEntity", "RaycastBlock", "PurgeVars", "WebResponse",
    "LoadBucket", "SaveBucket", "SaveUnloadBucket", "PurgeBucket", "GetBucketVar", "GetBucketVars"
)

private fun SetVariable.isOverwriting() = action !in IN_PLACE && action !in OPAQUE

/**
 * Parameters with this prefix are used by split functions to tell their caller where to continue.
 * Like `return`, these are always set by the function.
 */
internal const val EXIT_PREFIX = "split-exit-"

private val COMPARISONS = setOf("=", "!=", ">", ">=", "<", "<=")

/** The actions outside of Set Variable and Repeat that take a variable to write to. */
private val ACTIONS_WITH_OUTPUT = setOf(
    "FilterRay", "GetDialogText", "GetDialogNumber", "GetItemCooldown", "GetCustomTag", "GetAllEntityTags"
)

/** Works out which variables blocks read and write. [templates] is used to look up the parameters of functions. */
internal class Effects(templates: List<CodeData>) {
    private val signatures: Map<String, List<ParameterItem>> = templates
        .mapNotNull { it.blocks.firstOrNull() as? Function }
        .groupBy { it.data }
        .filterValues { it.size == 1 }
        .mapValues { it.value.single().args }

    /** Names, without the class, of all methods that take their receiver by reference (`@PassThisByRef`). */
    private val receiverByReference: Set<String> = templates
        .mapNotNull { it.blocks.firstOrNull() as? Function }
        .filter { function -> function.args.any { it.name == "local-<this>" && it.type == DfType.VARIABLE } }
        .mapTo(mutableSetOf()) { it.data.substringAfterLast('.') }

    fun access(element: TemplateElement, argument: Argument): Access {
        val index = argument.index ?: return Access.READ
        return when(element) {
            is SetVariable -> when {
                element.action in OPAQUE -> Access.REFERENCE
                index > 0 -> Access.READ
                element.isOverwriting() -> Access.WRITE
                else -> Access.REFERENCE
            }
            is IfVariable -> if(element.action in COMPARISONS) Access.READ else Access.REFERENCE
            is Repeat, is StartProcess -> Access.REFERENCE
            is CallFunction -> callAccess(element, index, argument.slot)
            is CodeBlock -> if(element.action() in ACTIONS_WITH_OUTPUT) Access.REFERENCE else Access.READ
            is Bracket -> Access.READ
        }
    }

    private fun callAccess(call: CallFunction, index: Int, slot: String): Access {
        val signature = signatures[call.data]
        if(signature != null) {
            val parameter = signature.getOrNull(index) ?: return Access.REFERENCE
            return when {
                parameter.type != DfType.VARIABLE -> Access.READ
                parameter.name == "return" || parameter.name.startsWith(EXIT_PREFIX) -> Access.WRITE
                else -> Access.REFERENCE
            }
        }
        // Virtual calls and overloads: rely on how calls are generated, which names the slots after the
        // parameters. Only the result and the receiver are ever passed by reference. Constructors call
        // their receiver `local-this`, and always take it by reference.
        return when {
            slot == "return" -> Access.WRITE
            slot == "<this>" ->
                if(call.data.substringAfterLast('.') in receiverByReference) Access.REFERENCE else Access.READ
            slot == "local-this" || slot.toIntOrNull() != null -> Access.REFERENCE
            else -> Access.READ
        }
    }

    /** The names of all variables whose value this element uses. */
    fun reads(element: TemplateElement): Set<String> {
        val out = mutableSetOf<String>()
        val collect = { text: String -> mapTextReferences(text) { out.add(it); it } }
        element.map(collect) { argument ->
            argument.item.mapText(collect)
            val variable = (argument.item as? BlockTag)?.variable ?: argument.item
            if(variable.isLineVar() && access(element, argument) != Access.WRITE) {
                out.add(variable.data)
            }
            argument.item
        }
        return out
    }

    /** Line variables that always have a new value after this element. */
    fun overwrites(element: TemplateElement): Set<String> = lineVars(element) { it == Access.WRITE }

    /** Line variables that might have a new value after this element. */
    fun writes(element: TemplateElement): Set<String> = lineVars(element) { it != Access.READ }

    private fun lineVars(element: TemplateElement, filter: (Access) -> Boolean): Set<String> =
        element.arguments()
            .filter { it.item.isLineVar() && filter(access(element, it)) }
            .mapTo(mutableSetOf()) { (it.item as VariableItem).data }

    /** Whether variables outside of the line scope might have a new value after this element. */
    fun writesShared(element: TemplateElement): Boolean = when(element) {
        is Bracket, is Else, is IfVariable -> false
        is Control -> element.action !in setOf("Return", "StopRepeat", "Skip")
        is SetVariable -> element.action in OPAQUE ||
                element.arguments().any {
                    it.item is VariableItem && !it.item.isLineVar() && access(element, it) != Access.READ
                }
        else -> true
    }

    /** The variable this block sets, if setting it is the only thing the block does. */
    fun pureTarget(element: TemplateElement): String? {
        if(element !is SetVariable || !element.isOverwriting()) return null
        val target = element.arguments().find { it.index == 0 }?.item ?: return null
        return if(target.isLineVar()) target.data else null
    }

    /** For `target = value`, the target and the value. */
    fun copy(element: TemplateElement): Pair<String, VarItem>? {
        if(element !is SetVariable || element.action != "=") return null
        val target = pureTarget(element) ?: return null
        val value = element.arguments().singleOrNull { it.index == 1 }?.item ?: return null
        return Pair(target, value)
    }
}

@OptIn(kotlin.contracts.ExperimentalContracts::class)
internal fun VarItem.isLineVar(): Boolean {
    kotlin.contracts.contract { returns(true) implies (this@isLineVar is VariableItem) }
    return this is VariableItem && this.scope == VariableItem.Scope.LINE
}
