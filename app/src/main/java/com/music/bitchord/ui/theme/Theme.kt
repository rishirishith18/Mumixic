package com.music.bitchord.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextGeometricTransform
import androidx.compose.ui.unit.sp
import com.music.bitchord.R

import androidx.compose.runtime.remember
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.music.bitchord.data.settings.AppFont
import com.music.bitchord.data.settings.AppSettings

// Apple Music's signature red. No longer the primary accent, but kept for the
// spots (Replay's rank badge) that want that specific red regardless of theme.
val AccentRed = Color(0xFFFA2D48)

private val DarkColors = darkColorScheme(
    primary = Color.White,
    onPrimary = Color.Black,
    secondary = ZunePinkDefault,
    onSecondary = Color.White,
    background = Color.Black,
    onBackground = Color.White,
    surface = Color(0xFF0A0A0A),
    onSurface = Color.White,
    surfaceVariant = Color(0xFF141414),
    onSurfaceVariant = Color(0xFF9E9E9E),
    outline = Color(0xFF282828),
)

private val LightColors = lightColorScheme(
    primary = Color.Black,
    onPrimary = Color.White,
    secondary = ZunePinkDefault,
    onSecondary = Color.White,
    background = Color.White,
    onBackground = Color.Black,
    surface = Color(0xFFF4F4F4),
    onSurface = Color.Black,
    surfaceVariant = Color(0xFFEBEBEB),
    onSurfaceVariant = Color(0xFF666666),
    outline = Color(0xFFD0D0D0),
)

/**
 * SF Pro Display, the face Apple Music itself is set in. Only the weights the
 * type scale actually asks for are bundled; Compose synthesises nothing, so a
 * missing weight would silently fall back to the nearest one shipped.
 */
val SFProDisplay = FontFamily(
    Font(R.font.sf_pro_display_regular, FontWeight.W400),
    Font(R.font.sf_pro_display_medium, FontWeight.W500),
    Font(R.font.sf_pro_display_semibold, FontWeight.W600),
    Font(R.font.sf_pro_display_bold, FontWeight.W700),
    Font(R.font.sf_pro_display_heavy, FontWeight.W800),
)

fun appFontFamily(font: AppFont): FontFamily = when (font) {
    AppFont.SF_PRO -> FontFamily.SansSerif
    AppFont.SYSTEM -> FontFamily.Default
    AppFont.SERIF -> FontFamily.Serif
    AppFont.MONOSPACE -> FontFamily.Monospace
    AppFont.SANS_SERIF -> FontFamily.SansSerif
    AppFont.CURSIVE -> FontFamily.Cursive
}

// Windows Phone / Lumia inspired clean Sans-Serif typography scale (all light/normal, no bold fonts).
private val BaseTypography = Typography(
    displayLarge = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Light, fontSize = 40.sp, letterSpacing = (-0.6).sp),
    displayMedium = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Light, fontSize = 32.sp, letterSpacing = (-0.5).sp),
    displaySmall = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Light, fontSize = 26.sp, letterSpacing = (-0.4).sp),
    headlineLarge = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Light, fontSize = 28.sp, letterSpacing = (-0.3).sp),
    headlineMedium = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Normal, fontSize = 22.sp, letterSpacing = (-0.2).sp),
    headlineSmall = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Normal, fontSize = 18.sp, letterSpacing = (-0.2).sp),
    titleLarge = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Normal, fontSize = 20.sp, letterSpacing = (-0.2).sp),
    titleMedium = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Normal, fontSize = 16.sp, letterSpacing = (-0.1).sp),
    titleSmall = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Light, fontSize = 14.sp),
    bodyLarge = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Normal, fontSize = 16.sp),
    bodyMedium = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Light, fontSize = 14.sp),
    bodySmall = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Light, fontSize = 12.sp),
    labelLarge = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Normal, fontSize = 14.sp),
    labelMedium = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Light, fontSize = 12.sp),
    labelSmall = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Light, fontSize = 11.sp),
)

