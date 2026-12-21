package dev.akarah.kt2df.compiler.compiler.codegen

import dev.akarah.kt2df.compiler.codetemplate.block.Bracket
import dev.akarah.kt2df.compiler.codetemplate.block.CallFunction
import dev.akarah.kt2df.compiler.codetemplate.block.Control
import dev.akarah.kt2df.compiler.codetemplate.block.IfVariable
import dev.akarah.kt2df.compiler.codetemplate.block.Repeat
import dev.akarah.kt2df.compiler.codetemplate.block.SetVariable
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.Args
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.BlockTag
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.NumberItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.StringItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VarItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VariableItem
import dev.akarah.kt2df.compiler.compiler.codegen.intrinsics.IntrinsicCtx
import dev.akarah.kt2df.compiler.compiler.codegen.intrinsics.IntrinsicRegistry
import org.jetbrains.kotlin.ir.IrElement
import org.jetbrains.kotlin.ir.declarations.IrAnonymousInitializer
import org.jetbrains.kotlin.ir.declarations.IrVariable
import org.jetbrains.kotlin.ir.expressions.IrBlock
import org.jetbrains.kotlin.ir.expressions.IrBlockBody
import org.jetbrains.kotlin.ir.expressions.IrCall
import org.jetbrains.kotlin.ir.expressions.IrConst
import org.jetbrains.kotlin.ir.expressions.IrConstructorCall
import org.jetbrains.kotlin.ir.expressions.IrDelegatingConstructorCall
import org.jetbrains.kotlin.ir.expressions.IrDoWhileLoop
import org.jetbrains.kotlin.ir.expressions.IrExpressionBody
import org.jetbrains.kotlin.ir.expressions.IrGetField
import org.jetbrains.kotlin.ir.expressions.IrGetObjectValue
import org.jetbrains.kotlin.ir.expressions.IrGetValue
import org.jetbrains.kotlin.ir.expressions.IrInstanceInitializerCall
import org.jetbrains.kotlin.ir.expressions.IrReturn
import org.jetbrains.kotlin.ir.expressions.IrSetField
import org.jetbrains.kotlin.ir.expressions.IrSetValue
import org.jetbrains.kotlin.ir.expressions.IrStringConcatenation
import org.jetbrains.kotlin.ir.expressions.IrTypeOperatorCall
import org.jetbrains.kotlin.ir.expressions.IrWhen
import org.jetbrains.kotlin.ir.expressions.IrWhileLoop
import org.jetbrains.kotlin.ir.util.dump
import org.jetbrains.kotlin.ir.util.isOverridable
import org.jetbrains.kotlin.ir.util.kotlinFqName
import org.jetbrains.kotlin.ir.util.properties
import org.jetbrains.kotlin.ir.visitors.IrVisitor

