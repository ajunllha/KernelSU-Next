package com.kaer.ksunext.ui.theme

import android.os.Build
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = PRIMARY_DARK,
    onPrimary = Color(0xFF2E1A56),
    primaryContainer = Color(0xFF4A3480),
    onPrimaryContainer = Color(0xFFE9DEF8),
    secondary = SECONDARY_DARK,
    onSecondary = Color(0xFF5C2440),
    secondaryContainer = Color(0xFF6E3555),
    onSecondaryContainer = Color(0xFFFFD9E8),
    tertiary = Color(0xFFA8C4F5),
    onTertiary = Color(0xFF1D3461),
    tertiaryContainer = Color(0xFF2F4A7A),
    onTertiaryContainer = Color(0xFFD9E6FF),
    background = EASYSU_BG_DARK,
    onBackground = Color(0xFFEDE6FA),
    surface = EASYSU_SURFACE_DARK,
    onSurface = Color(0xFFEDE6FA),
    surfaceVariant = Color(0xFF32264F),
    onSurfaceVariant = Color(0xFFCFC2E8),
    surfaceContainer = Color(0xFF251C3D),
    surfaceContainerLow = Color(0xFF1E1733),
    surfaceContainerHigh = Color(0xFF2E2249),
    outline = Color(0xFF8B7BB5),
    outlineVariant = Color(0xFF4A3D6B)
)

private val LightColorScheme = lightColorScheme(
    primary = PRIMARY,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFE9DEF8),
    onPrimaryContainer = Color(0xFF341E66),
    secondary = Color(0xFFB95C82),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFFD9E8),
    onSecondaryContainer = Color(0xFF5C2440),
    tertiary = EASYSU_BLUE,
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFD9E6FF),
    onTertiaryContainer = Color(0xFF1D3461),
    background = EASYSU_BG_LIGHT,
    onBackground = Color(0xFF2E2445),
    surface = Color.White,
    onSurface = Color(0xFF2E2445),
    surfaceVariant = EASYSU_SURFACE_LIGHT,
    onSurfaceVariant = Color(0xFF5B4A7A),
    surfaceContainer = Color(0xFFF6F1FF),
    surfaceContainerLow = Color(0xFFFBF8FF),
    surfaceContainerHigh = Color(0xFFEEE4FB),
    outline = Color(0xFF9A86C4),
    outlineVariant = Color(0xFFD9CCF2)
)

fun Color.blend(other: Color, ratio: Float): Color {
    val inverse = 1f - ratio
    return Color(
        red = red * inverse + other.red * ratio,
        green = green * inverse + other.green * ratio,
        blue = blue * inverse + other.blue * ratio,
        alpha = alpha
    )
}

@Composable
fun KernelSUTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // EasySU uses its own purple palette by default instead of dynamic color.
    dynamicColor: Boolean = false,
    amoledMode: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        amoledMode && darkTheme && dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            val dynamicScheme = dynamicDarkColorScheme(context)
            dynamicScheme.copy(
                background = AMOLED_BLACK,
                surface = AMOLED_BLACK,
                surfaceVariant = dynamicScheme.surfaceVariant.blend(AMOLED_BLACK, 0.6f),
                surfaceContainer = dynamicScheme.surfaceContainer.blend(AMOLED_BLACK, 0.6f),
                surfaceContainerLow = dynamicScheme.surfaceContainerLow.blend(AMOLED_BLACK, 0.6f),
                surfaceContainerLowest = dynamicScheme.surfaceContainerLowest.blend(AMOLED_BLACK, 0.6f),
                surfaceContainerHigh = dynamicScheme.surfaceContainerHigh.blend(AMOLED_BLACK, 0.6f),
                surfaceContainerHighest = dynamicScheme.surfaceContainerHighest.blend(AMOLED_BLACK, 0.6f)
            )
        }
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        amoledMode && darkTheme -> {
            DarkColorScheme.copy(
                background = AMOLED_BLACK,
                surface = AMOLED_BLACK,
                surfaceVariant = DARK_GREY.blend(AMOLED_BLACK, 0.8f),
                surfaceContainer = DARK_GREY.blend(AMOLED_BLACK, 0.8f),
                surfaceContainerLow = DARK_GREY.blend(AMOLED_BLACK, 0.8f),
                surfaceContainerLowest = DARK_GREY.blend(AMOLED_BLACK, 0.8f),
                surfaceContainerHigh = DARK_GREY.blend(AMOLED_BLACK, 0.8f),
                surfaceContainerHighest = DARK_GREY.blend(AMOLED_BLACK, 0.8f),
            )
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    SystemBarStyle(
        darkMode = darkTheme
    )

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

@Composable
private fun SystemBarStyle(
    darkMode: Boolean,
    statusBarScrim: Color = Color.Transparent,
    navigationBarScrim: Color = Color.Transparent,
) {
    val context = LocalContext.current
    val activity = context as ComponentActivity

    SideEffect {
        activity.enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.auto(
                statusBarScrim.toArgb(),
                statusBarScrim.toArgb(),
            ) { darkMode },
            navigationBarStyle = when {
                darkMode -> SystemBarStyle.dark(
                    navigationBarScrim.toArgb()
                )

                else -> SystemBarStyle.light(
                    navigationBarScrim.toArgb(),
                    navigationBarScrim.toArgb(),
                )
            }
        )
    }
}