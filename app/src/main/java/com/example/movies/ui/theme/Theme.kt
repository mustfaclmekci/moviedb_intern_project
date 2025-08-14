package com.example.movies.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.googlefonts.Font
import androidx.compose.ui.text.googlefonts.GoogleFont
import androidx.compose.ui.text.googlefonts.GoogleFont.Provider
import androidx.compose.ui.unit.sp

// --- Renk şemalarını doğrudan Color(...) ile veriyoruz ki başka dosyadaki sabitlerle çakışma olmasın.
private val LightColors = lightColorScheme(
    primary = Color(0xFF4F46E5),        // Indigo
    onPrimary = Color.White,
    secondary = Color(0xFFEC4899),      // Pink
    onSecondary = Color.White,
    background = Color.White,
    onBackground = Color(0xFF0F172A),   // Slate900
    surface = Color.White,
    onSurface = Color(0xFF0F172A)       // Slate900
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF4F46E5),        // Indigo
    secondary = Color(0xFFEC4899),      // Pink
    background = Color(0xFF0F172A),     // Slate900
    onBackground = Color.White,
    surface = Color(0xFF1E293B),        // Slate800
    onSurface = Color.White
)

// --- Google Fonts (Downloadable Fonts). Sertifikalar için: res/values/fonts_certs.xml içinde
//     com_google_android_gms_fonts_certs dizisi olmalı (AS sihirbazı ekliyor).
private val provider = Provider(
    providerAuthority = "com.google.android.gms.fonts",
    providerPackage = "com.google.android.gms",
    certificates = com.example.movies.R.array.com_google_android_gms_fonts_certs
)
private val plusJakarta = GoogleFont("Plus Jakarta Sans")
private val PlusJakarta = FontFamily(
    Font(plusJakarta, provider, FontWeight.Medium),
    Font(plusJakarta, provider, FontWeight.SemiBold),
    Font(plusJakarta, provider, FontWeight.Bold)
)

private val AppTypography = Typography(
    headlineSmall = TextStyle(
        fontFamily = PlusJakarta,
        fontWeight = FontWeight.SemiBold,
        fontSize = 22.sp,
        lineHeight = 28.sp
    ),
    titleMedium = TextStyle(
        fontFamily = PlusJakarta,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp
    ),
    titleSmall = TextStyle(
        fontFamily = PlusJakarta,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = PlusJakarta,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),
    bodySmall = TextStyle(
        fontFamily = PlusJakarta,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp
    )
)

@Composable
fun MoviesTheme(
    useDarkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (useDarkTheme) DarkColors else LightColors,
        typography = AppTypography,
        content = content
    )
}
