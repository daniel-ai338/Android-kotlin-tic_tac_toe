package com.tictactoe.app.data.remote

import com.tictactoe.app.data.model.*
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    @POST("api/accounts/register/")
    suspend fun register(@Body body: Map<String, String>): Response<User>

    @POST("api/accounts/login/")
    suspend fun login(@Body body: Map<String, String>): Response<AuthTokens>

    @POST("api/accounts/token/refresh/")
    suspend fun refreshToken(@Body body: Map<String, String>): Response<AuthTokens>

    @GET("api/accounts/profile/")
    suspend fun getProfile(): Response<User>

    @GET("api/accounts/leaderboard/")
    suspend fun getLeaderboard(): Response<List<User>>

    @GET("api/rooms/")
    suspend fun getRooms(): Response<List<Room>>

    @GET("api/rooms/playing/")
    suspend fun getPlayingRooms(): Response<List<Room>>

    @POST("api/rooms/create/")
    suspend fun createRoom(@Body body: Map<String, String>): Response<Room>

    @POST("api/rooms/{id}/join/")
    suspend fun joinRoom(@Path("id") roomId: Int): Response<Room>

    @GET("api/rooms/{id}/")
    suspend fun getRoom(@Path("id") roomId: Int): Response<Room>

    @GET("api/games/history/")
    suspend fun getGameHistory(): Response<List<GameHistory>>
}
