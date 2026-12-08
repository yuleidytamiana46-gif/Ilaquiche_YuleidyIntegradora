package com.example.tamiana_yuleidy.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

// Tema en blanco y negro. Se reemplazan los fondos y contenedores
// porque Material 3 les pone un tono morado por defecto.
private val BlackAndWhiteColorScheme = lightColorScheme(
    primary = Black,
    onPrimary = White,
    primaryContainer = LightGray,
    onPrimaryContainer = Black,
    secondary = Black,
    onSecondary = White,
    secondaryContainer = LightGray,
    onSecondaryContainer = Black,
    background = White,
    onBackground = Black,
    surface = White,
    onSurface = Black,
    surfaceVariant = LightGray,
    onSurfaceVariant = DarkGray,
    surfaceContainerLowest = White,
    surfaceContainerLow = White,
    surfaceContainer = White,
    surfaceContainerHigh = LightGray,
    surfaceContainerHighest = LightGray,
    outline = MediumGray,
    outlineVariant = BorderGray,
)

@Composable
fun FamiliaDeFamiliasTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = BlackAndWhiteColorScheme,
        content = content,
    )
}
