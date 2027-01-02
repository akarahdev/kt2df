package dev.akarah.kt2df.compiler.compiler.codegen

import dev.akarah.kt2df.compiler.PluginRegistrar
import dev.akarah.kt2df.compiler.codetemplate.CodeData
import dev.akarah.kt2df.compiler.codetemplate.block.Function
import dev.akarah.kt2df.compiler.codetemplate.block.Process
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.DfType
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.ParameterItem
import dev.akarah.kt2df.compiler.extension.FileStorage
import org.jetbrains.kotlin.backend.common.getCompilerMessageLocation
import org.jetbrains.kotlin.backend.jvm.codegen.AnnotationCodegen.Companion.annotationClass
import org.jetbrains.kotlin.cli.reportException
import org.jetbrains.kotlin.ir.declarations.IrClass
import org.jetbrains.kotlin.ir.declarations.IrConstructor
import org.jetbrains.kotlin.ir.declarations.IrDeclaration
import org.jetbrains.kotlin.ir.declarations.IrField
import org.jetbrains.kotlin.ir.declarations.IrFile
import org.jetbrains.kotlin.ir.declarations.IrProperty
import org.jetbrains.kotlin.ir.declarations.IrSimpleFunction
import org.jetbrains.kotlin.ir.declarations.IrTypeAlias
import org.jetbrains.kotlin.ir.declarations.nameWithPackage
import org.jetbrains.kotlin.ir.expressions.IrAnnotation
import org.jetbrains.kotlin.ir.types.classFqName
import org.jetbrains.kotlin.ir.util.kotlinFqName
import java.io.File

class TGFileDispatcher(
    val templates: MutableList<CodeData> = mutableListOf(),
    val eventFunctions: MutableMap<String, MutableList<String>> = mutableMapOf(),
    val file: IrFile
) {
    public fun processDeclaration(declaration: IrDeclaration) {
        when(declaration) {
            is IrClass -> processClass(declaration)
            is IrSimpleFunction -> processFunction(declaration)
            is IrConstructor -> processConstructor(declaration)
            is IrProperty -> {
                declaration.getter?.let { processDeclaration(it) }
                declaration.setter?.let { processDeclaration(it) }
            }
            is IrTypeAlias -> { /* do nothing */ }
            is IrField -> {}
            else -> TODO("Unknown declaration $declaration")
        }
    }

    private fun processClass(declaration: IrClass) {
        val noExport = declaration.annotations.findByClass("diamondfire.intrinsics.annotations.NoExport")
        if(noExport != null) {
            return
        }

        for(declaration in declaration.declarations) {
            processDeclaration(declaration)
        }
    }

    private fun processConstructor(constructor: IrConstructor) {
        val noExport = constructor.annotations.findByClass("diamondfire.intrinsics.annotations.NoExport")
        if(noExport != null) {
            return
        }

        val ctx = CodegenCtx()
        val body = constructor.body!!

        val args = mutableListOf<ParameterItem>()
        args.add(ParameterItem("return", DfType.VARIABLE))
        args.add(ParameterItem(ctx.localVar("<this>").data, DfType.VARIABLE))

        for(parameter in constructor.parameters) {
            args.add(ParameterItem(
                ctx.localVar(parameter.name.asString()).data,
                DfType.ANY
            ))
        }

        val name = TGExprCodegen.callSig(constructor)
        ctx.emit(dev.akarah.kt2df.compiler.codetemplate.block.Function(name, args))

        try {
            body.accept(TGExprCodegen(this.file), ctx)
        } catch (e: Exception) {
            PluginRegistrar.configuration.reportException(e)
        }

        templates.add(CodeData(ctx.blocks))
    }

    fun processFunction(function: IrSimpleFunction, overrideClass: String? = null, overrideName: String? = null): CodeData? {
        if(function.isFakeOverride) {
            return null
        }

        val ctx = CodegenCtx()
        val body = function.body ?: return null

        val args = mutableListOf<ParameterItem>()
        args.add(ParameterItem("return", DfType.VARIABLE))



        for(parameter in function.parameters) {
            val type = if(
                parameter.name.asString() == "<this>"
                || parameter.annotations.findByClass("diamondfire.intrinsics.annotations.PassThisByRef") != null
            ) {
                DfType.VARIABLE
            } else {
                DfType.ANY
            }


            args.add(ParameterItem(
                ctx.localVar(parameter.name.asString()).data,
                type
            ))
        }

        val noExport = function.annotations.findByClass("diamondfire.intrinsics.annotations.NoExport")
        if(noExport != null) {
            return null
        }

        val name = TGExprCodegen.callSig(function, overrideClass, overrideName)

        val exportAsProcess = function.annotations.findByClass("diamondfire.intrinsics.annotations.Process")
        if(exportAsProcess == null) {
            ctx.emit(Function(name, args))
        } else {
            ctx.emit(Process(name, args))
        }

        val eventHandler = function.annotations.findByClass("diamondfire.events.EventHandler")
        if(eventHandler != null) {
            if(function.parameters.size != 1) {
                PluginRegistrar.configuration.reportException(
                    "Event handlers must have 1 parameter",
                    function.getCompilerMessageLocation(this.file)
                )
                return null
            }
            val firstParamClass = function.parameters[0].type.classFqName!!.asString()
            if(eventFunctions[firstParamClass] == null) {
                eventFunctions[firstParamClass] = mutableListOf()
            }
            eventFunctions[firstParamClass]!!.add(name)
        }

        val codegen = TGExprCodegen(this.file)
        try {
            body.accept(codegen, ctx)
        } catch (e: Exception) {
            PluginRegistrar.configuration.reportException(e)
        }

        templates.add(CodeData(ctx.blocks))
        templates.addAll(codegen.extraTemplates)

        return CodeData(ctx.blocks)
    }

    public fun makeStorage(): FileStorage {
        return FileStorage(
            file.nameWithPackage,
            templates,
            eventFunctions,
            File(file.fileEntry.name)
        )
    }
}

internal fun List<IrAnnotation>.findByClass(clazz: String): IrAnnotation? {
    return this.find {
        it.annotationClass.kotlinFqName.asString() == clazz
    }
}