/** Applies [family] and optional [bold] weights to every style in the scale. */
private fun Typography.withFamily(family: FontFamily, bold: Boolean) = Typography(
    displayLarge = displayLarge.copy(fontFamily = family, fontWeight = if (bold) FontWeight.Bold else displayLarge.fontWeight),
    displayMedium = displayMedium.copy(fontFamily = family, fontWeight = if (bold) FontWeight.Bold else displayMedium.fontWeight),
    displaySmall = displaySmall.copy(fontFamily = family, fontWeight = if (bold) FontWeight.Bold else displaySmall.fontWeight),
    headlineLarge = headlineLarge.copy(fontFamily = family, fontWeight = if (bold) FontWeight.Bold else headlineLarge.fontWeight),
    headlineMedium = headlineMedium.copy(fontFamily = family, fontWeight = if (bold) FontWeight.SemiBold else headlineMedium.fontWeight),
    headlineSmall = headlineSmall.copy(fontFamily = family, fontWeight = if (bold) FontWeight.SemiBold else headlineSmall.fontWeight),
    titleLarge = titleLarge.copy(fontFamily = family, fontWeight = if (bold) FontWeight.Bold else titleLarge.fontWeight),
    titleMedium = titleMedium.copy(fontFamily = family, fontWeight = if (bold) FontWeight.SemiBold else titleMedium.fontWeight),
    titleSmall = titleSmall.copy(fontFamily = family, fontWeight = if (bold) FontWeight.Medium else titleSmall.fontWeight),
    bodyLarge = bodyLarge.copy(fontFamily = family, fontWeight = if (bold) FontWeight.Medium else bodyLarge.fontWeight),
    bodyMedium = bodyMedium.copy(fontFamily = family, fontWeight = if (bold) FontWeight.Medium else bodyMedium.fontWeight),
    bodySmall = bodySmall.copy(fontFamily = family, fontWeight = if (bold) FontWeight.Medium else bodySmall.fontWeight),
    labelLarge = labelLarge.copy(fontFamily = family, fontWeight = if (bold) FontWeight.SemiBold else labelLarge.fontWeight),
    labelMedium = labelMedium.copy(fontFamily = family, fontWeight = if (bold) FontWeight.Medium else labelMedium.fontWeight),
    labelSmall = labelSmall.copy(fontFamily = family, fontWeight = if (bold) FontWeight.Medium else labelSmall.fontWeight),
)

@Composable
fun BitChordTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    font: AppFont = AppSettings.appFont.collectAsStateWithLifecycle().value,
    bold: Boolean = AppSettings.boldTypography.collectAsStateWithLifecycle().value,
    accentArgb: Long = AppSettings.metroAccentArgb.collectAsStateWithLifecycle().value,
    content: @Composable () -> Unit,
) {
    metroAccentState.value = Color(accentArgb)
    val accent = Color(accentArgb)
    val typography = remember(font, bold) {
        BaseTypography.withFamily(appFontFamily(font), bold)
    }
    MaterialTheme(
        colorScheme = (if (darkTheme) DarkColors else LightColors).copy(secondary = accent),
        typography = typography,
        content = content,
    )
}

/**
 * Draws the status and navigation bar glyphs dark or light.
 *
 * `enableEdgeToEdge()` decides this from the *system* dark-mode setting, which
 * is the wrong input the moment the in-app theme disagrees with it: Light theme
 * on a phone in dark mode left white icons on a white bar, invisible. The bars
 * have to follow the content the app is actually painting. The player supplies
 * its own stable light-icon value and paints contrast behind it; every other
 * surface follows the theme. Hence a parameter rather than reading it here.
 */
@Composable
fun SystemBarIcons(dark: Boolean) {
    val view = LocalView.current
    if (view.isInEditMode) return
    val window = findWindow(view) ?: return
    SideEffect {
        WindowCompat.getInsetsController(window, view).apply {
            isAppearanceLightStatusBars = dark
            isAppearanceLightNavigationBars = dark
        }
    }
}

