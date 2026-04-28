package ni.edu.uam.navegacionentrepantalla.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = Mint90,
    secondary = Sky90,
    tertiary = Peach90,
    background = Color(0xFF102A2A),
    surface = Color(0xFF143232),
    onPrimary = Color(0xFF0E1F1D),
    onSecondary = Color(0xFF0E1F1D),
    onTertiary = Color(0xFF0E1F1D),
    onBackground = Color(0xFFEAF7F4),
    onSurface = Color(0xFFEAF7F4)
)

private val LightColorScheme = lightColorScheme(
    primary = Mint40,
    secondary = Sky40,
    tertiary = Peach40,
    background = Color(0xFFF4FBFA),
    surface = Color(0xFFFFFFFF),
    onPrimary = Color.White,
    onSecondary = Color.White,
  onTertiary = Color.White,
    onBackground = Color(0xFF1E2B2A),
    onSurface = Color(0xFF1E2B2A)
)

@Composable
fun NavegacionentrepantallaTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}