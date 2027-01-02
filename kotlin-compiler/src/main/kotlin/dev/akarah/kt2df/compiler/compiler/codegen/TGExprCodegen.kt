package dev.akarah.kt2df.compiler.compiler.codegen

import dev.akarah.kt2df.compiler.codetemplate.CodeData
import dev.akarah.kt2df.compiler.codetemplate.block.Control
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.Args
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.args
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.BlockTag
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.NumberItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.SkippedItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.StringItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VarItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VariableItem
import dev.akarah.kt2df.compiler.compiler.codegen.intrinsics.IntrinsicCtx
import dev.akarah.kt2df.compiler.compiler.codegen.intrinsics.IntrinsicRegistry
import org.jetbrains.kotlin.ir.IrElement
import org.jetbrains.kotlin.ir.declarations.IrAnonymousInitializer
import org.jetbrains.kotlin.ir.declarations.IrFile
import org.jetbrains.kotlin.ir.declarations.IrFunction
import org.jetbrains.kotlin.ir.declarations.IrParameterKind
import org.jetbrains.kotlin.ir.declarations.IrSimpleFunction
import org.jetbrains.kotlin.ir.declarations.IrVariable
import org.jetbrains.kotlin.ir.declarations.nameWithPackage
import org.jetbrains.kotlin.ir.expressions.IrBlock
import org.jetbrains.kotlin.ir.expressions.IrBlockBody
import org.jetbrains.kotlin.ir.expressions.IrBranch
import org.jetbrains.kotlin.ir.expressions.IrBreak
import org.jetbrains.kotlin.ir.expressions.IrBreakContinue
import org.jetbrains.kotlin.ir.expressions.IrCall
import org.jetbrains.kotlin.ir.expressions.IrConst
import org.jetbrains.kotlin.ir.expressions.IrConstructorCall
import org.jetbrains.kotlin.ir.expressions.IrDelegatingConstructorCall
import org.jetbrains.kotlin.ir.expressions.IrDoWhileLoop
import org.jetbrains.kotlin.ir.expressions.IrErrorCallExpression
import org.jetbrains.kotlin.ir.expressions.IrErrorExpression
import org.jetbrains.kotlin.ir.expressions.IrExpression
import org.jetbrains.kotlin.ir.expressions.IrExpressionBody
import org.jetbrains.kotlin.ir.expressions.IrGetField
import org.jetbrains.kotlin.ir.expressions.IrGetObjectValue
import org.jetbrains.kotlin.ir.expressions.IrGetValue
import org.jetbrains.kotlin.ir.expressions.IrInstanceInitializerCall
import org.jetbrains.kotlin.ir.expressions.IrReturn
import org.jetbrains.kotlin.ir.expressions.IrSetField
import org.jetbrains.kotlin.ir.expressions.IrSetValue
import org.jetbrains.kotlin.ir.expressions.IrStringConcatenation
import org.jetbrains.kotlin.ir.expressions.IrTypeOperator
import org.jetbrains.kotlin.ir.expressions.IrTypeOperatorCall
import org.jetbrains.kotlin.ir.expressions.IrWhen
import org.jetbrains.kotlin.ir.expressions.IrWhileLoop
import org.jetbrains.kotlin.ir.types.classFqName
import org.jetbrains.kotlin.ir.util.dump
import org.jetbrains.kotlin.ir.util.isOverridable
import org.jetbrains.kotlin.ir.util.kotlinFqName
import org.jetbrains.kotlin.ir.util.properties
import org.jetbrains.kotlin.ir.visitors.IrVisitor
import org.jetbrains.kotlin.name.Name

