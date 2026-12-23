package dev.akarah.kt2df.compiler

import dev.akarah.kt2df.compiler.codetemplate.CodeTemplate
import dev.akarah.kt2df.compiler.compiler.optimizations.TemplateOptimization
import dev.akarah.kt2df.compiler.compiler.sending.TCServer
import dev.akarah.kt2df.compiler.extension.FileStorage
import java.io.File

fun main(args: Array<String>) {
    val storageFiles = args.map { File(it) }
        .flatMap { it.listFiles().orEmpty().toList() }
        .filter { it.extension == "json" }
        .sortedBy { it.path }
        .map { FileStorage.load(it) }

    println("[kt2df] Found ${storageFiles.size} storage files")


    var datas = storageFiles.flatMap { it.templates }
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
    val entrypoints1 = entrypointMap.values.flatten().toSet()
    for (opt in TemplateOptimization.pipeline(entrypoints1)) {
        datas = opt.optimizeAll(datas)
    }
    val coreTemplates: List<CodeTemplate> = datas.map { CodeTemplate("kt2df", "1", 1, it) }

    TCServer.place(coreTemplates)

}
