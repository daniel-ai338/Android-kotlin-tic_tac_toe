package com.tictactoe.app.ui.game;

import androidx.compose.animation.core.*;
import androidx.compose.foundation.layout.*;
import androidx.compose.material.icons.Icons;
import androidx.compose.material3.*;
import androidx.compose.runtime.*;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import com.tictactoe.app.data.model.GameState;
import com.tictactoe.app.ui.theme.*;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000H\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\u001a&\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007\u001a,\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00032\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\rH\u0007\u001a0\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00032\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u0014H\u0007\u001a2\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001aH\u0007\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u001b\u0010\u001c\u001a2\u0010\u001d\u001a\u00020\u00012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u001f2\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\rH\u0007\u001a\u0012\u0010 \u001a\u00020\u00012\b\b\u0002\u0010!\u001a\u00020\u0005H\u0007\u0082\u0002\u0007\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\""}, d2 = {"BoardCell", "", "value", "", "enabled", "", "onClick", "Lkotlin/Function0;", "GameContent", "gameState", "Lcom/tictactoe/app/data/model/GameState;", "myUsername", "onCellClick", "Lkotlin/Function1;", "", "GameScreen", "roomId", "username", "onNavigateBack", "viewModel", "Lcom/tictactoe/app/ui/game/GameViewModel;", "PlayerChip", "name", "symbol", "isActive", "color", "Landroidx/compose/ui/graphics/Color;", "PlayerChip-g2O1Hgs", "(Ljava/lang/String;Ljava/lang/String;ZJ)V", "TicTacToeBoard", "board", "", "WaitingScreen", "isConnecting", "app_debug"})
public final class GameScreenKt {
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void GameScreen(int roomId, @org.jetbrains.annotations.NotNull()
    java.lang.String username, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onNavigateBack, @org.jetbrains.annotations.NotNull()
    com.tictactoe.app.ui.game.GameViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void WaitingScreen(boolean isConnecting) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void GameContent(@org.jetbrains.annotations.NotNull()
    com.tictactoe.app.data.model.GameState gameState, @org.jetbrains.annotations.NotNull()
    java.lang.String myUsername, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> onCellClick) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void TicTacToeBoard(@org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> board, boolean enabled, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> onCellClick) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void BoardCell(@org.jetbrains.annotations.NotNull()
    java.lang.String value, boolean enabled, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onClick) {
    }
}