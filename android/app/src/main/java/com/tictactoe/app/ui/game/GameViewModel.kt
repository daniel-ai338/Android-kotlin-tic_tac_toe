package com.tictactoe.app.ui.game

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tictactoe.app.data.local.TokenDataStore
import com.tictactoe.app.data.model.GameState
import com.tictactoe.app.data.remote.WebSocketManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class GameUiState(
    val gameState: GameState? = null,
    val error: String? = null,
    val myUsername: String? = null,
    val isConnected: Boolean = false
)

@HiltViewModel
class GameViewModel @Inject constructor(
    private val wsManager: WebSocketManager,
    private val tokenDataStore: TokenDataStore
) : ViewModel() {

    private val _uiState = MutableStateFlow(GameUiState())
    val uiState: StateFlow<GameUiState> = _uiState

    private var currentRoomId: Int = -1

    fun connect(roomId: Int, username: String) {
        if (currentRoomId == roomId && _uiState.value.isConnected) return
        currentRoomId = roomId
        _uiState.value = _uiState.value.copy(myUsername = username, isConnected = false)

        viewModelScope.launch {
            val token = tokenDataStore.accessToken.first() ?: run {
                _uiState.value = _uiState.value.copy(error = "Not authenticated")
                return@launch
            }
            wsManager.connect(roomId, token)
            _uiState.value = _uiState.value.copy(isConnected = true)

            launch {
                wsManager.gameStateFlow.collect { state ->
                    _uiState.value = _uiState.value.copy(gameState = state)
                }
            }
            launch {
                wsManager.errorFlow.collect { error ->
                    _uiState.value = _uiState.value.copy(error = error, isConnected = false)
                }
            }
        }
    }

    fun makeMove(position: Int) {
        wsManager.sendMove(position)
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }

    override fun onCleared() {
        super.onCleared()
        wsManager.disconnect()
    }
}
