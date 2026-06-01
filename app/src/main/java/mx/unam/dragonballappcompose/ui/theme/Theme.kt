package mx.unam.dragonballappcompose.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

// Por ahora solo tema claro. Puedes agregar darkColorScheme después.
private val LightColors = lightColorScheme(
    primary          = OrangeMain,
    onPrimary        = Surface,
    primaryContainer = OrangeLight,
    secondary        = OrangeDark,
    background       = Background,
    surface          = Surface,
    surfaceVariant   = SurfaceVar,
    onBackground     = TextPrimary,
    onSurface        = TextPrimary,
    error            = ErrorRed
)

@Composable
fun DragonBallAppTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColors,
        typography  = Typography,
        content     = content
    )
}