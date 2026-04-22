package com.tictactoe.app.ui.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.tictactoe.app.ui.theme.*

@Composable
fun RegisterScreen(
    onRegisterSuccess: (username: String) -> Unit,
    onNavigateToLogin: () -> Unit,
    viewModel: AuthViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var nickname by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var password2 by remember { mutableStateOf("") }

    LaunchedEffect(state) {
        if (state is AuthState.Success) {
            val u = (state as AuthState.Success).username
            viewModel.resetState()
            onRegisterSuccess(u)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBg),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .size(280.dp)
                .offset(x = 80.dp, y = (-150).dp)
                .blur(80.dp)
                .background(NeonPurple.copy(alpha = 0.12f), RoundedCornerShape(50))
        )
        Box(
            modifier = Modifier
                .size(220.dp)
                .offset(x = (-60).dp, y = 180.dp)
                .blur(80.dp)
                .background(NeonCyan.copy(alpha = 0.12f), RoundedCornerShape(50))
        )

        Column(
            modifier = Modifier
                .padding(28.dp)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                "CREATE ACCOUNT",
                style = TextStyle(
                    brush = Brush.horizontalGradient(listOf(NeonPurple, NeonCyan)),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 4.sp,
                    textAlign = TextAlign.Center
                )
            )
            Text(
                "Join the arena",
                style = MaterialTheme.typography.bodyMedium,
                color = GlowWhite.copy(alpha = 0.5f)
            )

            Spacer(Modifier.height(4.dp))

            NeonTextField(value = username, onValueChange = { username = it }, label = "Username")
            NeonTextField(value = nickname, onValueChange = { nickname = it }, label = "Nickname")
            NeonTextField(value = email, onValueChange = { email = it }, label = "Email")
            NeonTextField(value = password, onValueChange = { password = it }, label = "Password", isPassword = true)
            NeonTextField(value = password2, onValueChange = { password2 = it }, label = "Confirm Password", isPassword = true)

            if (state is AuthState.Error) {
                Text(
                    (state as AuthState.Error).message,
                    color = NeonPink,
                    style = MaterialTheme.typography.bodySmall,
                    textAlign = TextAlign.Center
                )
            }

            NeonButton(
                text = "REGISTER",
                isLoading = state is AuthState.Loading,
                enabled = state !is AuthState.Loading && username.isNotBlank() && password.isNotBlank() && password2.isNotBlank(),
                onClick = { viewModel.register(username, password, password2, email, nickname) }
            )

            TextButton(onClick = onNavigateToLogin) {
                Text(
                    "Already have an account? Login",
                    color = NeonPurple.copy(alpha = 0.8f),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}
