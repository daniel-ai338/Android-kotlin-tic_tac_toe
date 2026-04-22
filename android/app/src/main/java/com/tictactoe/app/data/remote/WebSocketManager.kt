package com.tictactoe.app.data.remote

import com.google.gson.Gson
import com.tictactoe.app.data.model.GameState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.launch
import okhttp3.*
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class WebSocketManager @Inject constructor(private val client: OkHttpClient) {

    private val gson = Gson()
    private var webSocket: WebSocket? = null
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    private val _gameStateFlow = MutableSharedFlow<GameState>(replay = 1)
    val gameStateFlow: SharedFlow<GameState> = _gameStateFlow

    private val _errorFlow = MutableSharedFlow<String>(replay = 0)
    val errorFlow: SharedFlow<String> = _errorFlow

    fun connect(roomId: Int, token: String) {
        disconnect()
        // Pass token as query param — Django Channels doesn't read WS headers natively
        val request = Request.Builder()
            .url("${WS_BASE_URL}ws/game/$roomId/?token=$token")
            .build()

        webSocket = client.newWebSocket(request, object : WebSocketListener() {
            override fun onOpen(webSocket: WebSocket, response: Response) {
                // connection established
            }

            override fun onMessage(webSocket: WebSocket, text: String) {
                try {
                    @Suppress("UNCHECKED_CAST")
                    val msg = gson.fromJson(text, Map::class.java) as Map<String, Any>
                    when (msg["type"]) {
                        "game_state", "game_update" -> {
                            val data = gson.toJson(msg["data"])
                            val state = gson.fromJson(data, GameState::class.java)
                            scope.launch { _gameStateFlow.emit(state) }
                        }
                        "error" -> {
                            val errMsg = msg["message"] as? String ?: "Unknown error"
                            scope.launch { _errorFlow.emit(errMsg) }
                        }
                    }
                } catch (e: Exception) {
                    scope.launch { _errorFlow.emit("Parse error: ${e.message}") }
                }
            }

            override fun onFailure(webSocket: WebSocket, t: Throwable, response: Response?) {
                scope.launch { _errorFlow.emit("Connection error: ${t.message}") }
            }

            override fun onClosed(webSocket: WebSocket, code: Int, reason: String) {
                // clean close
            }
        })
    }

    fun sendMove(position: Int) {
        val payload = gson.toJson(mapOf("type" to "make_move", "position" to position))
        webSocket?.send(payload)
    }

    fun disconnect() {
        webSocket?.close(1000, "Game ended")
        webSocket = null
    }
}
