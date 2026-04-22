package com.tictactoe.app.ui.game

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.tictactoe.app.data.model.GameState
import com.tictactoe.app.ui.theme.*
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameScreen(
    roomId: Int,
    username: String,
    onNavigateBack: () -> Unit,
    viewModel: GameViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(roomId) {
        viewModel.connect(roomId, username)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBg)
    ) {
        // Ambient glows
        Box(
            modifier = Modifier.size(350.dp).offset(x = (-80).dp, y = (-80).dp).blur(120.dp)
                .background(NeonCyan.copy(alpha = 0.07f), RoundedCornerShape(50))
        )
        Box(
            modifier = Modifier.size(300.dp).offset(x = 120.dp, y = 500.dp).blur(120.dp)
                .background(NeonPurple.copy(alpha = 0.07f), RoundedCornerShape(50))
        )

        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            "ROOM #$roomId",
                            style = TextStyle(
                                brush = Brush.horizontalGradient(listOf(NeonCyan, NeonPurple)),
                                fontWeight = FontWeight.Black,
                                letterSpacing = 3.sp
                            )
                        )
                    },
                    navigationIcon = {
                        IconButton(onClick = onNavigateBack) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = NeonCyan)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
                )
            }
        ) { padding ->
            Box(modifier = Modifier.fillMaxSize().padding(padding)) {
                val gameState = uiState.gameState
                if (gameState == null) {
                    WaitingScreen(isConnecting = !uiState.isConnected)
                } else {
                    GameContent(
                        gameState = gameState,
                        myUsername = uiState.myUsername ?: username,
                        onCellClick = { viewModel.makeMove(it) }
                    )
                }

                uiState.error?.let { error ->
                    LaunchedEffect(error) {
                        delay(3000)
                        viewModel.clearError()
                    }
                    Snackbar(
                        modifier = Modifier.align(Alignment.BottomCenter).padding(16.dp),
                        containerColor = DarkCard,
                        contentColor = NeonPink
                    ) { Text(error) }
                }
            }
        }
    }
}

@Composable
fun WaitingScreen(isConnecting: Boolean = false) {
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val scale by infiniteTransition.animateFloat(
        initialValue = 0.9f, targetValue = 1.1f,
        animationSpec = infiniteRepeatable(tween(900), RepeatMode.Reverse),
        label = "scale"
    )
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(if (isConnecting) "🔌" else "⏳", fontSize = 52.sp, modifier = Modifier.scale(scale))
        Spacer(Modifier.height(16.dp))
        Text(
            if (isConnecting) "CONNECTING..." else "WAITING FOR OPPONENT",
            style = TextStyle(
                brush = Brush.horizontalGradient(listOf(NeonCyan, NeonPurple)),
                fontWeight = FontWeight.Black,
                letterSpacing = 3.sp,
                textAlign = TextAlign.Center
            )
        )
        Spacer(Modifier.height(8.dp))
        Text(
            if (isConnecting) "Establishing connection" else "Share the room ID with a friend",
            color = GlowWhite.copy(alpha = 0.4f),
            style = MaterialTheme.typography.bodySmall
        )
    }
}

