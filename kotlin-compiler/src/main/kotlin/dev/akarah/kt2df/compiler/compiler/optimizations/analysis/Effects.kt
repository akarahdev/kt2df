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
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.BucketVariableItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.BlockTag
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.ParameterItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.PhantomItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VarItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VariableItem
import java.util.IdentityHashMap

/** What a block does with a variable in one of its argument positions. */
internal enum class Access {
    /** Only the variable's value matters, so any item with the same value could take its place. */
    READ,

    /** Only the variable's value matters, but it has to be a variable: a parameter that the function never changes. */
    READ_VARIABLE,

    /** The variable is always overwritten, and its previous value is not used. */
    WRITE,

    /** The variable itself matters: it may be read, written, or both. */
    REFERENCE;

    val writes: Boolean get() = this == WRITE || this == REFERENCE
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

/** Whether this parameter is only used to give a value to the caller, who always passes a line variable to it. */
internal fun ParameterItem.isOutput() =
    type == DfType.VARIABLE && (name == "return" || name.startsWith(EXIT_PREFIX))

private const val RECEIVER = "local-<this>"

/** The spaces are part of the name. Without them, it is an older action that also counts down. */
internal const val RANGE = " Range "

internal val COMPARISONS = setOf("=", "!=", ">", ">=", "<", "<=")

/** Whether this loop compares its arguments before every iteration. */
internal fun Repeat.isWhile() = action == "While" && subAction in COMPARISONS

/** The actions outside of Set Variable and Repeat that take a variable to write to. */
private val ACTIONS_WITH_OUTPUT = setOf(
    "FilterRay", "GetDialogText", "GetDialogNumber", "GetItemCooldown", "GetCustomTag", "GetAllEntityTags"
)

/** Works out which variables blocks read and write. [templates] is used to look up the parameters of functions. */
internal class Effects(private val templates: List<CodeData>) {
    private class Signature(val name: String, val blocks: List<TemplateElement>) {
        val parameters: List<ParameterItem> = (blocks.first() as Function).args

        /** Parameters that are passed by reference, but never changed by the function or anything it calls. */
        val readOnly: MutableSet<String> =
            if(blocks.any { element -> element.arguments().any { it.item.isLineVar() && '%' in it.item.data } }) {
                mutableSetOf()
            } else {
                parameters.filter { it.type == DfType.VARIABLE && !it.isOutput() }.mapTo(mutableSetOf()) { it.name }
            }
    }

    private val functions: List<Signature> = templates.mapNotNull { template ->
        (template.blocks.firstOrNull() as? Function)?.let { Signature(it.data, template.blocks) }
    }

    /** Overloads share a name, so it's not possible to tell which one of them is being called. */
    private val signatures: Map<String, Signature> = functions
        .groupBy { it.name }
        .filterValues { it.size == 1 }
        .mapValues { it.value.single() }

    /** All methods with a certain name, without the class. */
    private val methods: Map<String, List<Signature>> = functions
        .filter { function -> function.parameters.any { it.name == RECEIVER } }
        .groupBy { it.name.substringAfterLast('.') }

    init {
        // Assume that nothing is changed until there is a block that does. This repeats because
        // functions can also change their parameters by passing them to another function.
        do {
            var changed = false
            for(function in functions) {
                if(function.readOnly.isEmpty()) continue
                for(element in function.blocks) {
                    // Conditions may need an actual variable, but don't change it.
                    if(element is IfVariable) continue
                    if(function.readOnly.removeAll(writes(element))) changed = true
                }
            }
        } while(changed)
    }

    /** What a single element does, regardless of where it is. */
    inner class Facts(element: TemplateElement) {
        val reads: Set<String> = reads(element)
        val writes: Set<String> = writes(element)
        val overwrites: Set<String> = overwrites(element)
        val writesShared: Boolean = writesShared(element)
        val lineVars: Set<String> =
            element.arguments().filter { it.item.isLineVar() }.mapTo(mutableSetOf()) { (it.item as VariableItem).data }
    }

    /** Most elements stay the same between two analyses of a template, so these are only worked out once. */
    private val facts = IdentityHashMap<TemplateElement, Facts>()

    fun factsOf(element: TemplateElement): Facts = facts.getOrPut(element) { Facts(element) }

