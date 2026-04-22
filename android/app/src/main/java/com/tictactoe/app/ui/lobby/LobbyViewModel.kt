package com.tictactoe.app.ui.lobby

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tictactoe.app.data.model.GameHistory
import com.tictactoe.app.data.model.Room
import com.tictactoe.app.data.remote.ApiService
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class LobbyUiState(
    val waitingRooms: List<Room> = emptyList(),
    val playingRooms: List<Room> = emptyList(),
    val gameHistory: List<GameHistory> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val joinedRoomId: Int? = null
)

@HiltViewModel
class LobbyViewModel @Inject constructor(private val api: ApiService) : ViewModel() {

    private val _uiState = MutableStateFlow(LobbyUiState())
    val uiState: StateFlow<LobbyUiState> = _uiState

    init { loadAll() }

    fun loadAll() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            try {
                val waitingDeferred = async { api.getRooms() }
                val playingDeferred = async { api.getPlayingRooms() }
                val historyDeferred = async { api.getGameHistory() }

                val waiting = waitingDeferred.await()
                val playing = playingDeferred.await()
                val history = historyDeferred.await()

                _uiState.value = _uiState.value.copy(
                    waitingRooms = if (waiting.isSuccessful) waiting.body() ?: emptyList() else emptyList(),
                    playingRooms = if (playing.isSuccessful) playing.body() ?: emptyList() else emptyList(),
                    gameHistory = if (history.isSuccessful) history.body() ?: emptyList() else emptyList(),
                    isLoading = false
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(error = e.message, isLoading = false)
            }
        }
    }

    fun loadRooms() = loadAll()

    fun createRoom(name: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            try {
                val response = api.createRoom(mapOf("name" to name))
                if (response.isSuccessful) {
                    _uiState.value = _uiState.value.copy(joinedRoomId = response.body()!!.id, isLoading = false)
                } else {
                    _uiState.value = _uiState.value.copy(error = "Failed to create room", isLoading = false)
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(error = e.message, isLoading = false)
            }
        }
    }

    fun joinRoom(roomId: Int) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            try {
                val response = api.joinRoom(roomId)
                if (response.isSuccessful) {
                    _uiState.value = _uiState.value.copy(joinedRoomId = roomId, isLoading = false)
                } else {
                    _uiState.value = _uiState.value.copy(error = "Failed to join room", isLoading = false)
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(error = e.message, isLoading = false)
            }
        }
    }

    fun clearJoinedRoom() { _uiState.value = _uiState.value.copy(joinedRoomId = null) }
}
