package com.tictactoe.app.ui.auth

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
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
    var passwordVisible by remember { mutableStateOf(false) }

    val infiniteTransition = rememberInfiniteTransition(label = "logo")
    val logoScale by infiniteTransition.animateFloat(
        initialValue = 0.97f, targetValue = 1.03f,
        animationSpec = infiniteRepeatable(tween(2000, easing = EaseInOutSine), RepeatMode.Reverse),
        label = "logoScale"
    )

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
            .background(
                Brush.verticalGradient(listOf(Color(0xFF0D1B2A), SurfaceBg, Color(0xFF0F1923)))
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .padding(28.dp)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .scale(logoScale)
                    .size(72.dp)
                    .background(
                        Brush.linearGradient(listOf(PurpleAccent.copy(0.2f), CyanPrimary.copy(0.2f))),
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.PersonAdd, contentDescription = null,
                    tint = PurpleAccent, modifier = Modifier.size(32.dp))
            }

            Text("Create Account", fontSize = 24.sp, fontWeight = FontWeight.Bold,
                color = OnSurfaceHigh)
            Text("Join the arena", style = MaterialTheme.typography.bodyMedium,
                color = OnSurfaceMed)

            Spacer(Modifier.height(4.dp))

            OutlinedTextField(value = username, onValueChange = { username = it },
                label = { Text("Username") },
                leadingIcon = { Icon(Icons.Default.Person, null, tint = CyanPrimary) },
                singleLine = true, modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp), colors = authFieldColors())

            OutlinedTextField(value = nickname, onValueChange = { nickname = it },
                label = { Text("Nickname") },
                leadingIcon = { Icon(Icons.Default.Badge, null, tint = CyanPrimary) },
                singleLine = true, modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp), colors = authFieldColors())

            OutlinedTextField(value = email, onValueChange = { email = it },
                label = { Text("Email") },
                leadingIcon = { Icon(Icons.Default.Email, null, tint = CyanPrimary) },
                singleLine = true, modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                colors = authFieldColors())

            OutlinedTextField(value = password, onValueChange = { password = it },
                label = { Text("Password") },
                leadingIcon = { Icon(Icons.Default.Lock, null, tint = CyanPrimary) },
                trailingIcon = {
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(if (passwordVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                            null, tint = OnSurfaceMed)
                    }
                },
                singleLine = true, modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                colors = authFieldColors())

            OutlinedTextField(value = password2, onValueChange = { password2 = it },
                label = { Text("Confirm Password") },
                leadingIcon = { Icon(Icons.Default.LockOpen, null, tint = CyanPrimary) },
                singleLine = true, modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                colors = authFieldColors())

            if (state is AuthState.Error) {
                Card(colors = CardDefaults.cardColors(containerColor = RedResult.copy(0.1f)),
                    shape = RoundedCornerShape(10.dp)) {
                    Text((state as AuthState.Error).message, color = RedResult,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                        textAlign = TextAlign.Center)
                }
            }

            Button(
                onClick = { viewModel.register(username, password, password2, email, nickname) },
                modifier = Modifier.fillMaxWidth().height(52.dp),
                enabled = state !is AuthState.Loading && username.isNotBlank()
                        && password.isNotBlank() && password2.isNotBlank(),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = CyanPrimary)
            ) {
                if (state is AuthState.Loading) {
                    CircularProgressIndicator(modifier = Modifier.size(22.dp),
                        color = Color(0xFF003549), strokeWidth = 2.dp)
                } else {
                    Text("Register", fontWeight = FontWeight.Bold,
                        fontSize = 16.sp, color = Color(0xFF003549))
                }
            }

            TextButton(onClick = onNavigateToLogin) {
                Text("Already have an account? Sign in",
                    color = CyanPrimary, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}
