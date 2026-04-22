package com.tictactoe.app.ui.lobby

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tictactoe.app.data.model.Room
import com.tictactoe.app.data.remote.ApiService
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class LobbyUiState(
    val rooms: List<Room> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val joinedRoomId: Int? = null
)

@HiltViewModel
class LobbyViewModel @Inject constructor(private val api: ApiService) : ViewModel() {

    private val _uiState = MutableStateFlow(LobbyUiState())
    val uiState: StateFlow<LobbyUiState> = _uiState

    init { loadRooms() }

    fun loadRooms() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            try {
                val response = api.getRooms()
                if (response.isSuccessful) {
                    _uiState.value = _uiState.value.copy(rooms = response.body() ?: emptyList(), isLoading = false)
                } else {
                    _uiState.value = _uiState.value.copy(error = "Failed to load rooms", isLoading = false)
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(error = e.message, isLoading = false)
            }
        }
    }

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
