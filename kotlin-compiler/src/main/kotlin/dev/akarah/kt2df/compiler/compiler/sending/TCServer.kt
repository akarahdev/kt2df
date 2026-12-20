package dev.akarah.kt2df.compiler.compiler.sending

import dev.akarah.kt2df.compiler.codetemplate.CodeTemplate
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.boolean
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.int
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import kotlinx.serialization.json.put
import kotlinx.serialization.json.putJsonArray
import java.io.ByteArrayOutputStream
import java.net.URI
import java.net.http.HttpClient
import java.net.http.WebSocket
import java.nio.file.Files
import java.nio.file.Path
import java.time.Duration
import java.util.Base64
import java.util.concurrent.CompletableFuture
import java.util.concurrent.CompletionStage
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.TimeUnit
import java.util.concurrent.TimeoutException
import java.util.concurrent.atomic.AtomicInteger
import java.util.concurrent.locks.ReentrantLock
import kotlin.concurrent.withLock
import java.util.zip.GZIPOutputStream

/**
 * Places code templates in-game through the Terracotta client mod's websocket API
 * (https://github.com/Owlfroggy/terracotta-client-mod).
 *
 * Flow: connect -> authenticate (saved token, or request a new one that the player
 * approves in chat) -> make sure the player is in dev mode and the plot is scanned ->
 * INITIATE_CODE_EDIT with every template -> wait for the mod to finish placing.
 *
 * TODO: rewrite this as a human and try to improve the stuff here
 */
object TCServer {
    private val ADDRESS: URI = URI.create("ws://localhost:39893")
    private const val APP_NAME = "kt2df"
    private val PERMISSIONS = listOf("EDIT_CODE", "GET_MODE_INFO", "CHANGE_MODE")
    private val TOKEN_FILE: Path = Path.of(System.getProperty("user.home"), ".kt2df", "terracotta-token")

    private val SHORT_TIMEOUT: Duration = Duration.ofSeconds(15)
    private val AUTH_TIMEOUT: Duration = Duration.ofMinutes(5)
    private val SCAN_TIMEOUT: Duration = Duration.ofMinutes(5)
    private val EDIT_TIMEOUT: Duration = Duration.ofMinutes(30)

    /**
     * Places every template on the current plot. A template whose header (function, process
     * or event) already exists on the plot is replaced in place. Blocks until Terracotta is done.
     */
    fun place(templates: List<CodeTemplate>) {
        if (templates.isEmpty()) return
        val encoded = templates.map { encodeTemplate(it) }

        Connection.open().use { conn ->
            conn.authenticate()
            conn.ensureDevMode()
            conn.ensureScanned()
            conn.request(
                "INITIATE_CODE_EDIT",
                buildJsonObject {
                    putJsonArray("place_templates") { encoded.forEach { add(JsonPrimitive(it)) } }
                    putJsonArray("break_templates") {}
                },
                EDIT_TIMEOUT,
            )
        }
    }

    /** Terracotta expects the same gzip+base64 data as a DF template item: `{"blocks": [...]}`. */
    private fun encodeTemplate(template: CodeTemplate): String {
        val json = buildJsonObject { put("blocks", template.codeJson()) }.toString()
        val bytes = ByteArrayOutputStream()
        GZIPOutputStream(bytes).use { it.write(json.toByteArray(Charsets.UTF_8)) }
        return Base64.getEncoder().encodeToString(bytes.toByteArray()).trim()
    }

    class TerracottaException(val code: String?, message: String) : RuntimeException(message)

    private class Connection private constructor() : WebSocket.Listener, AutoCloseable {
        private lateinit var socket: WebSocket
        private val nextId = AtomicInteger(1)
        private val pending = ConcurrentHashMap<Int, CompletableFuture<JsonObject>>()
        private val closed = CompletableFuture<Unit>()
        private val buffer = StringBuilder()
        private val sendLock = Any()
        private val stateLock = ReentrantLock()
        private val stateChanged = stateLock.newCondition()

        @Volatile private var mode: String? = null
        @Volatile private var scanState: String? = null

        companion object {
            fun open(): Connection {
                val conn = Connection()
                conn.socket = try {
                    HttpClient.newHttpClient()
                        .newWebSocketBuilder()
                        .connectTimeout(SHORT_TIMEOUT)
                        .buildAsync(ADDRESS, conn)
                        .get(SHORT_TIMEOUT.toMillis(), TimeUnit.MILLISECONDS)
                } catch (e: Exception) {
                    throw IllegalStateException(
                        "Could not connect to Terracotta at $ADDRESS. Is Minecraft running with the Terracotta client mod?",
                        e,
                    )
                }
                return conn
            }
        }

        // ---- high level steps ----

        fun authenticate() {
            val saved = runCatching { Files.readString(TOKEN_FILE).trim() }.getOrNull()?.takeIf { it.isNotEmpty() }
            if (saved != null) {
                try {
                    request("PROVIDE_TOKEN", buildJsonObject { put("token", saved) }, SHORT_TIMEOUT)
                    awaitInitialState()
                    return
                } catch (e: TerracottaException) {
                    if (e.code != "INVALID_TOKEN") throw e
                }
            }

            System.err.println("[kt2df] Requesting Terracotta access: approve \"$APP_NAME\" in Minecraft chat.")
            val response = request(
                "REQUEST_TOKEN",
                buildJsonObject {
                    put("app_name", APP_NAME)
                    putJsonArray("permissions") { PERMISSIONS.forEach { add(JsonPrimitive(it)) } }
                    put("lifetime", "MONTH")
                },
                AUTH_TIMEOUT,
            )
            val token = response["data"]!!.jsonObject["token"]!!.jsonPrimitive.content
            Files.createDirectories(TOKEN_FILE.parent)
            Files.writeString(TOKEN_FILE, token)
            awaitInitialState()
        }

