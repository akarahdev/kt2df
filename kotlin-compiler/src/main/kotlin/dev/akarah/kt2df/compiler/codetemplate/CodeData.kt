package dev.akarah.kt2df.compiler.codetemplate

import dev.akarah.kt2df.compiler.codetemplate.block.TemplateElement
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.buildJsonArray
import java.io.ByteArrayOutputStream
import java.util.zip.GZIPOutputStream
import kotlin.io.encoding.Base64

@Serializable
class CodeData(val blocks: List<TemplateElement>) {
    fun encode(): String {
        val byteStream = ByteArrayOutputStream()
        val outputStream = GZIPOutputStream(byteStream)
        val writer = outputStream.writer()
        writer.write(this.json().toString())
        writer.close()
        outputStream.close()
        byteStream.close()
        return Base64.encode(byteStream.toByteArray())
    }

    fun json(): JsonElement {
        return buildJsonArray {
            for(block in blocks) {
                add(block.json())
            }
        }
    }
}