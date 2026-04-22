package com.tictactoe.app.ui.auth

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.tictactoe.app.ui.theme.*

@Composable
fun LoginScreen(
    onLoginSuccess: (username: String) -> Unit,
    onNavigateToRegister: () -> Unit,
    viewModel: AuthViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    val infiniteTransition = rememberInfiniteTransition(label = "glow")
    val glowAlpha by infiniteTransition.animateFloat(
        initialValue = 0.4f, targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(1200), RepeatMode.Reverse),
        label = "glowAlpha"
    )

    LaunchedEffect(state) {
        if (state is AuthState.Success) {
            val u = (state as AuthState.Success).username
            viewModel.resetState()
            onLoginSuccess(u)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBg),
        contentAlignment = Alignment.Center
    ) {
        // Background glow blobs
        Box(
            modifier = Modifier
                .size(300.dp)
                .offset(x = (-60).dp, y = (-180).dp)
                .blur(80.dp)
                .background(NeonCyan.copy(alpha = 0.15f), shape = RoundedCornerShape(50))
        )
        Box(
            modifier = Modifier
                .size(250.dp)
                .offset(x = 80.dp, y = 200.dp)
                .blur(80.dp)
                .background(NeonPurple.copy(alpha = 0.15f), shape = RoundedCornerShape(50))
        )

        Column(
            modifier = Modifier
                .padding(28.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Logo 
            Text(
                "✕ ○",
                fontSize = 48.sp,
                fontWeight = FontWeight.Black,
                color = NeonCyan.copy(alpha = glowAlpha),
                textAlign = TextAlign.Center
            )
            Text(
                "TIC TAC TOE",
                style = TextStyle(
                    brush = Brush.horizontalGradient(listOf(NeonCyan, NeonPurple)),
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 6.sp,
                    textAlign = TextAlign.Center
                )
            )
            Text(
                "Sign in to battle",
                style = MaterialTheme.typography.bodyMedium,
                color = GlowWhite.copy(alpha = 0.5f)
            )

            Spacer(Modifier.height(8.dp))

            NeonTextField(value = username, onValueChange = { username = it }, label = "Username")
            NeonTextField(
                value = password, onValueChange = { password = it }, label = "Password",
                isPassword = true
            )

            if (state is AuthState.Error) {
                Text(
                    (state as AuthState.Error).message,
                    color = NeonPink,
                    style = MaterialTheme.typography.bodySmall,
                    textAlign = TextAlign.Center
                )
            }

            NeonButton(
                text = "LOGIN",
                isLoading = state is AuthState.Loading,
                enabled = state !is AuthState.Loading && username.isNotBlank() && password.isNotBlank(),
                onClick = { viewModel.login(username, password) }
            )

            TextButton(onClick = onNavigateToRegister) {
                Text(
                    "No account? Register here",
                    color = NeonCyan.copy(alpha = 0.8f),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}
