package com.tictactoe.app.ui.lobby

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.tictactoe.app.data.model.GameHistory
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
    var selectedTab by remember { mutableIntStateOf(0) }

    LaunchedEffect(uiState.joinedRoomId) {
        uiState.joinedRoomId?.let {
            viewModel.clearJoinedRoom()
            onNavigateToGame(it)
        }
    }

    Scaffold(
        containerColor = SurfaceBg,
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .background(
                                    Brush.linearGradient(listOf(CyanPrimary, PurpleAccent)),
                                    CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("✕", fontSize = 16.sp, fontWeight = FontWeight.Black,
                                color = Color.White)
                        }
                        Column {
                            Text("Tic Tac Toe",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = OnSurfaceHigh)
                            Text("Hi, $username",
                                style = MaterialTheme.typography.labelSmall,
                                color = CyanPrimary)
                        }
                    }
                },
                actions = {
                    IconButton(onClick = { viewModel.loadAll() }) {
                        Icon(Icons.Default.Refresh, contentDescription = "Refresh",
                            tint = CyanPrimary)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = SurfaceCard,
                    titleContentColor = OnSurfaceHigh
                )
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { showCreateDialog = true },
                icon = { Icon(Icons.Default.Add, contentDescription = null) },
                text = { Text("New Room", fontWeight = FontWeight.SemiBold) },
                containerColor = CyanPrimary,
                contentColor = Color(0xFF003549)
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {

            // Stats bar
            AnimatedStatsBar(
                waiting = uiState.waitingRooms.size,
                playing = uiState.playingRooms.size,
                history = uiState.gameHistory.size
            )

            // Tab row
            val tabs = listOf(
                Triple("Waiting", Icons.Default.HourglassEmpty, uiState.waitingRooms.size),
                Triple("Playing", Icons.Default.SportsEsports, uiState.playingRooms.size),
                Triple("History", Icons.Default.History, uiState.gameHistory.size)
            )

            TabRow(
                selectedTabIndex = selectedTab,
                containerColor = SurfaceCard,
                contentColor = CyanPrimary,
                indicator = { tabPositions ->
                    Box(
                        modifier = Modifier
                            .tabIndicatorOffset(tabPositions[selectedTab])
                            .height(3.dp)
                            .clip(RoundedCornerShape(topStart = 3.dp, topEnd = 3.dp))
                            .background(
                                Brush.horizontalGradient(listOf(CyanPrimary, PurpleAccent))
                            )
                    )
                }
            ) {
                tabs.forEachIndexed { index, (label, icon, count) ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        selectedContentColor = CyanPrimary,
                        unselectedContentColor = OnSurfaceMed
                    ) {
                        Row(
                            modifier = Modifier.padding(vertical = 12.dp, horizontal = 4.dp),
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(icon, contentDescription = null, modifier = Modifier.size(16.dp))
                            Text(label, style = MaterialTheme.typography.labelMedium,
                                fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Normal)
                            if (count > 0) {
                                Badge(containerColor = if (selectedTab == index) CyanPrimary else OnSurfaceMed) {
                                    Text("$count", fontSize = 10.sp)
                                }
                            }
                        }
                    }
                }
            }

            // Content
            Box(modifier = Modifier.fillMaxSize()) {
                when {
                    uiState.isLoading -> LoadingView()
                    else -> AnimatedContent(
                        targetState = selectedTab,
                        transitionSpec = {
                            fadeIn(tween(200)) togetherWith fadeOut(tween(200))
                        },
                        label = "tabContent"
                    ) { tab ->
                        when (tab) {
                            0 -> WaitingRoomsTab(
                                rooms = uiState.waitingRooms,
                                username = username,
                                onJoin = { viewModel.joinRoom(it) }
                            )
                            1 -> PlayingRoomsTab(rooms = uiState.playingRooms)
                            2 -> HistoryTab(history = uiState.gameHistory, username = username)
                            else -> Unit
                        }
                    }
                }

                uiState.error?.let {
                    Snackbar(
                        modifier = Modifier.align(Alignment.BottomCenter).padding(16.dp),
                        containerColor = SurfaceElevated,
                        contentColor = RedResult,
                        action = {
                            TextButton(onClick = { viewModel.loadAll() }) {
                                Text("Retry", color = CyanPrimary)
                            }
                        }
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
fun AnimatedStatsBar(waiting: Int, playing: Int, history: Int) {
    val infiniteTransition = rememberInfiniteTransition(label = "statsGlow")
    val glowAlpha by infiniteTransition.animateFloat(
        initialValue = 0.6f, targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(1500), RepeatMode.Reverse),
        label = "glow"
    )
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(SurfaceCard)
            .padding(horizontal = 16.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        StatChip(icon = Icons.Default.HourglassEmpty, label = "Waiting",
            value = waiting, color = AmberWaiting.copy(alpha = glowAlpha))
        StatChip(icon = Icons.Default.SportsEsports, label = "Playing",
            value = playing, color = GreenOnline.copy(alpha = glowAlpha))
        StatChip(icon = Icons.Default.EmojiEvents, label = "Finished",
            value = history, color = CyanPrimary.copy(alpha = glowAlpha))
    }
}

@Composable
fun StatChip(icon: ImageVector, label: String, value: Int, color: Color) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(14.dp))
        Text(label, style = MaterialTheme.typography.labelSmall, color = OnSurfaceMed)
        Text("$value", style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold, color = color)
    }
}