    val selections: Selections by lazy { Selections(templates, this) }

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
            is Repeat -> when {
                element.isWhile() -> Access.READ
                // The variable keeps its value if there are no iterations.
                element.action == RANGE && index > 0 -> Access.READ
                else -> Access.REFERENCE
            }
            is StartProcess -> Access.REFERENCE
            is CallFunction -> callAccess(element, index, argument.slot)
            is CodeBlock -> if(element.action() in ACTIONS_WITH_OUTPUT) Access.REFERENCE else Access.READ
            is Bracket -> Access.READ
        }
    }

    private fun callAccess(call: CallFunction, index: Int, slot: String): Access {
        val signature = signatures[call.data]
        if(signature != null) {
            return parameterAccess(signature, signature.parameters.getOrNull(index))
        }
        // Virtual calls and overloads: rely on how calls are generated, which names the slots after the
        // parameters. Only the result and the receiver are ever passed by reference. Constructors call
        // their receiver `local-<this>`, and always take it by reference.
        return when {
            slot == "return" -> Access.WRITE
            slot == "<this>" -> receiverAccess(call.data.substringAfterLast('.'))
            slot == "local-<this>" || slot.toIntOrNull() != null -> Access.REFERENCE
            else -> Access.READ
        }
    }

    private fun parameterAccess(signature: Signature, parameter: ParameterItem?): Access = when {
        parameter == null -> Access.REFERENCE
        parameter.type != DfType.VARIABLE -> Access.READ
        parameter.isOutput() -> Access.WRITE
        parameter.name in signature.readOnly -> Access.READ_VARIABLE
        else -> Access.REFERENCE
    }

    /** What a method does with its receiver, if any method with this name could be the one that is called. */
    private fun receiverAccess(method: String): Access {
        val possible = methods[method].orEmpty().map { signature ->
            parameterAccess(signature, signature.parameters.find { it.name == RECEIVER })
        }
        return when {
            possible.isEmpty() || Access.REFERENCE in possible -> Access.REFERENCE
            Access.READ_VARIABLE in possible -> Access.READ_VARIABLE
            else -> Access.READ
        }
    }

    /** Line variables that a call passes by reference, which the function could tell apart from a copy of them. */
    fun passedByReference(element: TemplateElement): Set<String> =
        if(element is CallFunction) lineVars(element) { it != Access.READ } else setOf()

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

    /**
     * Line variables that this element gives a value to without needing the previous one, as long as it can be
     * trusted that the variable was not initialized before. Unlike with [overwrites], the block might also be
     * able to use the previous value, or to leave the variable as it is.
     */
    fun initializes(element: TemplateElement): Set<String> {
        val hasOutput = when(element) {
            is SetVariable -> element.action in OPAQUE
            is CodeBlock -> element.action() in ACTIONS_WITH_OUTPUT
            is Bracket -> false
        }
        return if(hasOutput) lineVars(element) { it == Access.REFERENCE } else setOf()
    }

    /** Line variables that might have a new value after this element. */
    fun writes(element: TemplateElement): Set<String> = lineVars(element) { it.writes }

    private fun lineVars(element: TemplateElement, filter: (Access) -> Boolean): Set<String> =
        element.arguments()
            .filter { it.item.isLineVar() && filter(access(element, it)) }
            .mapTo(mutableSetOf()) { (it.item as VariableItem).data }

    /** Whether variables outside of the line scope might have a new value after this element. */
    fun writesShared(element: TemplateElement): Boolean = when(element) {
        is Bracket, is Else, is IfVariable -> false
        is Repeat if element.action == "Forever" || element.isWhile() -> false
        is Repeat if element.action == RANGE -> element.arguments().any { it.index == 0 && !it.item.isLineVar() }
        is Control -> element.action !in setOf("Return", "StopRepeat", "Skip")
        is SetVariable -> element.action in OPAQUE ||
                element.arguments().any {
                    (it.item is BucketVariableItem || it.item is VariableItem && !it.item.isLineVar()) &&
                            access(element, it).writes
                }
        else -> true
    }

    /** Whether this sets several variables, or does more than setting them, such as waiting for something to load. */
    fun isOpaque(element: SetVariable): Boolean = element.action in OPAQUE

    /** The variable this block sets, if setting it is the only thing the block does. */
    fun pureTarget(element: TemplateElement): String? {
        if(element !is SetVariable || element.action in OPAQUE) return null
        val target = element.arguments().find { it.index == 0 }?.item ?: return null
        return if(target.isLineVar()) target.data else null
    }

    /** Whether this only says that a variable will be initialized later. */
    fun isPhantom(element: TemplateElement): Boolean = copy(element)?.second is PhantomItem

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
