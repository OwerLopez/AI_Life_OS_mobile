package com.ailifeos.feature.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ailifeos.core.designsystem.R as DesignSystemR
import com.ailifeos.core.designsystem.component.AiLifeTextField
import com.ailifeos.core.designsystem.component.GlassCard
import com.ailifeos.core.designsystem.component.PasswordTextField
import com.ailifeos.core.designsystem.component.PrimaryButton
import com.ailifeos.core.designsystem.theme.AiLifeGradients
import kotlinx.coroutines.launch

@Composable
fun LoginRoute(
    onNavigateToRegister: () -> Unit,
    viewModel: AuthViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val webClientId = stringResource(R.string.google_web_client_id)
    val helper = remember { GoogleSignInHelper() }

    LoginScreen(
        state = state,
        onEmailChange = viewModel::onEmailChange,
        onPasswordChange = viewModel::onPasswordChange,
        onSignIn = viewModel::signIn,
        onNavigateToRegister = onNavigateToRegister,
        onGoogleSignIn = {
            viewModel.setGoogleLoading()
            scope.launch {
                runCatching { helper.getIdToken(context, webClientId) }
                    .onSuccess { viewModel.onGoogleIdToken(it) }
                    .onFailure { viewModel.onGoogleError(it.message ?: "No se pudo continuar con Google.") }
            }
        },
    )
}

@Composable
private fun LoginScreen(
    state: AuthUiState,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onSignIn: () -> Unit,
    onNavigateToRegister: () -> Unit,
    onGoogleSignIn: () -> Unit,
) {
    Box(Modifier.fillMaxSize().background(AiLifeGradients.aurora)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Image(
                painter = painterResource(DesignSystemR.drawable.ic_app_logo),
                contentDescription = null,
                modifier = Modifier.size(88.dp),
            )
            Spacer(Modifier.height(16.dp))
            Text("AI Life OS", style = MaterialTheme.typography.displaySmall, color = Color.White)
            Text(
                "Tu segundo cerebro inteligente",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.85f),
            )
            Spacer(Modifier.height(28.dp))

            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Column(
                    Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Text("Iniciar sesión", style = MaterialTheme.typography.titleLarge)
                    AiLifeTextField(
                        value = state.email,
                        onValueChange = onEmailChange,
                        label = "Correo electrónico",
                        leadingIcon = Icons.Rounded.Email,
                        keyboardType = KeyboardType.Email,
                    )
                    PasswordTextField(
                        value = state.password,
                        onValueChange = onPasswordChange,
                        label = "Contraseña",
                        leadingIcon = Icons.Rounded.Lock,
                    )

                    if (state.errorMessage != null) {
                        Text(
                            state.errorMessage,
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodyMedium,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth(),
                        )
                    }

                    PrimaryButton(
                        text = "Entrar",
                        onClick = onSignIn,
                        loading = state.isLoading,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    GoogleSignInButton(
                        onClick = onGoogleSignIn,
                        enabled = !state.isLoading,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }

            Spacer(Modifier.height(8.dp))
            TextButton(onClick = onNavigateToRegister, enabled = !state.isLoading) {
                Text("¿No tienes cuenta? Créala", color = Color.White)
            }
        }
    }
}
