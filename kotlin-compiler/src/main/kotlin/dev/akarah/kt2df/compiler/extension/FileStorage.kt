package dev.akarah.kt2df.compiler.extension

import dev.akarah.kt2df.compiler.codetemplate.CodeData
import kotlinx.serialization.Serializable
import kotlinx.serialization.Transient
import kotlinx.serialization.json.Json
import java.io.File

@Serializable
data class FileStorage(
    val name: String,
    val templates: List<CodeData>,
    val eventFunctions: Map<String, List<String>>,
    @Transient val source: File? = null
) {
    companion object {
        fun load(file: File): FileStorage {
            val json = Json {
                classDiscriminator = "kclass"
            }

            return json.decodeFromString(file.readText())
        }
    }

    /**
     * Saves this to the path of its source file, relative to [projectDir]. The Gradle plugin relies
     * on this to delete the storage of source files that no longer exist, so keep the two in sync.
     */
    fun save(directory: File, projectDir: File) {
        val json = Json {
            classDiscriminator = "kclass"
        }

        val source = checkNotNull(this.source) { "$name was not made by the compiler" }.absoluteFile
        // Sources from outside of the project keep their full path.
        val base = if(source.startsWith(projectDir)) projectDir else source.toPath().root.toFile()

        val file = directory.resolve("${source.relativeTo(base).path}.json")
        file.delete()
        file.parentFile.mkdirs()
        file.createNewFile()
        file.writeText(json.encodeToString(this))
    }
}