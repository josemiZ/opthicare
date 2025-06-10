package com.crombie.opthicare.presentation.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = AccentLight,
    onPrimary = PrimaryDarkest,
    secondary = GrayLightBlue,
    onSecondary = PrimaryDarkest,
    tertiary = PrimaryDeep,
    onTertiary = White,
    background = PrimaryDarkest,
    onBackground = BackgroundLight,
    surface = PrimaryDark,
    onSurface = BackgroundLight,
    outline = SecondaryText,
)

private val LightColorScheme = lightColorScheme(
    primary = AccentBlue,
    onPrimary = White,
    secondary = SecondaryText,
    onSecondary = White,
    tertiary = GrayLightBlue,
    onTertiary = PrimaryDarkest,
    background = BackgroundLight,
    onBackground = PrimaryDarkest,
    surface = White,
    onSurface = PrimaryDark,
    outline = BorderLight,
)

@Composable
fun OpthiCareTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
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

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}