// ── Waiting Rooms Tab ──────────────────────────────────────────────────────────

@Composable
fun WaitingRoomsTab(rooms: List<Room>, username: String, onJoin: (Int) -> Unit) {
    if (rooms.isEmpty()) {
        EmptyState(
            icon = Icons.Default.HourglassEmpty,
            title = "No waiting rooms",
            subtitle = "Tap + to create one and invite a friend"
        )
    } else {
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            itemsIndexed(rooms) { index, room ->
                AnimatedRoomCard(index = index) {
                    WaitingRoomCard(
                        room = room,
                        isOwnRoom = room.host.username == username,
                        onJoin = { onJoin(room.id) }
                    )
                }
            }
        }
    }
}

@Composable
fun WaitingRoomCard(room: Room, isOwnRoom: Boolean, onJoin: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceElevated),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(14.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .background(
                            Brush.linearGradient(listOf(AmberWaiting.copy(0.2f), AmberWaiting.copy(0.05f))),
                            RoundedCornerShape(12.dp)
                        )
                        .border(1.dp, AmberWaiting.copy(0.4f), RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.HourglassEmpty, contentDescription = null,
                        tint = AmberWaiting, modifier = Modifier.size(22.dp))
                }
                Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    Text(room.name, fontWeight = FontWeight.SemiBold,
                        fontSize = 15.sp, color = OnSurfaceHigh,
                        maxLines = 1, overflow = TextOverflow.Ellipsis)
                    Text("Host: ${room.host.nickname}",
                        style = MaterialTheme.typography.bodySmall, color = OnSurfaceMed)
                }
            }

            if (isOwnRoom) {
                SurfaceChip(label = "Your Room", color = PurpleAccent)
            } else {
                Button(
                    onClick = onJoin,
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = CyanPrimary),
                    contentPadding = PaddingValues(horizontal = 18.dp, vertical = 8.dp)
                ) {
                    Text("Join", fontWeight = FontWeight.Bold,
                        fontSize = 13.sp, color = Color(0xFF003549))
                }
            }
        }
    }
}

// ── Playing Rooms Tab ──────────────────────────────────────────────────────────

@Composable
fun PlayingRoomsTab(rooms: List<Room>) {
    if (rooms.isEmpty()) {
        EmptyState(
            icon = Icons.Default.SportsEsports,
            title = "No games in progress",
            subtitle = "Active games will appear here"
        )
    } else {
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            itemsIndexed(rooms) { index, room ->
                AnimatedRoomCard(index = index) {
                    PlayingRoomCard(room = room)
                }
            }
        }
    }
}

@Composable
fun PlayingRoomCard(room: Room) {
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val pulseAlpha by infiniteTransition.animateFloat(
        initialValue = 0.4f, targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(900), RepeatMode.Reverse),
        label = "pulseAlpha"
    )

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceElevated),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(14.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .background(
                            Brush.linearGradient(listOf(GreenOnline.copy(0.2f), GreenOnline.copy(0.05f))),
                            RoundedCornerShape(12.dp)
                        )
                        .border(1.dp, GreenOnline.copy(pulseAlpha), RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.SportsEsports, contentDescription = null,
                        tint = GreenOnline.copy(alpha = pulseAlpha), modifier = Modifier.size(22.dp))
                }
                Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    Text(room.name, fontWeight = FontWeight.SemiBold,
                        fontSize = 15.sp, color = OnSurfaceHigh)
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically) {
                        Text(room.host.nickname, style = MaterialTheme.typography.bodySmall,
                            color = CyanPrimary)
                        Text("vs", style = MaterialTheme.typography.bodySmall, color = OnSurfaceMed)
                        Text(room.guest?.nickname ?: "?", style = MaterialTheme.typography.bodySmall,
                            color = PurpleAccent)
                    }
                }
            }
            SurfaceChip(label = "LIVE", color = GreenOnline, pulsing = true)
        }
    }
}

// ── History Tab ────────────────────────────────────────────────────────────────

@Composable
fun HistoryTab(history: List<GameHistory>, username: String) {
    if (history.isEmpty()) {
        EmptyState(
            icon = Icons.Default.History,
            title = "No games yet",
            subtitle = "Completed games will appear here"
        )
    } else {
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            itemsIndexed(history) { index, game ->
                AnimatedRoomCard(index = index) {
                    HistoryCard(game = game, username = username)
                }
            }
        }
    }
}

