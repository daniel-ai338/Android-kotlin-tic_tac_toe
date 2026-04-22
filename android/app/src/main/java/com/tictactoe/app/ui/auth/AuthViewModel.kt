package com.tictactoe.app.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tictactoe.app.data.local.TokenDataStore
import com.tictactoe.app.data.remote.ApiService
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class AuthState {
    object Idle : AuthState()
    object Loading : AuthState()
    data class Success(val username: String) : AuthState()
    data class Error(val message: String) : AuthState()
}

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val api: ApiService,
    private val tokenDataStore: TokenDataStore
) : ViewModel() {

    private val _state = MutableStateFlow<AuthState>(AuthState.Idle)
    val state: StateFlow<AuthState> = _state

    fun login(username: String, password: String) {
        viewModelScope.launch {
            _state.value = AuthState.Loading
            try {
                val response = api.login(mapOf("username" to username, "password" to password))
                if (response.isSuccessful) {
                    val tokens = response.body()!!
                    tokenDataStore.saveTokens(tokens.access, tokens.refresh)
                    tokenDataStore.saveUsername(username)
                    _state.value = AuthState.Success(username)
                } else {
                    _state.value = AuthState.Error("Invalid credentials")
                }
            } catch (e: Exception) {
                _state.value = AuthState.Error(e.message ?: "Network error")
            }
        }
    }

    fun register(
        username: String,
        password: String,
        password2: String,
        email: String,
        nickname: String
    ) {
        viewModelScope.launch {
            _state.value = AuthState.Loading
            try {
                val response = api.register(
                    mapOf(
                        "username" to username,
                        "password" to password,
                        "password2" to password2,
                        "email" to email,
                        "nickname" to nickname
                    )
                )
                if (response.isSuccessful) {
                    login(username, password)
                } else {
                    _state.value = AuthState.Error("Registration failed. Check your inputs.")
                }
            } catch (e: Exception) {
                _state.value = AuthState.Error(e.message ?: "Network error")
            }
        }
    }

    fun resetState() {
        _state.value = AuthState.Idle
    }
}