        fun ensureDevMode() {
            if (mode == "DEV") return
            if (mode == "SPAWN") throw IllegalStateException("Player is at spawn; join a plot you can code on first.")
            request("CHANGE_MODE", buildJsonObject { put("new_mode", "DEV") }, SHORT_TIMEOUT)
            awaitState(SHORT_TIMEOUT, "dev mode") { mode == "DEV" }
        }

        fun ensureScanned() {
            if (scanState == "SCANNED") return
            if (scanState == "NOT_SCANNED") {
                try {
                    request("RESCAN_PLOT", JsonObject(emptyMap()), SCAN_TIMEOUT)
                } catch (e: TerracottaException) {
                    if (e.code != "SCAN_IN_PROGRESS") throw e
                }
            }
            // A scan that was already running (or one we just finished) reports via SCAN_STATE_CHANGED.
            awaitState(SCAN_TIMEOUT, "plot scan") { scanState == "SCANNED" }
        }

        private fun awaitInitialState() {
            // Terracotta sends MODE_CHANGED / SCAN_STATE_CHANGED right after authenticating.
            awaitState(SHORT_TIMEOUT, "initial state") { mode != null && scanState != null }
        }

        private fun awaitState(timeout: Duration, what: String, condition: () -> Boolean) {
            var remaining = timeout.toNanos()
            stateLock.withLock {
                while (!condition()) {
                    if (closed.isDone) throw IllegalStateException("Terracotta connection closed while waiting for $what")
                    if (remaining <= 0) throw IllegalStateException("Timed out waiting for $what")
                    remaining = stateChanged.awaitNanos(remaining)
                }
            }
        }

        // ---- request/response plumbing ----

        fun request(method: String, data: JsonObject, timeout: Duration): JsonObject {
            val id = nextId.getAndIncrement()
            val future = CompletableFuture<JsonObject>()
            pending[id] = future
            val message = buildJsonObject {
                put("type", "REQUEST")
                put("id", id)
                put("method", method)
                put("data", data)
            }

            val response = try {
                // java.net.http.WebSocket forbids overlapping sendText calls.
                synchronized(sendLock) {
                    socket.sendText(message.toString(), true).get(SHORT_TIMEOUT.toMillis(), TimeUnit.MILLISECONDS)
                }
                CompletableFuture.anyOf(future, closed).get(timeout.toMillis(), TimeUnit.MILLISECONDS)
                future.getNow(null) ?: throw IllegalStateException("Terracotta connection closed during $method")
            } catch (e: TimeoutException) {
                throw IllegalStateException("Timed out waiting for Terracotta to answer $method", e)
            } finally {
                pending.remove(id)
            }

            if (response["success"]?.jsonPrimitive?.boolean != true) {
                val err = response["data"]?.jsonObject
                val code = err?.get("error_code")?.jsonPrimitive?.contentOrNull
                val msg = err?.get("error_message")?.jsonPrimitive?.contentOrNull ?: "unknown error"
                throw TerracottaException(code, "Terracotta $method failed ($code): $msg")
            }
            return response
        }

        private fun handleMessage(text: String) {
            val json = Json.parseToJsonElement(text).jsonObject
            when (json["type"]?.jsonPrimitive?.content) {
                "RESPONSE" -> pending[json["id"]!!.jsonPrimitive.int]?.complete(json)
                "NOTIFICATION" -> {
                    val data = json["data"]?.jsonObject ?: return
                    stateLock.withLock {
                        when (json["method"]?.jsonPrimitive?.content) {
                            "MODE_CHANGED" -> mode = data["new_mode"]?.jsonPrimitive?.content
                            "SCAN_STATE_CHANGED" -> scanState = data["scan_state"]?.jsonPrimitive?.content
                        }
                        stateChanged.signalAll()
                    }
                }
            }
        }

        // ---- WebSocket.Listener ----

        override fun onText(webSocket: WebSocket, data: CharSequence, last: Boolean): CompletionStage<*>? {
            buffer.append(data)
            if (last) {
                val text = buffer.toString()
                buffer.setLength(0)
                runCatching { handleMessage(text) }
                    .onFailure { System.err.println("[kt2df] Bad message from Terracotta: $text ($it)") }
            }
            webSocket.request(1)
            return null
        }

        override fun onClose(webSocket: WebSocket, statusCode: Int, reason: String): CompletionStage<*>? {
            markClosed()
            return null
        }

        override fun onError(webSocket: WebSocket, error: Throwable) {
            markClosed()
        }

        private fun markClosed() {
            closed.complete(Unit)
            stateLock.withLock { stateChanged.signalAll() }
        }

        override fun close() {
            if (!closed.isDone) {
                val _ = runCatching {
                    socket.sendClose(WebSocket.NORMAL_CLOSURE, "done")
                        .get(SHORT_TIMEOUT.toMillis(), TimeUnit.MILLISECONDS)
                }
            }
            socket.abort()
        }
    }
}
