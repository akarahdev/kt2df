package dev.akarah.kt2df.compiler

import dev.akarah.kt2df.compiler.codetemplate.CodeData
import dev.akarah.kt2df.compiler.codetemplate.CodeTemplate
import dev.akarah.kt2df.compiler.codetemplate.block.CallFunction
import dev.akarah.kt2df.compiler.codetemplate.block.TemplateElement
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.Args
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.NumberItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VariableItem
import dev.akarah.kt2df.compiler.compiler.codegen.EventData
import dev.akarah.kt2df.compiler.compiler.optimizations.TemplateOptimization
import dev.akarah.kt2df.compiler.compiler.sending.TCServer
import dev.akarah.kt2df.compiler.extension.FileStorage
import java.io.File

fun main(args: Array<String>) {
    val storageFiles = args.map { File(it) }
        .flatMap { it.walkTopDown() }
        .filter { it.extension == "json" }
        .sortedBy { it.path }
        .map { FileStorage.load(it) }

    val entrypointMaps = storageFiles.map { it.eventFunctions }
    val entrypointMap = mutableMapOf<String, MutableList<String>>()
    for (submap in entrypointMaps) {
        for ((key, value) in submap) {
            if (!entrypointMap.containsKey(key)) {
                entrypointMap[key] = value.toMutableList()
            } else {
                entrypointMap[key]?.addAll(value)
            }
        }
    }

    var datas = storageFiles.flatMap { it.templates }.toMutableList()

    val eventFunctions = storageFiles.map { it.eventFunctions }
    for(fileEventFunctions in eventFunctions) {
        for((key, value) in fileEventFunctions) {
            if(!EventData.eventTypeMap.containsKey(key)) {
                continue
            }

            val blocks = mutableListOf<TemplateElement>()
            blocks.add(EventData.eventTypeMap[key]!!)

            blocks.add(
                CallFunction(
                    "$key.Companion.create()",
                    Args.create()
                        .singleton("return", VariableItem("event", VariableItem.Scope.LINE))
                        .singleton("obj", NumberItem("0"))
                )
            )

            for(func in value) {
                blocks.add(
                    CallFunction(
                        func,
                        Args.create()
                            .singleton("return", VariableItem("_", VariableItem.Scope.LINE))
                            .singleton("local-<event>", VariableItem("event", VariableItem.Scope.LINE))
                    )
                )
            }
            datas.add(CodeData(blocks))
        }
    }

    val entrypoints1 = entrypointMap.values.flatten().toSet()

    val enableOpts = true
    if(enableOpts) {
        for (opt in TemplateOptimization.pipeline(entrypoints1)) {
            datas = opt.optimizeAll(datas).toMutableList()
        }
    }



    val coreTemplates: List<CodeTemplate> = datas.map { CodeTemplate("kt2df", "1", 1, it) }

    TCServer.place(coreTemplates)

}
