package dev.akarah.kt2df.compiler.compiler.codegen

import dev.akarah.kt2df.compiler.PluginRegistrar
import dev.akarah.kt2df.compiler.codetemplate.CodeData
import dev.akarah.kt2df.compiler.codetemplate.CodeTemplate
import dev.akarah.kt2df.compiler.codetemplate.block.Function
import dev.akarah.kt2df.compiler.codetemplate.block.SetVariable
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.Args
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.DfType
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.ParameterItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VarItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VariableItem
import org.jetbrains.kotlin.backend.jvm.codegen.AnnotationCodegen.Companion.annotationClass
import org.jetbrains.kotlin.cli.reportException
import org.jetbrains.kotlin.ir.IrElement
import org.jetbrains.kotlin.ir.declarations.IrClass
import org.jetbrains.kotlin.ir.declarations.IrConstructor
import org.jetbrains.kotlin.ir.declarations.IrDeclaration
import org.jetbrains.kotlin.ir.declarations.IrFile
import org.jetbrains.kotlin.ir.declarations.IrProperty
import org.jetbrains.kotlin.ir.declarations.IrSimpleFunction
import org.jetbrains.kotlin.ir.declarations.IrTypeAlias
import org.jetbrains.kotlin.ir.expressions.IrConst
import org.jetbrains.kotlin.ir.expressions.IrExpression
import org.jetbrains.kotlin.ir.util.isOverridable
import org.jetbrains.kotlin.ir.util.kotlinFqName
import org.jetbrains.kotlin.ir.util.render
import org.jetbrains.kotlin.ir.visitors.IrVisitor
import org.jetbrains.kotlin.ir.visitors.IrVisitorVoid
import org.jetbrains.kotlin.ir.visitors.acceptChildrenVoid
import org.jetbrains.kotlin.name.Name

class TGDispatcher(
    val templates: MutableList<CodeTemplate> = mutableListOf()
) : IrVisitorVoid() {
    override fun visitElement(element: IrElement) {
         element.acceptChildrenVoid(this)
    }

    override fun visitFile(declaration: IrFile) {
        for(declaration in declaration.declarations) {
            processDeclaration(declaration)
        }
    }

    private fun processDeclaration(declaration: IrDeclaration) {
        when(declaration) {
            is IrClass -> processClass(declaration)
            is IrSimpleFunction -> processFunction(declaration)
            is IrConstructor -> processConstructor(declaration)
            is IrProperty -> {
                declaration.getter?.let { processDeclaration(it) }
                declaration.setter?.let { processDeclaration(it) }
            }
            is IrTypeAlias -> { /* do nothing */ }
            else -> TODO("Unknown declaration $declaration")
        }
    }

    private fun processClass(declaration: IrClass) {
        for(declaration in declaration.declarations) {
            processDeclaration(declaration)
        }
    }

    private fun processConstructor(constructor: IrConstructor) {
        val ctx = CodegenCtx()
        val body = constructor.body!!

        val args = mutableListOf<ParameterItem>()
        args.add(ParameterItem("return", DfType.VARIABLE))
        args.add(ParameterItem("thisReference", DfType.VARIABLE))

        ctx.emit(Function(constructor.kotlinFqName.asString(), args))

        for([idx, parameter] in constructor.parameters.withIndex()) {
            args.add(ParameterItem(idx.toString(), DfType.ANY))
        }

        for([idx, parameter] in constructor.parameters.withIndex()) {
            ctx.emit(SetVariable(
                "=",
                Args.create()
                    .singleton("0", ctx.localVar(parameter.name.asString()))
                    .singleton("1", VariableItem(idx.toString(), VariableItem.Scope.LINE))
            ))
        }

        ctx.emit(SetVariable(
            "=",
            Args.create()
                .singleton("0", ctx.localVar("this"))
                .singleton("1", VariableItem("thisReference", VariableItem.Scope.LINE))
        ))

        try {
            body.accept(TGExprCodegen(), ctx)
        } catch (e: Exception) {
            PluginRegistrar.configuration.reportException(e)
        }

        templates.add(CodeTemplate(
            "kt2df",
            "h",
            1,
            CodeData(ctx.blocks)
        ))
    }

    private fun processFunction(function: IrSimpleFunction) {
        if(function.isFakeOverride) {
            return
        }

        val ctx = CodegenCtx()
        val body = function.body ?: return

        val args = mutableListOf<ParameterItem>()
        args.add(ParameterItem("return", DfType.VARIABLE))

        for([idx, parameter] in function.parameters.withIndex()) {
            args.add(ParameterItem(idx.toString(), DfType.ANY))
        }

        val annot = function.annotations.find { it.annotationClass.name.asString().contains("ExportAs") }
        if(annot != null) {
            ctx.emit(Function(
                (annot.argumentMapping[Name.identifier("name")] as IrConst).value.toString(),
                args
            ))
        } else {

            ctx.emit(Function(function.kotlinFqName.asString(), args))
        }


        for([idx, parameter] in function.parameters.withIndex()) {
            ctx.emit(SetVariable(
                "=",
                Args.create()
                    .singleton("0", ctx.localVar(parameter.name.asString()))
                    .singleton("1", VariableItem(idx.toString(), VariableItem.Scope.LINE))
            ))
        }

        try {
            body.accept(TGExprCodegen(), ctx)
        } catch (e: Exception) {
            PluginRegistrar.configuration.reportException(e)
        }

        templates.add(CodeTemplate(
            "kt2df",
            "h",
            1,
            CodeData(ctx.blocks)
        ))
    }
}