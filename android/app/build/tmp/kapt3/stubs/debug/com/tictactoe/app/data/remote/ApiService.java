package com.tictactoe.app.data.remote;

import com.tictactoe.app.data.model.*;
import retrofit2.Response;
import retrofit2.http.*;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u00a7@\u00a2\u0006\u0002\u0010\bJ\u001a\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u0003H\u00a7@\u00a2\u0006\u0002\u0010\fJ\u001a\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\n0\u0003H\u00a7@\u00a2\u0006\u0002\u0010\fJ\u001a\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\n0\u0003H\u00a7@\u00a2\u0006\u0002\u0010\fJ\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003H\u00a7@\u00a2\u0006\u0002\u0010\fJ\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0012\u001a\u00020\u0013H\u00a7@\u00a2\u0006\u0002\u0010\u0014J\u001a\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\n0\u0003H\u00a7@\u00a2\u0006\u0002\u0010\fJ\u001e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0012\u001a\u00020\u0013H\u00a7@\u00a2\u0006\u0002\u0010\u0014J*\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00032\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u00a7@\u00a2\u0006\u0002\u0010\bJ*\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00032\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u00a7@\u00a2\u0006\u0002\u0010\bJ*\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00032\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u00a7@\u00a2\u0006\u0002\u0010\b\u00a8\u0006\u001b"}, d2 = {"Lcom/tictactoe/app/data/remote/ApiService;", "", "createRoom", "Lretrofit2/Response;", "Lcom/tictactoe/app/data/model/Room;", "body", "", "", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGameHistory", "", "Lcom/tictactoe/app/data/model/GameHistory;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLeaderboard", "Lcom/tictactoe/app/data/model/User;", "getPlayingRooms", "getProfile", "getRoom", "roomId", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRooms", "joinRoom", "login", "Lcom/tictactoe/app/data/model/AuthTokens;", "refreshToken", "register", "app_debug"})
public abstract interface ApiService {
    
    @retrofit2.http.POST(value = "api/accounts/register/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object register(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, java.lang.String> body, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.tictactoe.app.data.model.User>> $completion);
    
    @retrofit2.http.POST(value = "api/accounts/login/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object login(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, java.lang.String> body, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.tictactoe.app.data.model.AuthTokens>> $completion);
    
    @retrofit2.http.POST(value = "api/accounts/token/refresh/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object refreshToken(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, java.lang.String> body, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.tictactoe.app.data.model.AuthTokens>> $completion);
    
    @retrofit2.http.GET(value = "api/accounts/profile/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getProfile(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.tictactoe.app.data.model.User>> $completion);
    
    @retrofit2.http.GET(value = "api/accounts/leaderboard/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getLeaderboard(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<java.util.List<com.tictactoe.app.data.model.User>>> $completion);
    
    @retrofit2.http.GET(value = "api/rooms/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getRooms(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<java.util.List<com.tictactoe.app.data.model.Room>>> $completion);
    
    @retrofit2.http.GET(value = "api/rooms/playing/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getPlayingRooms(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<java.util.List<com.tictactoe.app.data.model.Room>>> $completion);
    
    @retrofit2.http.POST(value = "api/rooms/create/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object createRoom(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, java.lang.String> body, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.tictactoe.app.data.model.Room>> $completion);
    
    @retrofit2.http.POST(value = "api/rooms/{id}/join/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object joinRoom(@retrofit2.http.Path(value = "id")
    int roomId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.tictactoe.app.data.model.Room>> $completion);
    
    @retrofit2.http.GET(value = "api/rooms/{id}/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getRoom(@retrofit2.http.Path(value = "id")
    int roomId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.tictactoe.app.data.model.Room>> $completion);
    
    @retrofit2.http.GET(value = "api/games/history/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getGameHistory(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<java.util.List<com.tictactoe.app.data.model.GameHistory>>> $completion);
}