class TGExprCodegen(
    val file: IrFile,
    val extraTemplates: MutableList<CodeData> = mutableListOf()
) : IrVisitor<VarItem, CodegenCtx>() {
    companion object {
        /**
         * The name that a function is defined and called with. Definitions and calls must both use this,
         * since functions that no call matches are removed.
         *
         * @param overridableClass Replaces the class of the function, for calls that pick it at runtime.
         *
         * TODO: rewrite as human i have like 0 clue whats happening???
         */
        fun callSig(func: IrFunction, overridableClass: String? = null, overridableName: String? = null): String {
            val exportName = func.exportName()

            val baseName = when {
                overridableName != null -> overridableName
                else -> func.name.asString()
            }

            val name = when {
                overridableClass != null -> "$overridableClass.$baseName"
                else -> exportName ?: func.kotlinFqName.asString()
            }

            // Overrides can have more specific types, but are called with the signature of what they override.
            var root = func
            while(root is IrSimpleFunction) {
                root = root.overriddenSymbols.firstOrNull()?.owner ?: break
            }

            val parameters = root.parameters.filter {
                when(it.kind) {
                    // This is always the class itself, which is different for every override.
                    IrParameterKind.DispatchReceiver -> false
                    // Exported extensions stand in for members, where this would be the dispatch receiver.
                    IrParameterKind.ExtensionReceiver -> exportName == null
                    else -> true
                }
            }
            return name + parameters.joinToString("", "(", ")") { it.type.classFqName?.asString() ?: "?" }
        }

        private fun IrFunction.exportName(): String? {
            val exportAs = annotations.findByClass("diamondfire.intrinsics.annotations.ExportAs") ?: return null
            return (exportAs.argumentMapping[Name.identifier("name")] as IrConst).value.toString()
        }
    }

    override fun visitElement(
        element: IrElement,
        data: CodegenCtx
    ): VarItem {
        TODO("Unsupported element\n${element.dump()}\n")
    }

    override fun visitErrorExpression(expression: IrErrorExpression, data: CodegenCtx): VarItem {
        return NumberItem("0")
    }

    override fun visitErrorCallExpression(expression: IrErrorCallExpression, data: CodegenCtx): VarItem {
        return NumberItem("0")
    }

    override fun visitConst(expression: IrConst, data: CodegenCtx): VarItem = when(expression.value) {
        is Int, is Float, is Long, is Double -> NumberItem(expression.value.toString())
        is Unit -> data.UNIT
        is String -> StringItem(expression.value.toString())
        true -> data.TRUE
        false -> data.FALSE
        null -> data.NULL
        else -> TODO("Unsupported element ${expression.value} ${expression.value!!::class} ${expression.kind}")
    }

    private fun typeMatches(expression: IrTypeOperatorCall, fqName: String, data: CodegenCtx): VarItem {
        val out = data.tempVar()
        val baseValue = expression.argument.accept(this, data)
        when(val fqName = expression.typeOperand.classFqName!!.asString()) {
            else -> {
                data.ifVar(
                    "DictValueEquals",
                    Args.create()
                        .singleton(baseValue)
                        .singleton(data.str("__class"))
                        .plural(data.str(fqName))
                ) {
                    data.setVar("=", Args.create().singleton(out).singleton(data.TRUE))
                }
                data.elseBlock {
                    data.setVar("=", Args.create().singleton(out).singleton(data.FALSE))
                }
            }
        }

        return out
    }

    override fun visitTypeOperator(expression: IrTypeOperatorCall, data: CodegenCtx): VarItem {
        return when(expression.operator) {
            IrTypeOperator.CAST -> expression.argument.accept(this, data)
            IrTypeOperator.IMPLICIT_CAST -> expression.argument.accept(this, data)
            IrTypeOperator.IMPLICIT_NOTNULL -> TODO()
            IrTypeOperator.IMPLICIT_COERCION_TO_UNIT -> {
                expression.argument.accept(this, data)
                data.UNIT
            }
            IrTypeOperator.IMPLICIT_INTEGER_COERCION -> expression.argument.accept(this, data)
            IrTypeOperator.SAFE_CAST -> TODO()
            IrTypeOperator.INSTANCEOF -> typeMatches(expression, expression.type.classFqName!!.asString(), data)
            IrTypeOperator.NOT_INSTANCEOF -> {
                val out = data.tempVar()
                val b = typeMatches(expression, expression.type.classFqName!!.asString(), data)
                data.ifVar("=", Args.create().singleton(b).singleton(data.TRUE)) {
                    data.setVar("=", Args.create().singleton(out).singleton(data.FALSE))
                }
                data.elseBlock {
                    data.setVar("=", Args.create().singleton(out).singleton(data.TRUE))
                }
                out
            }
            IrTypeOperator.SAM_CONVERSION -> TODO()
            IrTypeOperator.IMPLICIT_DYNAMIC_CAST -> TODO()
            IrTypeOperator.REINTERPRET_CAST -> TODO()
        }
    }

    override fun visitGetValue(expression: IrGetValue, data: CodegenCtx): VarItem {
        return data.localVar(expression.symbol.owner.name.asString())
    }

    override fun visitSetValue(expression: IrSetValue, data: CodegenCtx): VarItem {
        val value = expression.value.accept(this, data)
        val variable = data.localVar(expression.symbol.owner.name.identifier)
        data.setVar("=", args { singleton(variable); singleton(value); })
        return variable
    }

    override fun visitVariable(declaration: IrVariable, data: CodegenCtx): VarItem {
        if(declaration.initializer != null) {
            val value = declaration.initializer!!.accept(this, data)
            val variable = data.localVar(declaration.symbol.owner.name.asString())
            data.setVar("=", args { singleton(variable); singleton(value); })
            return variable
        }
        return data.UNIT
    }

    override fun visitBlockBody(body: IrBlockBody, data: CodegenCtx): VarItem {
        body.statements.forEach { it.accept(this, data) }
        return data.UNIT
    }

    override fun visitBlock(expression: IrBlock, data: CodegenCtx): VarItem {
        var last: VarItem = data.UNIT
        expression.statements.forEach { last = it.accept(this, data) }
        return last
    }

    override fun visitExpressionBody(body: IrExpressionBody, data: CodegenCtx): VarItem {
        return body.expression.accept(this, data)
    }

    override fun visitReturn(expression: IrReturn, data: CodegenCtx): VarItem {
        data.setVar("=", args {
            singleton(data.returnVar());
            singleton(expression.value.accept(this@TGExprCodegen, data))
        })
        data.control("Return", Args.create())
        return data.returnVar()
    }

    override fun visitCall(expression: IrCall, data: CodegenCtx): VarItem {
        val functionParameters = expression.symbol.owner.parameters
        val ourParameters = expression.arguments
        val retVar = data.tempVar()


        val process = expression.symbol.owner.annotations.findByClass("diamondfire.intrinsics.annotations.Process")

        val args = Args.create()

        if(process != null) {
            args.singleton(BlockTag("Local Variables", "Don't copy"))
            args.singleton(BlockTag("Target Mode", "With current targets"))
        }

        args.singleton("return", retVar)

        val fqFunctionName = expression.symbol.owner.kotlinFqName.asString()

        val foundIntrinsic = IntrinsicRegistry.lookup(fqFunctionName)

        val varItems = mutableListOf<VarItem>()
        for([idx, element] in functionParameters.withIndex()) {
            if(fqFunctionName.startsWith("diamondfire.intrinsics.codeblocks")
                && ourParameters[idx] == null) {
                varItems.add(SkippedItem)
                continue
            }
            val value = ourParameters[idx] ?: functionParameters[idx].defaultValue!!
            val varItem = value.accept(this, data)
            args.singleton(
                functionParameters[idx].name.asString(),
                varItem
            )
            varItems.add(varItem)
        }

        if(foundIntrinsic != null) {
            val ctx = IntrinsicCtx(expression, data, varItems, retVar)
            val overridden = foundIntrinsic(ctx)
            return overridden ?: retVar
        }

        val foundIntrinsic2 = IntrinsicRegistry.lookup(
            expression.symbol.owner.parent.kotlinFqName.asString() + "." +
                    (expression.symbol.owner.name.identifierOrNullIfSpecial ?: "")
        )
        if(foundIntrinsic2 != null) {
            val ctx = IntrinsicCtx(expression, data, varItems, retVar)
            val overridden = foundIntrinsic2(ctx)
            return overridden ?: retVar
        }


        val funcCallSig = callSig(
            expression.symbol.owner,
            if(expression.symbol.owner.isOverridable) {
                "%entry(${(varItems[0] as VariableItem).data},__class)"
            } else {
                null
            }
        )

        if(data.debug) {
            data.setVar(
                "AppendValue",
                Args.create()
                    .singleton(VariableItem("kt2df.stacktrace", VariableItem.Scope.LOCAL))
                    .singleton(data.str(
                        "${this.file.nameWithPackage}:${this.file.fileEntry.getLineNumber(expression.startOffset)}"
                    ))
            )
        }


        if(process == null) {
            data.callFunction(
                funcCallSig,
                args
            )
        } else {
            data.startProcess(
                funcCallSig,
                args
            )
        }

        if(data.debug) {
            data.setVar(
                "PopListValue",
                Args.create()
                    .singleton(VariableItem("_", VariableItem.Scope.LINE))
                    .singleton(VariableItem("kt2df.stacktrace", VariableItem.Scope.LOCAL))
            )
        }

        return retVar
    }

    override fun visitConstructorCall(expression: IrConstructorCall, data: CodegenCtx): VarItem {
        val functionParameters = expression.symbol.owner.parameters
        val ourParameters = expression.arguments
        val retVar = data.tempVar()
        val allocation = data.tempVar()

        data.setVar("CreateDict", args { singleton(allocation) })
        data.setVar("SetDictValue", args {
            singleton(allocation);
            singleton(StringItem("__class"))
            singleton(StringItem(expression.symbol.owner.parent.kotlinFqName.asString()))
        })

        val args =  Args.create()
            .singleton("return", retVar)
            .singleton(data.localVar("<this>").data, allocation)

        val varItems = mutableListOf<VarItem>()

        for ([idx, element] in functionParameters.withIndex()) {
            val value = ourParameters[idx] ?: element.defaultValue!!
            val varItem = value.accept(this, data)
            args.singleton(
                element.name.asString(),
                varItem
            )
            varItems.add(varItem)
        }

        val funcCallSig = callSig(expression.symbol.owner)

        data.callFunction(
            funcCallSig,
            args
        )

        return allocation
    }

    override fun visitDelegatingConstructorCall(expression: IrDelegatingConstructorCall, data: CodegenCtx): VarItem {
        val constructor = expression.symbol.owner

        if(constructor.parent.kotlinFqName.asString() == "kotlin.Any") return data.UNIT

        val self = data.localVar("<this>")
        val args = Args.create()
            .singleton("return", data.tempVar())
            .singleton(self.data, self)

        for([idx, parameter] in constructor.parameters.withIndex()) {
            val value = expression.arguments[idx] ?: parameter.defaultValue!!
            args.singleton(parameter.name.asString(), value.accept(this, data))
        }

        data.callFunction(callSig(constructor), args)

        return data.UNIT
    }

    override fun visitInstanceInitializerCall(expression: IrInstanceInitializerCall, data: CodegenCtx): VarItem {

        expression.classSymbol.owner.properties.forEach {
            val result = it.backingField?.initializer?.accept(this, data)
            if(result != null) {
                data.setVar("SetDictValue", args {
                    singleton(data.localVar("<this>"))
                    singleton(data.str(it.name.asString()))
                    singleton(result)
                })
            }
        }

        expression.classSymbol.owner.declarations.filterIsInstance<IrAnonymousInitializer>().forEach { it ->
            it.accept(this, data)
        }

        return NumberItem("0")
    }

    override fun visitGetField(expression: IrGetField, data: CodegenCtx): VarItem {
        val receiverValue = expression.receiver!!.accept(this, data)
        val out = data.tempVar()
        data.setVar("GetDictValue", args {
            singleton(out)
            singleton(receiverValue)
            singleton(data.str(expression.symbol.owner.name.asString()))
        })
        return out;
    }

    override fun visitSetField(expression: IrSetField, data: CodegenCtx): VarItem {
        val receiverValue = expression.receiver!!.accept(this, data)
        val out = data.tempVar()
        data.setVar("SetDictValue", args {
            singleton(receiverValue)
            singleton(data.str(expression.symbol.owner.name.asString()))
            singleton(expression.value.accept(this@TGExprCodegen, data))
        })
        return out
    }

    override fun visitStringConcatenation(expression: IrStringConcatenation, data: CodegenCtx): VarItem {
        val items = expression.arguments.map { it.accept(this, data) }
        val tmp = data.tempVar()
        data.setVar("String", args {
            singleton(BlockTag("Text Value Merging", "No spaces"))
            singleton(tmp)
            plural(items)
        })
        return tmp
    }

    override fun visitWhen(expression: IrWhen, data: CodegenCtx): VarItem {
        val out = data.tempVar()

        handleWhenRecursively(out, data, expression.branches.iterator())

        return out
    }

    fun handleWhenRecursively(out: VariableItem, data: CodegenCtx, iter: Iterator<IrBranch>) {
        if(iter.hasNext()) {
            val branch = iter.next()
            val condValue = branch.condition.accept(this@TGExprCodegen, data)
            data.ifVar("=", args { singleton(condValue); plural(data.TRUE); }) {
                data.setVar("=", args {
                    singleton(out);
                    singleton(branch.result.accept(this@TGExprCodegen, data))
                })
            }
            data.elseBlock {
                handleWhenRecursively(out, data, iter)
            }
        }
    }

    override fun visitWhileLoop(loop: IrWhileLoop, data: CodegenCtx): VarItem {
        data.repeat("Forever", args {}) {
            val condValue = loop.condition.accept(this@TGExprCodegen, data)
            data.ifVar("=", args { singleton(condValue); plural(data.FALSE) }) {
                data.control("StopRepeat", args {})
            }

            loop.body?.accept(this@TGExprCodegen, data)
        }

        return data.UNIT
    }

    override fun visitDoWhileLoop(loop: IrDoWhileLoop, data: CodegenCtx): VarItem {
        data.repeat("Forever", args {}) {
            loop.body?.accept(this@TGExprCodegen, data)
            val condValue = loop.condition.accept(this@TGExprCodegen, data)
            data.ifVar("=", args { singleton(condValue); plural(data.FALSE) }) {
                data.control("StopRepeat", args {})
            }

        }

        return data.UNIT
    }

    override fun visitGetObjectValue(expression: IrGetObjectValue, data: CodegenCtx): VarItem {
        val fqName = expression.symbol.owner.kotlinFqName.asString()
        val objectVar = VariableItem("object.$fqName", VariableItem.Scope.GAME)
        data.ifVar("VarExists", args { singleton(objectVar) }, "NOT") {
            data.setVar("CreateDict", args { singleton(objectVar) })
            data.setVar("SetDictValue", args {
                singleton(objectVar);
                singleton(StringItem("__class"))
                singleton(StringItem(expression.symbol.owner.kotlinFqName.asString()))
            })

            val retVar = data.tempVar()

            data.callFunction(
                "${expression.symbol.owner.kotlinFqName.asString()}.<init>()",
                args {
                    singleton("return", retVar);
                    singleton(data.localVar("<this>").data, objectVar)
                }
            )
        }

        return objectVar
    }

    override fun visitBreak(jump: IrBreak, data: CodegenCtx): VarItem {
        data.control("StopRepeat", Args.create())
        return data.num("0")
    }

    override fun visitBreakContinue(jump: IrBreakContinue, data: CodegenCtx): VarItem {
        data.control("Skip", Args.create())
        return data.num("0")
    }
}