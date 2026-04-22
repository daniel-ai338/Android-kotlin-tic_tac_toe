package com.tictactoe.app.ui.lobby;

import androidx.compose.animation.*;
import androidx.compose.animation.core.*;
import androidx.compose.foundation.layout.*;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.*;
import androidx.compose.material3.*;
import androidx.compose.runtime.*;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextOverflow;
import com.tictactoe.app.data.model.GameHistory;
import com.tictactoe.app.data.model.Room;
import com.tictactoe.app.ui.theme.*;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000^\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005\u00a2\u0006\u0002\b\u0006H\u0007\u001a \u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H\u0007\u001a*\u0010\u000b\u001a\u00020\u00012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u000eH\u0007\u001a \u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0007\u001a\u0018\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000fH\u0007\u001a\u001e\u0010\u0019\u001a\u00020\u00012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00170\u001a2\u0006\u0010\u0018\u001a\u00020\u000fH\u0007\u001a\b\u0010\u001b\u001a\u00020\u0001H\u0007\u001a.\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u000f2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u000e2\b\b\u0002\u0010\u001e\u001a\u00020\u001fH\u0007\u001a\u0010\u0010 \u001a\u00020\u00012\u0006\u0010!\u001a\u00020\"H\u0007\u001a\u0016\u0010#\u001a\u00020\u00012\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\"0\u001aH\u0007\u001a2\u0010%\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\u000f2\u0006\u0010\'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020)H\u0007\u00f8\u0001\u0000\u00a2\u0006\u0004\b*\u0010+\u001a,\u0010,\u001a\u00020\u00012\u0006\u0010&\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020)2\b\b\u0002\u0010-\u001a\u00020.H\u0007\u00f8\u0001\u0000\u00a2\u0006\u0004\b/\u00100\u001a&\u00101\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\"2\u0006\u00102\u001a\u00020.2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007\u001a2\u00104\u001a\u00020\u00012\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\"0\u001a2\u0006\u0010\u0018\u001a\u00020\u000f2\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u000eH\u0007\u0082\u0002\u0007\n\u0005\b\u00a1\u001e0\u0001\u00a8\u00065"}, d2 = {"AnimatedRoomCard", "", "index", "", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "AnimatedStatsBar", "waiting", "playing", "history", "CreateRoomDialog", "onDismiss", "onCreate", "Lkotlin/Function1;", "", "EmptyState", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "title", "subtitle", "HistoryCard", "game", "Lcom/tictactoe/app/data/model/GameHistory;", "username", "HistoryTab", "", "LoadingView", "LobbyScreen", "onNavigateToGame", "viewModel", "Lcom/tictactoe/app/ui/lobby/LobbyViewModel;", "PlayingRoomCard", "room", "Lcom/tictactoe/app/data/model/Room;", "PlayingRoomsTab", "rooms", "StatChip", "label", "value", "color", "Landroidx/compose/ui/graphics/Color;", "StatChip-g2O1Hgs", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;IJ)V", "SurfaceChip", "pulsing", "", "SurfaceChip-bw27NRU", "(Ljava/lang/String;JZ)V", "WaitingRoomCard", "isOwnRoom", "onJoin", "WaitingRoomsTab", "app_debug"})
public final class LobbyScreenKt {
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void LobbyScreen(@org.jetbrains.annotations.NotNull()
    java.lang.String username, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> onNavigateToGame, @org.jetbrains.annotations.NotNull()
    com.tictactoe.app.ui.lobby.LobbyViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void AnimatedStatsBar(int waiting, int playing, int history) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void WaitingRoomsTab(@org.jetbrains.annotations.NotNull()
    java.util.List<com.tictactoe.app.data.model.Room> rooms, @org.jetbrains.annotations.NotNull()
    java.lang.String username, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> onJoin) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void WaitingRoomCard(@org.jetbrains.annotations.NotNull()
    com.tictactoe.app.data.model.Room room, boolean isOwnRoom, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onJoin) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void PlayingRoomsTab(@org.jetbrains.annotations.NotNull()
    java.util.List<com.tictactoe.app.data.model.Room> rooms) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void PlayingRoomCard(@org.jetbrains.annotations.NotNull()
    com.tictactoe.app.data.model.Room room) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void HistoryTab(@org.jetbrains.annotations.NotNull()
    java.util.List<com.tictactoe.app.data.model.GameHistory> history, @org.jetbrains.annotations.NotNull()
    java.lang.String username) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void HistoryCard(@org.jetbrains.annotations.NotNull()
    com.tictactoe.app.data.model.GameHistory game, @org.jetbrains.annotations.NotNull()
    java.lang.String username) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void AnimatedRoomCard(int index, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> content) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void EmptyState(@org.jetbrains.annotations.NotNull()
    androidx.compose.ui.graphics.vector.ImageVector icon, @org.jetbrains.annotations.NotNull()
    java.lang.String title, @org.jetbrains.annotations.NotNull()
    java.lang.String subtitle) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void LoadingView() {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void CreateRoomDialog(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onDismiss, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onCreate) {
    }
}