@Composable
fun HistoryCard(game: GameHistory, username: String) {
    val iWon = game.winner?.username == username
    val isDraw = game.status == "draw"
    val resultColor = when {
        isDraw -> AmberWaiting
        iWon -> GreenOnline
        else -> RedResult
    }
    val resultLabel = when {
        isDraw -> "Draw"
        iWon -> "Win"
        else -> "Loss"
    }
    val resultIcon = when {
        isDraw -> Icons.Default.Balance
        iWon -> Icons.Default.EmojiEvents
        else -> Icons.Default.SentimentDissatisfied
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceElevated),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(14.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .background(resultColor.copy(0.15f), RoundedCornerShape(12.dp))
                        .border(1.dp, resultColor.copy(0.4f), RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(resultIcon, contentDescription = null,
                        tint = resultColor, modifier = Modifier.size(22.dp))
                }
                Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    Text(game.room_name.ifBlank { "Room #${game.room}" },
                        fontWeight = FontWeight.SemiBold, fontSize = 15.sp, color = OnSurfaceHigh)
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically) {
                        Text(game.host_username, style = MaterialTheme.typography.bodySmall,
                            color = CyanPrimary)
                        Text("vs", style = MaterialTheme.typography.bodySmall, color = OnSurfaceMed)
                        Text(game.guest_username ?: "?",
                            style = MaterialTheme.typography.bodySmall, color = PurpleAccent)
                    }
                }
            }
            SurfaceChip(label = resultLabel, color = resultColor)
        }
    }
}

// ── Shared components ──────────────────────────────────────────────────────────

@Composable
fun AnimatedRoomCard(index: Int, content: @Composable () -> Unit) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(index * 60L)
        visible = true
    }
    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(tween(300)) + slideInVertically(tween(300)) { it / 3 }
    ) {
        content()
    }
}

@Composable
fun SurfaceChip(label: String, color: Color, pulsing: Boolean = false) {
    val infiniteTransition = rememberInfiniteTransition(label = "chip")
    val scale by infiniteTransition.animateFloat(
        initialValue = 1f, targetValue = if (pulsing) 1.06f else 1f,
        animationSpec = infiniteRepeatable(tween(700), RepeatMode.Reverse),
        label = "chipScale"
    )
    Box(
        modifier = Modifier
            .scale(scale)
            .background(color.copy(alpha = 0.15f), RoundedCornerShape(20.dp))
            .border(1.dp, color.copy(alpha = 0.5f), RoundedCornerShape(20.dp))
            .padding(horizontal = 10.dp, vertical = 5.dp)
    ) {
        Text(label, fontSize = 11.sp, fontWeight = FontWeight.Bold,
            color = color, letterSpacing = 0.5.sp)
    }
}

@Composable
fun EmptyState(icon: ImageVector, title: String, subtitle: String) {
    val infiniteTransition = rememberInfiniteTransition(label = "empty")
    val scale by infiniteTransition.animateFloat(
        initialValue = 0.95f, targetValue = 1.05f,
        animationSpec = infiniteRepeatable(tween(1800), RepeatMode.Reverse),
        label = "emptyScale"
    )
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(icon, contentDescription = null,
            modifier = Modifier.size(64.dp).scale(scale),
            tint = OnSurfaceMed.copy(alpha = 0.4f))
        Spacer(Modifier.height(16.dp))
        Text(title, style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold, color = OnSurfaceMed)
        Spacer(Modifier.height(6.dp))
        Text(subtitle, style = MaterialTheme.typography.bodySmall,
            color = OnSurfaceMed.copy(0.6f), textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 40.dp))
    }
}

@Composable
fun LoadingView() {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        CircularProgressIndicator(color = CyanPrimary, strokeWidth = 3.dp)
        Spacer(Modifier.height(12.dp))
        Text("Loading...", color = OnSurfaceMed, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
fun CreateRoomDialog(onDismiss: () -> Unit, onCreate: (String) -> Unit) {
    var roomName by remember { mutableStateOf("") }
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = SurfaceCard,
        shape = RoundedCornerShape(20.dp),
        icon = {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(CyanPrimary.copy(0.15f), CircleShape)
                    .border(1.dp, CyanPrimary.copy(0.4f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Add, contentDescription = null,
                    tint = CyanPrimary, modifier = Modifier.size(24.dp))
            }
        },
        title = {
            Text("Create Room", fontWeight = FontWeight.Bold,
                color = OnSurfaceHigh, textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth())
        },
        text = {
            OutlinedTextField(
                value = roomName,
                onValueChange = { roomName = it },
                label = { Text("Room name") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = CyanPrimary,
                    unfocusedBorderColor = DividerColor,
                    focusedTextColor = OnSurfaceHigh,
                    unfocusedTextColor = OnSurfaceHigh,
                    cursorColor = CyanPrimary,
                    focusedContainerColor = SurfaceElevated,
                    unfocusedContainerColor = SurfaceElevated,
                    focusedLabelColor = CyanPrimary,
                    unfocusedLabelColor = OnSurfaceMed
                )
            )
        },
        confirmButton = {
            Button(
                onClick = { if (roomName.isNotBlank()) onCreate(roomName) },
                enabled = roomName.isNotBlank(),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = CyanPrimary)
            ) {
                Text("Create", fontWeight = FontWeight.Bold, color = Color(0xFF003549))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel", color = OnSurfaceMed)
            }
        }
    )
}
