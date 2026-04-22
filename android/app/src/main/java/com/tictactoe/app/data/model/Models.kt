package com.tictactoe.app.data.model

data class User(
    val id: Int = 0,
    val username: String = "",
    val nickname: String = "",
    val email: String = "",
    val wins: Int = 0,
    val losses: Int = 0,
    val draws: Int = 0,
    val total_games: Int = 0,
    val win_rate: Double = 0.0
)

data class AuthTokens(
    val access: String = "",
    val refresh: String = ""
)

data class Room(
    val id: Int = 0,
    val name: String = "",
    val host: User = User(),
    val guest: User? = null,
    val status: String = "",
    val is_full: Boolean = false,
    val created_at: String = ""
)

data class GameState(
    val id: Int = 0,
    val room_id: Int = 0,
    val board: List<String> = List(9) { "-" },
    val current_turn: String = "X",
    val status: String = "ongoing",
    val winner: String? = null,
    val host: String = "",
    val guest: String? = null
)

data class GameHistory(
    val id: Int = 0,
    val room: Int = 0,
    val room_name: String = "",
    val status: String = "",
    val winner: User? = null,
    val host_username: String = "",
    val guest_username: String? = null,
    val updated_at: String = ""
)

data class Move(
    val position: Int
)