class TGExprCodegen : IrVisitor<VarItem, CodegenCtx>() {
    override fun visitElement(
        element: IrElement,
        data: CodegenCtx
    ): VarItem {
        TODO("Unsupported element\n${element.dump()}\n")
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

    override fun visitTypeOperator(expression: IrTypeOperatorCall, data: CodegenCtx): VarItem {
        return expression.argument.accept(this, data)
    }

    override fun visitGetValue(expression: IrGetValue, data: CodegenCtx): VarItem {
        return data.localVar(expression.symbol.owner.name.asString())
    }

    override fun visitSetValue(expression: IrSetValue, data: CodegenCtx): VarItem {
        val value = expression.value.accept(this, data)
        val variable = data.localVar(expression.symbol.owner.name.identifier)
        data.blocks.add(SetVariable(
            "=",
            Args.create()
                .singleton("0", variable)
                .singleton("1", value)
        ))
        return variable
    }

    override fun visitVariable(declaration: IrVariable, data: CodegenCtx): VarItem {
        if(declaration.initializer != null) {
            val value = declaration.initializer!!.accept(this, data)
            val variable = data.localVar(declaration.symbol.owner.name.asString())
            data.blocks.add(SetVariable(
                "=",
                Args.create()
                    .singleton("0", variable)
                    .singleton("1", value)
            ))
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
        data.blocks.add(SetVariable(
            "=",
            Args.create()
                .singleton("0", data.returnVar())
                .singleton("1", expression.value.accept(this, data))
        ))
        data.emit(Control(
            "Return",
            Args.create()
        ))
        return data.returnVar()
    }

    override fun visitCall(expression: IrCall, data: CodegenCtx): VarItem {
        val functionParameters = expression.symbol.owner.parameters
        val ourParameters = expression.arguments
        val retVar = data.tempVar()

        val owner = expression.symbol.owner

        val args = Args.create()
            .singleton("return", retVar)

        val varItems = mutableListOf<VarItem>()
        for([idx, element] in functionParameters.withIndex()) {
            val value = ourParameters[idx] ?: functionParameters[idx].defaultValue!!
            val varItem = value.accept(this, data)
            args.singleton(
                functionParameters[idx].name.asString(),
                varItem
            )
            varItems.add(varItem)
        }

        val foundIntrinsic = IntrinsicRegistry.lookup(expression.symbol.owner.kotlinFqName.asString())
        if(foundIntrinsic != null) {
            val ctx = IntrinsicCtx(expression, data, varItems, retVar)
            foundIntrinsic(ctx)
            return retVar
        }

        val foundIntrinsic2 = IntrinsicRegistry.lookup(
            expression.symbol.owner.parent.kotlinFqName.asString() + "." +
                    (expression.symbol.owner.name.identifierOrNullIfSpecial ?: "")
        )
        if(foundIntrinsic2 != null) {
            val ctx = IntrinsicCtx(expression, data, varItems, retVar)
            foundIntrinsic2(ctx)
            return retVar
        }

        if(owner.isOverridable) {
            data.emit(CallFunction(
                $"%entry(%var(${(varItems[0] as VariableItem).data}),__class)." + owner.name.asString(),
                args
            ))
        } else {
            data.emit(CallFunction(
                owner.kotlinFqName.asString(),
                args
            ))
        }



        return retVar
    }

    override fun visitConstructorCall(expression: IrConstructorCall, data: CodegenCtx): VarItem {
        val functionParameters = expression.symbol.owner.parameters
        val ourParameters = expression.arguments
        val retVar = data.tempVar()
        val allocation = data.allocateAtRuntime(
            expression.symbol.owner.kotlinFqName.asString().removeSuffix(".<init>")
        )

        val args =  Args.create()
            .singleton("return", retVar)
            .singleton(data.localVar("this").data, allocation)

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

        data.emit(CallFunction(
            expression.symbol.owner.kotlinFqName.asString(),
            args
        ))

        return allocation
    }

    override fun visitDelegatingConstructorCall(expression: IrDelegatingConstructorCall, data: CodegenCtx): VarItem {
        // TODO: add delegation
        return NumberItem("0")
    }

    override fun visitInstanceInitializerCall(expression: IrInstanceInitializerCall, data: CodegenCtx): VarItem {

        expression.classSymbol.owner.properties.forEach {
            val result = it.backingField?.initializer?.accept(this, data)
            if(result != null) {
                data.emit(SetVariable(
                    "SetDictValue",
                    Args.create()
                        .singleton("0", VariableItem("%var(${ data.localVar("this").data })", VariableItem.Scope.GAME))
                        .singleton("1", StringItem(it.name.asString()))
                        .singleton("2", result)
                ))
            }
        }

        expression.classSymbol.owner.declarations.filterIsInstance<IrAnonymousInitializer>().forEach { it ->
            it.accept(this, data)
        }

        return NumberItem("0")
    }

    override fun visitGetField(expression: IrGetField, data: CodegenCtx): VarItem {
        val receiverValue = expression.receiver!!.accept(this, data)
        val tmp = data.tempVar()
        data.emit(SetVariable(
            "=",
            Args.create()
                .singleton("0", tmp)
                .singleton("1", receiverValue)
        ))
        val out = data.tempVar()
        data.emit(SetVariable(
            "GetDictValue",
            Args.create()
                .singleton("0", out)
                .singleton("1", VariableItem("%var(${tmp.data})", VariableItem.Scope.GAME))
                .singleton("2", StringItem(expression.symbol.owner.name.asString()))
        ))
        return out;
    }

    override fun visitSetField(expression: IrSetField, data: CodegenCtx): VarItem {
        val receiverValue = expression.receiver!!.accept(this, data)
        val tmp = data.tempVar()
        data.emit(SetVariable(
            "=",
            Args.create()
                .singleton("0", tmp)
                .singleton("1", receiverValue)
        ))
        val out = data.tempVar()
        data.emit(SetVariable(
            "SetDictValue",
            Args.create()
                .singleton("0", VariableItem("%var(${tmp.data})", VariableItem.Scope.GAME))
                .singleton("1", StringItem(expression.symbol.owner.name.asString()))
                .singleton("2", expression.value.accept(this, data))
        ))
        return out
    }

    override fun visitStringConcatenation(expression: IrStringConcatenation, data: CodegenCtx): VarItem {
        val items = expression.arguments.map { it.accept(this, data) }
        val tmp = data.tempVar()
        data.emit(SetVariable(
            "String",
            Args.create()
                .singleton("0", BlockTag("Text Value Merging", "No spaces"))
                .singleton("1", tmp)
                .plural("2", items)
        ))
        return tmp
    }

    override fun visitWhen(expression: IrWhen, data: CodegenCtx): VarItem {
        val out = data.tempVar()
        data.emit(Repeat("Forever", Args.create()))
        data.emit(Bracket(Bracket.Direction.OPEN, Bracket.Kind.REPEAT))
        for(branch in expression.branches) {
            val condValue = branch.condition.accept(this, data)
            data.emit(IfVariable(
                "=",
                Args.create()
                    .singleton("0", condValue)
                    .plural("1", listOf(data.TRUE))
            ))
            data.emit(Bracket(Bracket.Direction.OPEN, Bracket.Kind.NORMAL))
            data.emit(SetVariable(
                "=",
                Args.create()
                    .singleton("0", out)
                    .singleton("1", branch.result.accept(this, data))
            ))
            data.emit(Control("StopRepeat", Args.create()))
            data.emit(Bracket(Bracket.Direction.CLOSE, Bracket.Kind.NORMAL))
        }
        data.emit(Control("StopRepeat", Args.create()))
        data.emit(Bracket(Bracket.Direction.CLOSE, Bracket.Kind.REPEAT))
        return out
    }

    override fun visitWhileLoop(loop: IrWhileLoop, data: CodegenCtx): VarItem {
        data.emit(Repeat("Forever", Args.create()))
        data.emit(Bracket(Bracket.Direction.OPEN, Bracket.Kind.REPEAT))

        val condValue = loop.condition.accept(this, data)

        data.emit(IfVariable(
            "=",
            Args.create()
                .singleton("0", condValue)
                .plural("1", listOf(data.FALSE))
        ))
        data.emit(Bracket(Bracket.Direction.OPEN, Bracket.Kind.NORMAL))
        data.emit(Control("StopRepeat", Args.create()))
        data.emit(Bracket(Bracket.Direction.CLOSE, Bracket.Kind.NORMAL))
        loop.body?.accept(this, data)

        data.emit(Bracket(Bracket.Direction.CLOSE, Bracket.Kind.REPEAT))
        return data.UNIT
    }

    override fun visitDoWhileLoop(loop: IrDoWhileLoop, data: CodegenCtx): VarItem {
        data.emit(Repeat("Forever", Args.create()))
        data.emit(Bracket(Bracket.Direction.OPEN, Bracket.Kind.REPEAT))

        loop.body?.accept(this, data)

        val condValue = loop.condition.accept(this, data)

        data.emit(IfVariable(
            "=",
            Args.create()
                .singleton("0", condValue)
                .plural("1", listOf(data.FALSE))
        ))
        data.emit(Bracket(Bracket.Direction.OPEN, Bracket.Kind.NORMAL))
        data.emit(Control("StopRepeat", Args.create()))
        data.emit(Bracket(Bracket.Direction.CLOSE, Bracket.Kind.NORMAL))

        data.emit(Bracket(Bracket.Direction.CLOSE, Bracket.Kind.REPEAT))

        return data.UNIT
    }

    override fun visitGetObjectValue(expression: IrGetObjectValue, data: CodegenCtx): VarItem {
        val fqName = expression.symbol.owner.kotlinFqName.asString()
        val objectVar = VariableItem("object.$fqName", VariableItem.Scope.GAME);
        data.emit(IfVariable(
            "VarExists",
            Args.create()
                .singleton("0", objectVar),
            "NOT"
        ))
        data.emit(Bracket(Bracket.Direction.OPEN, Bracket.Kind.NORMAL))

        val tmp = data.allocateAtRuntime(fqName)
        val retVar = data.tempVar()

        val args =  Args.create()
            .singleton("return", retVar)
            .singleton(data.localVar("this").data, tmp)

        data.emit(CallFunction(
            "${expression.symbol.owner.kotlinFqName.asString()}.<init>",
            args
        ))

        data.emit(SetVariable(
            "=",
            Args.create()
                .singleton("0", objectVar)
                .singleton("1", tmp)
        ))

        data.emit(Bracket(Bracket.Direction.CLOSE, Bracket.Kind.NORMAL))
        return objectVar
    }
}