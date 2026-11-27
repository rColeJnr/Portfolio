package com.rcolejnr.portfolio.core.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

var isDarkMode by mutableStateOf<Boolean?>(null)

/** Brand colours shared with the CV: deep navy with an orange accent. */
object BrandColors {
    val Navy = Color(0xFF1C2B45)
    val NavyDeep = Color(0xFF111B2E)
    val Orange = Color(0xFFE8833A)
}

// Light: navy primary, darker orange secondary (readable as text on light backgrounds)
private val LightColors = lightColorScheme(
    primary = Color(0xFF1E3A5F),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFD6E3F7),
    onPrimaryContainer = Color(0xFF0B1D33),
    secondary = Color(0xFFB4560F),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFFFE3CF),
    onSecondaryContainer = Color(0xFF4A2006),
    tertiary = Color(0xFF26745A),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFCDEFE1),
    onTertiaryContainer = Color(0xFF0B3325),
    background = Color(0xFFF7F8FB),
    onBackground = Color(0xFF141A22),
    surface = Color(0xFFF7F8FB),
    onSurface = Color(0xFF141A22),
    surfaceVariant = Color(0xFFE3E7EE),
    onSurfaceVariant = Color(0xFF4A5361),
    outline = Color(0xFF737C89),
    outlineVariant = Color(0xFFC9CED7),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFF1F3F7),
    surfaceContainer = Color(0xFFEBEEF3),
    surfaceContainerHigh = Color(0xFFE5E9EF),
    surfaceContainerHighest = Color(0xFFDEE2E9),
)

// Dark: light-blue primary and soft orange on a navy-black background
private val DarkColors = darkColorScheme(
    primary = Color(0xFF9CC2F0),
    onPrimary = Color(0xFF0B2440),
    primaryContainer = Color(0xFF23405F),
    onPrimaryContainer = Color(0xFFD6E3F7),
    secondary = Color(0xFFF4A261),
    onSecondary = Color(0xFF4A2006),
    secondaryContainer = Color(0xFF6B3410),
    onSecondaryContainer = Color(0xFFFFE3CF),
    tertiary = Color(0xFF7FD3B0),
    onTertiary = Color(0xFF0B3325),
    tertiaryContainer = Color(0xFF1E4D3C),
    onTertiaryContainer = Color(0xFFCDEFE1),
    background = Color(0xFF0F1520),
    onBackground = Color(0xFFE3E8EF),
    surface = Color(0xFF0F1520),
    onSurface = Color(0xFFE3E8EF),
    surfaceVariant = Color(0xFF2A3340),
    onSurfaceVariant = Color(0xFFB5BDC9),
    outline = Color(0xFF8A93A0),
    outlineVariant = Color(0xFF3A4452),
    surfaceContainerLowest = Color(0xFF0A0F17),
    surfaceContainerLow = Color(0xFF151C28),
    surfaceContainer = Color(0xFF1A2230),
    surfaceContainerHigh = Color(0xFF212A39),
    surfaceContainerHighest = Color(0xFF2A3443),
)

private val PortfolioTypography = Typography().run {
    copy(
        displayMedium = displayMedium.copy(fontWeight = FontWeight.ExtraBold, letterSpacing = (-0.5).sp),
        displaySmall = displaySmall.copy(fontWeight = FontWeight.Bold, letterSpacing = (-0.25).sp),
        headlineMedium = headlineMedium.copy(fontWeight = FontWeight.SemiBold),
        titleLarge = titleLarge.copy(fontWeight = FontWeight.SemiBold),
        labelSmall = labelSmall.copy(fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp),
        bodyLarge = bodyLarge.copy(lineHeight = 26.sp),
        bodyMedium = bodyMedium.copy(lineHeight = 22.sp),
    )
}

@Composable
fun PortfolioTheme(
    windowSize: WindowSize,
    content: @Composable () -> Unit
) {
    val darkTheme = isDarkMode ?: isSystemInDarkTheme()

    CompositionLocalProvider(
        LocalSpacing provides Spacing(),
        LocalDpSize provides DpSize(),
        LocalFontSize provides getWindowBasedFont(windowSize)
    ) {
        MaterialTheme(
            colorScheme = if (darkTheme) DarkColors else LightColors,
            typography = PortfolioTypography,
            content = content,
        )
    }
}
