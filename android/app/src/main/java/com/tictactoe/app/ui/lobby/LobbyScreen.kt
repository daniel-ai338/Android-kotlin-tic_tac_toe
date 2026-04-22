package com.tictactoe.app.ui.lobby

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.tictactoe.app.data.model.Room
import com.tictactoe.app.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LobbyScreen(
    username: String,
    onNavigateToGame: (Int) -> Unit,
    viewModel: LobbyViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    var showCreateDialog by remember { mutableStateOf(false) }

    LaunchedEffect(uiState.joinedRoomId) {
        uiState.joinedRoomId?.let {
            viewModel.clearJoinedRoom()
            onNavigateToGame(it)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBg)
    ) {
        Box(
            modifier = Modifier
                .size(300.dp).offset(x = 100.dp, y = (-50).dp).blur(100.dp)
                .background(NeonCyan.copy(alpha = 0.08f), RoundedCornerShape(50))
        )
        Box(
            modifier = Modifier
                .size(250.dp).offset(x = (-50).dp, y = 400.dp).blur(100.dp)
                .background(NeonPurple.copy(alpha = 0.08f), RoundedCornerShape(50))
        )

        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            "GAME LOBBY",
                            style = TextStyle(
                                brush = Brush.horizontalGradient(listOf(NeonCyan, NeonPurple)),
                                fontWeight = FontWeight.Black,
                                letterSpacing = 4.sp
                            )
                        )
                    },
                    actions = {
                        IconButton(onClick = { viewModel.loadRooms() }) {
                            Icon(Icons.Default.Refresh, contentDescription = "Refresh", tint = NeonCyan)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
                )
            },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = { showCreateDialog = true },
                    containerColor = Color.Transparent,
                    modifier = Modifier.border(
                        1.5.dp,
                        Brush.linearGradient(listOf(NeonCyan, NeonPurple)),
                        RoundedCornerShape(16.dp)
                    )
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Create Room",
                        tint = NeonCyan, modifier = Modifier.size(28.dp))
                }
            }
        ) { padding ->
            Box(modifier = Modifier.fillMaxSize().padding(padding)) {
                when {
                    uiState.isLoading -> {
                        Column(
                            modifier = Modifier.align(Alignment.Center),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            CircularProgressIndicator(color = NeonCyan, strokeWidth = 2.dp)
                            Text("Loading rooms...", color = GlowWhite.copy(alpha = 0.5f))
                        }
                    }
                    uiState.rooms.isEmpty() -> {
                        Column(
                            modifier = Modifier.align(Alignment.Center),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text("⚡", fontSize = 48.sp)
                            Text(
                                "NO ROOMS AVAILABLE",
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 2.sp,
                                color = GlowWhite.copy(alpha = 0.7f)
                            )
                            Text(
                                "Create one to start the battle",
                                color = GlowWhite.copy(alpha = 0.4f),
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                    else -> {
                        LazyColumn(
                            contentPadding = PaddingValues(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(uiState.rooms) { room ->
                                RoomCard(
                                    room = room,
                                    isOwnRoom = room.host.username == username,
                                    onJoin = { viewModel.joinRoom(room.id) }
                                )
                            }
                        }
                    }
                }

                uiState.error?.let {
                    Snackbar(
                        modifier = Modifier.align(Alignment.BottomCenter).padding(16.dp),
                        containerColor = DarkCard,
                        contentColor = NeonPink
                    ) { Text(it) }
                }
            }
        }
    }

    if (showCreateDialog) {
        CreateRoomDialog(
            onDismiss = { showCreateDialog = false },
            onCreate = { name ->
                showCreateDialog = false
                viewModel.createRoom(name)
            }
        )
    }
}

@Composable
fun RoomCard(room: Room, isOwnRoom: Boolean, onJoin: () -> Unit) {
    val borderBrush = if (isOwnRoom)
        Brush.horizontalGradient(listOf(NeonPurple, NeonPurple.copy(alpha = 0.4f)))
    else
        Brush.horizontalGradient(listOf(NeonCyan.copy(alpha = 0.6f), NeonPurple.copy(alpha = 0.6f)))

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, borderBrush, RoundedCornerShape(16.dp))
            .background(DarkCard, RoundedCornerShape(16.dp))
    ) {
        Row(
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(room.name, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = GlowWhite)
                Text(
                    "Host: ${room.host.nickname}",
                    style = MaterialTheme.typography.bodySmall,
                    color = NeonCyan.copy(alpha = 0.7f)
                )
            }

            if (isOwnRoom) {
                Box(
                    modifier = Modifier
                        .border(1.dp, NeonPurple.copy(alpha = 0.5f), RoundedCornerShape(20.dp))
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text("YOUR ROOM", fontSize = 11.sp, color = NeonPurple,
                        fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                }
            } else {
                val joinBrush = if (!room.is_full)
                    Brush.horizontalGradient(listOf(NeonCyan, NeonPurple))
                else
                    Brush.horizontalGradient(listOf(Color.Gray, Color.DarkGray))

                Button(
                    onClick = onJoin,
                    enabled = !room.is_full,
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Transparent,
                        disabledContainerColor = Color.Transparent
                    ),
                    contentPadding = PaddingValues(0.dp),
                    modifier = Modifier.border(1.dp, joinBrush, RoundedCornerShape(10.dp))
                ) {
                    Text(
                        if (room.is_full) "FULL" else "JOIN",
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                        style = TextStyle(
                            brush = joinBrush,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 2.sp
                        )
                    )
                }
            }
        }
    }
}

@Composable
fun CreateRoomDialog(onDismiss: () -> Unit, onCreate: (String) -> Unit) {
    var roomName by remember { mutableStateOf("") }
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = DarkSurface,
        title = {
            Text(
                "CREATE ROOM",
                style = TextStyle(
                    brush = Brush.horizontalGradient(listOf(NeonCyan, NeonPurple)),
                    fontWeight = FontWeight.Black,
                    letterSpacing = 3.sp
                )
            )
        },
        text = {
            NeonTextField(value = roomName, onValueChange = { roomName = it }, label = "Room Name")
        },
        confirmButton = {
            TextButton(
                onClick = { if (roomName.isNotBlank()) onCreate(roomName) },
                enabled = roomName.isNotBlank()
            ) {
                Text("CREATE", color = NeonCyan, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("CANCEL", color = GlowWhite.copy(alpha = 0.5f))
            }
        }
    )
}
