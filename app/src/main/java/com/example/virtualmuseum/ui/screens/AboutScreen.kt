package com.example.virtualmuseum.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Museum
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.virtualmuseum.ui.components.CustomCard
import com.example.virtualmuseum.ui.components.InfoRow
import com.example.virtualmuseum.ui.components.MuseumToolbar

/**
 * SRP: Pantalla About con responsabilidad única de mostrar información del museo virtual.
 * Usa CustomCard (OCP) para mostrar secciones de contenido extensibles.
 */
@Composable
fun AboutScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        topBar = {
            MuseumToolbar(
                title = "Acerca de",
                showBackButton = true,
                onBackClick = onBackClick
            )
        }
    ) { paddingValues ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp)
        ) {
            Spacer(modifier = Modifier.height(32.dp))

            // Header Icon
            Box(
                modifier = Modifier
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(96.dp)
                        .background(
                            MaterialTheme.colorScheme.primaryContainer,
                            RoundedCornerShape(32.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Museum,
                        contentDescription = "Museum Icon",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(48.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Titles
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Virtual Museum",
                    style = MaterialTheme.typography.displayMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Museo Interactivo Digital",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Misión - usando CustomCard (OCP)
            CustomCard {
                Text(
                    text = "Nuestra Misión",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Virtual Museum es una aplicación dedicada a acercar el patrimonio " +
                            "cultural y científico de la humanidad a todos los usuarios. " +
                            "Nuestra misión es democratizar el acceso al conocimiento " +
                            "histórico, artístico, tecnológico y científico a través de " +
                            "experiencias digitales interactivas y enriquecedoras.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Colecciones - usando CustomCard (OCP)
            CustomCard {
                Text(
                    text = "Nuestras Colecciones",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(12.dp))
                InfoRow(label = "Arte:", value = "Obras maestras de la historia universal")
                InfoRow(label = "Tecnología:", value = "Inventos que cambiaron el mundo")
                InfoRow(label = "Historia:", value = "Documentos y artefactos históricos")
                InfoRow(label = "Ciencia:", value = "Descubrimientos fundamentales")
            }

            Spacer(modifier = Modifier.height(24.dp))

            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))

            Spacer(modifier = Modifier.height(24.dp))

            // Información técnica
            CustomCard {
                Text(
                    text = "Información Técnica",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(12.dp))
                InfoRow(label = "Versión:", value = "2.0.0 Premium")
                InfoRow(label = "Plataforma:", value = "Android - Jetpack Compose")
                InfoRow(label = "Arquitectura:", value = "MVVM + Clean Architecture")
                InfoRow(label = "Principios:", value = "SOLID")
                InfoRow(label = "UI:", value = "Material Design 3")
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Créditos
            CustomCard {
                Text(
                    text = "Créditos",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Desarrollo Avanzado en Nuevas Plataformas",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "Laboratorio 6 — SOLID en Compose",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "MSc. Norman Patrick Harvey Arce",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Spacer(modifier = Modifier.height(48.dp))
        }
    }
}
