package com.example.utamuapp.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

// Define the new UTAMU colors directly in this file
private val UtamuBlue = Color(0xFF0D47A1)
private val UtamuGold = Color(0xFFFFD700)
private val UtamuLightBlue = Color(0xFF42A5F5)
private val UtamuBackground = Color(0xFFF5F5F5)
private val UtamuSurface = Color(0xFFFFFFFF)
private val UtamuOnSurface = Color(0xFF000000)

// Updated DarkColorScheme using UTAMU colors
private val DarkColorScheme = darkColorScheme(
    primary = UtamuLightBlue,
    secondary = UtamuGold,
    tertiary = UtamuGold,
    background = Color(0xFF121212),
    surface = Color(0xFF1C1C1E), // A slightly lighter surface for dark mode
    onPrimary = Color.Black,
    onSecondary = Color.Black,
    onTertiary = Color.Black,
    onBackground = Color.White,
    onSurface = Color.White,
)

// Updated LightColorScheme using UTAMU colors
private val LightColorScheme = lightColorScheme(
    primary = UtamuBlue,
    secondary = UtamuGold,
    tertiary = UtamuGold,
    background = UtamuBackground,
    surface = UtamuSurface,
    onPrimary = Color.White,
    onSecondary = Color.Black,
    onTertiary = Color.Black,
    onBackground = UtamuOnSurface,
    onSurface = UtamuOnSurface,
)

@Composable
fun UTAMUAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    // We will set this to 'false' to enforce our custom UTAMU branding
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}


