package com.example.child.ui.theme

import android.app.Activity
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import com.example.child.R

val SagePrimary = Color(0xFF2E5A49)
val SagePrimaryContainer = Color(0xFFD9E9E0)
val SageOnPrimaryContainer = Color(0xFF143024)
val AlabasterBg = Color(0xFFF7F8F5)
val PineInk = Color(0xFF1B241F)
val SurfaceLow = Color(0xFFF1F3EE)
val MutedMoss = Color(0xFF54635B)
val StoneBorder = Color(0xFFDCE2DA)
val OchreAccent = Color(0xFF9E6B2E)
val OchreContainer = Color(0xFFF6EBD8)
val TerracottaError = Color(0xFFA8463B)
val TerracottaContainer = Color(0xFFF8E5E2)
val OnlineGreen = Color(0xFF2E7D5B)

private val ChildColorScheme = lightColorScheme(
    primary = SagePrimary,
    onPrimary = Color(0xFFFBFDFB),
    primaryContainer = SagePrimaryContainer,
    onPrimaryContainer = SageOnPrimaryContainer,
    secondary = Color(0xFF5C7568),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFE5ECE7),
    onSecondaryContainer = Color(0xFF21332A),
    tertiary = OchreAccent,
    onTertiary = Color.White,
    tertiaryContainer = OchreContainer,
    onTertiaryContainer = Color(0xFF3B2407),
    error = TerracottaError,
    onError = Color.White,
    errorContainer = TerracottaContainer,
    onErrorContainer = Color(0xFF421511),
    background = AlabasterBg,
    onBackground = PineInk,
    surface = Color.White,
    onSurface = PineInk,
    surfaceVariant = SurfaceLow,
    onSurfaceVariant = MutedMoss,
    outline = Color(0xFF839188),
    outlineVariant = StoneBorder,
)

private val DisplayFont = FontFamily(
    Font(R.font.plus_jakarta_sans, FontWeight.Normal),
    Font(R.font.plus_jakarta_sans, FontWeight.SemiBold),
    Font(R.font.plus_jakarta_sans, FontWeight.Bold),
)

private val BodyFont = FontFamily(
    Font(R.font.dm_sans, FontWeight.Normal),
    Font(R.font.dm_sans, FontWeight.Medium),
    Font(R.font.dm_sans, FontWeight.SemiBold),
)

private val ChildTypography = Typography(
    headlineLarge = TextStyle(fontFamily = DisplayFont, fontWeight = FontWeight.Bold, fontSize = 26.sp, lineHeight = 32.sp),
    headlineMedium = TextStyle(fontFamily = DisplayFont, fontWeight = FontWeight.SemiBold, fontSize = 22.sp, lineHeight = 28.sp),
    titleLarge = TextStyle(fontFamily = DisplayFont, fontWeight = FontWeight.SemiBold, fontSize = 18.sp, lineHeight = 24.sp),
    titleMedium = TextStyle(fontFamily = BodyFont, fontWeight = FontWeight.SemiBold, fontSize = 16.sp, lineHeight = 22.sp),
    titleSmall = TextStyle(fontFamily = BodyFont, fontWeight = FontWeight.Medium, fontSize = 14.sp, lineHeight = 20.sp),
    bodyLarge = TextStyle(fontFamily = BodyFont, fontWeight = FontWeight.Normal, fontSize = 15.sp, lineHeight = 22.sp),
    bodyMedium = TextStyle(fontFamily = BodyFont, fontWeight = FontWeight.Normal, fontSize = 14.sp, lineHeight = 20.sp),
    bodySmall = TextStyle(fontFamily = BodyFont, fontWeight = FontWeight.Normal, fontSize = 12.sp, lineHeight = 16.sp),
    labelLarge = TextStyle(fontFamily = BodyFont, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, lineHeight = 20.sp),
    labelMedium = TextStyle(fontFamily = BodyFont, fontWeight = FontWeight.Medium, fontSize = 12.sp, lineHeight = 16.sp),
)

val TabularStyle = TextStyle(fontFamily = DisplayFont, fontWeight = FontWeight.Bold, fontFeatureSettings = "tnum")

private val ChildShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
)

@Composable
fun NirapodChildTheme(content: @Composable () -> Unit) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window ?: return@SideEffect
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = true
                isAppearanceLightNavigationBars = true
            }
        }
    }
    MaterialTheme(
        colorScheme = ChildColorScheme,
        typography = ChildTypography,
        shapes = ChildShapes,
        content = content,
    )
}
