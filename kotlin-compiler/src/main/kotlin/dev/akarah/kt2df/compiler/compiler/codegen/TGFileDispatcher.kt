package dev.akarah.kt2df.compiler.compiler.codegen

import dev.akarah.kt2df.compiler.PluginRegistrar
import dev.akarah.kt2df.compiler.codetemplate.CodeData
import dev.akarah.kt2df.compiler.codetemplate.block.Function
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.DfType
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.ParameterItem
import dev.akarah.kt2df.compiler.extension.FileStorage
import org.jetbrains.kotlin.backend.common.getCompilerMessageLocation
import org.jetbrains.kotlin.backend.jvm.codegen.AnnotationCodegen.Companion.annotationClass
import org.jetbrains.kotlin.cli.reportException
import org.jetbrains.kotlin.ir.declarations.IrClass
import org.jetbrains.kotlin.ir.declarations.IrConstructor
import org.jetbrains.kotlin.ir.declarations.IrDeclaration
import org.jetbrains.kotlin.ir.declarations.IrFile
import org.jetbrains.kotlin.ir.declarations.IrProperty
import org.jetbrains.kotlin.ir.declarations.IrSimpleFunction
import org.jetbrains.kotlin.ir.declarations.IrTypeAlias
import org.jetbrains.kotlin.ir.declarations.name
import org.jetbrains.kotlin.ir.declarations.nameWithPackage
import org.jetbrains.kotlin.ir.expressions.IrAnnotation
import org.jetbrains.kotlin.ir.expressions.IrConst
import org.jetbrains.kotlin.ir.types.classFqName
import org.jetbrains.kotlin.ir.util.kotlinFqName
import org.jetbrains.kotlin.name.Name
import java.io.File
import kotlin.text.get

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
        args.add(ParameterItem(ctx.localVar("this").data, DfType.VARIABLE))

        for(parameter in constructor.parameters) {
            args.add(ParameterItem(
                ctx.localVar(parameter.name.asString()).data,
                DfType.ANY
            ))
        }

        ctx.emit(dev.akarah.kt2df.compiler.codetemplate.block.Function(constructor.kotlinFqName.asString(), args))

        try {
            body.accept(TGExprCodegen(), ctx)
        } catch (e: Exception) {
            PluginRegistrar.configuration.reportException(e)
        }

        templates.add(CodeData(ctx.blocks))
    }

    private fun processFunction(function: IrSimpleFunction) {
        if(function.isFakeOverride) {
            return
        }

        val ctx = CodegenCtx()
        val body = function.body ?: return

        val args = mutableListOf<ParameterItem>()
        args.add(ParameterItem("return", DfType.VARIABLE))

        var type = DfType.ANY
        val passParamsByRef = function.annotations.findByClass("diamondfire.intrinsics.annotations.PassParamsByRef")
        if(passParamsByRef != null) {
            type = DfType.VARIABLE
        }

        for(parameter in function.parameters) {
            args.add(ParameterItem(
                ctx.localVar(parameter.name.asString()).data,
                type
            ))
        }

        val noExport = function.annotations.findByClass("diamondfire.intrinsics.annotations.NoExport")
        if(noExport != null) {
            return
        }

        val exportAs = function.annotations.findByClass("diamondfire.intrinsics.annotations.ExportAs")
        if(exportAs != null) {
            ctx.emit(
                dev.akarah.kt2df.compiler.codetemplate.block.Function(
                    (exportAs.argumentMapping[Name.identifier("name")] as IrConst).value.toString(),
                    args
                )
            )
        } else {
            ctx.emit(Function(function.kotlinFqName.asString(), args))
        }

        val eventHandler = function.annotations.findByClass("diamondfire.events.EventHandler")
        if(eventHandler != null) {
            if(function.parameters.size != 1) {
                PluginRegistrar.configuration.reportException(
                    "Event handlers must have 1 parameter",
                    function.getCompilerMessageLocation(this.file)
                )
                return
            }
            val firstParamClass = function.parameters[0].type.classFqName!!.asString()
            if(eventFunctions[firstParamClass] == null) {
                eventFunctions[firstParamClass] = mutableListOf()
            }
            eventFunctions[firstParamClass]!!.add(function.kotlinFqName.asString())
        }

        try {
            body.accept(TGExprCodegen(), ctx)
        } catch (e: Exception) {
            PluginRegistrar.configuration.reportException(e)
        }

        templates.add(CodeData(ctx.blocks))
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

private fun List<IrAnnotation>.findByClass(clazz: String): IrAnnotation? {
    return this.find {
        it.annotationClass.kotlinFqName.asString() == clazz
    }
}