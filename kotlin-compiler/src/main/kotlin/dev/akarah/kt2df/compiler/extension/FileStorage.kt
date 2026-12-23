package dev.akarah.kt2df.compiler.extension

import dev.akarah.kt2df.compiler.codetemplate.CodeData
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import java.io.File

@Serializable
data class FileStorage(
    val name: String,
    val templates: List<CodeData>,
    val eventFunctions: Map<String, List<String>>
) {
    companion object {
        fun load(file: File): FileStorage {
            val json = Json {
                classDiscriminator = "kclass"
            }

            return json.decodeFromString(file.readText())
        }
    }
    fun save(directory: File) {
        val json = Json {
            classDiscriminator = "kclass"
        }

        val name = this.name
            .replace("<", "")
            .replace(">", "")
            .replace(":", "_")
            .replace("-", "_")

        val file = directory.resolve("${name}.json")
        file.delete()
        file.parentFile.mkdirs()
        file.createNewFile()
        file.writeText(json.encodeToString(this))
    }
}