package com.ailifeos.feature.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ailifeos.core.designsystem.component.AiLifeTextField
import com.ailifeos.core.designsystem.component.GlassCard
import com.ailifeos.core.designsystem.component.PasswordTextField
import com.ailifeos.core.designsystem.component.PrimaryButton
import com.ailifeos.core.designsystem.theme.AiLifeGradients

@Composable
fun RegisterRoute(
    onNavigateBack: () -> Unit,
    viewModel: AuthViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    RegisterScreen(
        state = state,
        onNameChange = viewModel::onNameChange,
        onEmailChange = viewModel::onEmailChange,
        onPasswordChange = viewModel::onPasswordChange,
        onSignUp = viewModel::signUp,
        onNavigateBack = onNavigateBack,
    )
}

@Composable
private fun RegisterScreen(
    state: AuthUiState,
    onNameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onSignUp: () -> Unit,
    onNavigateBack: () -> Unit,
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
            Text("Crea tu cuenta", style = MaterialTheme.typography.headlineMedium, color = Color.White)
            Text(
                "Empieza a construir tu segundo cerebro",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.85f),
            )
            Spacer(Modifier.height(24.dp))

            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    AiLifeTextField(
                        value = state.displayName,
                        onValueChange = onNameChange,
                        label = "Nombre",
                        leadingIcon = Icons.Rounded.Person,
                    )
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
                        label = "Contraseña (mín. 6 caracteres)",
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
                        text = "Crear cuenta",
                        onClick = onSignUp,
                        loading = state.isLoading,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }

            Spacer(Modifier.height(8.dp))
            TextButton(onClick = onNavigateBack, enabled = !state.isLoading) {
                Text("¿Ya tienes cuenta? Inicia sesión", color = Color.White)
            }
        }
    }
}