@Composable
fun GameContent(gameState: GameState, myUsername: String, onCellClick: (Int) -> Unit) {
    val isMyTurn = (gameState.current_turn == "X" && myUsername == gameState.host) ||
            (gameState.current_turn == "O" && myUsername == gameState.guest)

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // Players row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            PlayerChip(
                name = gameState.host,
                symbol = "X",
                isActive = gameState.current_turn == "X" && gameState.status == "ongoing",
                color = NeonCyan
            )
            Text("VS", fontWeight = FontWeight.Black, fontSize = 18.sp, color = GlowWhite.copy(alpha = 0.5f))
            PlayerChip(
                name = gameState.guest ?: "Waiting...",
                symbol = "O",
                isActive = gameState.current_turn == "O" && gameState.status == "ongoing",
                color = NeonPurple
            )
        }

        // Status banner
        val (statusText, bannerBrush) = when (gameState.status) {
            "ongoing" -> if (isMyTurn) "YOUR TURN ⚡" to Brush.horizontalGradient(listOf(NeonCyan, NeonCyan.copy(alpha = 0.6f)))
                         else "OPPONENT'S TURN..." to Brush.horizontalGradient(listOf(Color.Gray, Color.Gray))
            "finished" -> if (gameState.winner == myUsername) "🏆 YOU WIN!" to Brush.horizontalGradient(listOf(NeonCyan, NeonPurple))
                          else "💀 YOU LOSE" to Brush.horizontalGradient(listOf(NeonPink, NeonPink.copy(alpha = 0.6f)))
            "draw" -> "🤝 DRAW!" to Brush.horizontalGradient(listOf(Color(0xFFFFAA00), Color(0xFFFF6600)))
            else -> "" to Brush.horizontalGradient(listOf(Color.Gray, Color.Gray))
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, bannerBrush, RoundedCornerShape(12.dp))
                .background(DarkCard, RoundedCornerShape(12.dp))
                .padding(vertical = 12.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                statusText,
                style = TextStyle(
                    brush = bannerBrush,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 2.sp,
                    fontSize = 16.sp,
                    textAlign = TextAlign.Center
                )
            )
        }

        // Board
        TicTacToeBoard(
            board = gameState.board,
            enabled = gameState.status == "ongoing" && isMyTurn,
            onCellClick = onCellClick
        )
    }
}

@Composable
fun TicTacToeBoard(board: List<String>, enabled: Boolean, onCellClick: (Int) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        for (row in 0..2) {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                for (col in 0..2) {
                    val index = row * 3 + col
                    BoardCell(
                        value = board[index],
                        enabled = enabled && board[index] == "-",
                        onClick = { onCellClick(index) }
                    )
                }
            }
        }
    }
}

@Composable
fun BoardCell(value: String, enabled: Boolean, onClick: () -> Unit) {
    val infiniteTransition = rememberInfiniteTransition(label = "cellGlow")
    val glowAlpha by infiniteTransition.animateFloat(
        initialValue = 0.5f, targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(1000), RepeatMode.Reverse),
        label = "glow"
    )

    val borderBrush = when (value) {
        "X" -> Brush.linearGradient(listOf(NeonCyan, NeonCyan.copy(alpha = glowAlpha)))
        "O" -> Brush.linearGradient(listOf(NeonPurple, NeonPurple.copy(alpha = glowAlpha)))
        else -> if (enabled) Brush.linearGradient(listOf(Color(0xFF333366), Color(0xFF333366)))
                else Brush.linearGradient(listOf(Color(0xFF222244), Color(0xFF222244)))
    }

    Box(
        modifier = Modifier
            .size(100.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(DarkCard)
            .border(1.5.dp, borderBrush, RoundedCornerShape(14.dp))
            .clickable(enabled = enabled, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        when (value) {
            "X" -> Text(
                "✕",
                fontSize = 42.sp,
                fontWeight = FontWeight.Black,
                color = NeonCyan
            )
            "O" -> Text(
                "○",
                fontSize = 42.sp,
                fontWeight = FontWeight.Black,
                color = NeonPurple
            )
        }
    }
}

@Composable
fun PlayerChip(name: String, symbol: String, isActive: Boolean, color: Color) {
    val infiniteTransition = rememberInfiniteTransition(label = "chipGlow")
    val alpha by infiniteTransition.animateFloat(
        initialValue = 0.5f, targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(800), RepeatMode.Reverse),
        label = "chipAlpha"
    )

    val borderColor = if (isActive) color.copy(alpha = alpha) else color.copy(alpha = 0.25f)

    Box(
        modifier = Modifier
            .border(1.dp, borderColor, RoundedCornerShape(20.dp))
            .background(
                if (isActive) color.copy(alpha = 0.1f) else Color.Transparent,
                RoundedCornerShape(20.dp)
            )
            .padding(horizontal = 14.dp, vertical = 8.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .background(color.copy(alpha = if (isActive) 0.2f else 0.1f), CircleShape)
                    .border(1.dp, color.copy(alpha = if (isActive) 0.8f else 0.3f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(symbol, fontSize = 13.sp, fontWeight = FontWeight.Black, color = color)
            }
            Text(
                name,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = if (isActive) FontWeight.Bold else FontWeight.Normal,
                color = if (isActive) GlowWhite else GlowWhite.copy(alpha = 0.5f)
            )
        }
    }
}
