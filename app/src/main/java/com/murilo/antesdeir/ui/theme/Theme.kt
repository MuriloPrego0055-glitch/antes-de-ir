
package com.murilo.antesdeir.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

// Esquema de cores personalizado
private val AppColorScheme = lightColorScheme(
    primary = CherryRed,
    onPrimary = PureWhite,

    primaryContainer = SoftPink,
    onPrimaryContainer = DarkWine,

    secondary = DeepRed,
    onSecondary = PureWhite,

    secondaryContainer = LightPink,
    onSecondaryContainer = DarkWine,

    tertiary = CandyRed,
    onTertiary = DarkWine,

    background = Cream,
    onBackground = DarkWine,

    surface = Cream,
    onSurface = DarkWine,

    surfaceVariant = LightPink,
    onSurfaceVariant = DarkWine,

    outline = SoftShadow,

    error = DeepRed,
    onError = PureWhite
)

// Formas arredondadas
private val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(28.dp),
    extraLarge = RoundedCornerShape(36.dp)
)

// Tema principal do aplicativo
@Composable
fun AntesDeIrTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = AppColorScheme,
        typography = Typography,
        shapes = AppShapes,
        content = content
    )
}
