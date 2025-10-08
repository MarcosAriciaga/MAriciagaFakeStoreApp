package com.tepoz.fakestoreapp.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = PrimarySynth,
    onPrimary = OnPrimarySynth,
    surface = SurfaceDark,
    background = BackgroundDark,
    onSurface = OnSurfaceDark,
    onBackground = OnSurfaceDark,
    error = ErrorSynth,
    tertiary = TertiarySynth
)

private val LightColorScheme = lightColorScheme(
    primary = PrimarySynth,
    onPrimary = OnPrimarySynth,
    background = Color.White,
    surface = Color.White,
    onBackground = Color.Black,
    onSurface = Color.Black,
    error = ErrorSynth,
    tertiary = TertiarySynth
)

@Composable
fun FakeStoreAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Desactivamos dynamicColor para forzar nuestra identidad visual (requisito del reto).
    dynamicColor: Boolean = false, // <-- Cambiado a false para usar nuestra paleta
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
