package com.rakazo.app.ui.theme

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ---------------------------------------------------------------- palette
// Layered surfaces rather than flat panels: each step is a little lighter and a
// little cooler than the one under it, so depth reads without a hard border.
val Page = Color(0xFF07070A)
val Main = Color(0xFF0D0E12)
val Surface = Color(0xFF13151B)
val Elevated = Color(0xFF1A1D25)
val ElevatedHigh = Color(0xFF22262F)
val Border = Color(0xFF1F232C)
val BorderStrong = Color(0xFF2C313D)
val TextPrimary = Color(0xFFF2F3F7)
val TextSecondary = Color(0xFFB7BDCA)
val TextMuted = Color(0xFF7B8291)
val Cream = Color(0xFFF3F3F1)
val CreamText = Color(0xFF14151A)
val FocusBlue = Color(0xFF6E8BFF)
val AccentSoft = Color(0xFF9AA8FF)
val UnreadPurple = Color(0xFFA97EFE)
val Success = Color(0xFF4ECB71)
val Attention = Color(0xFFFF9F45)
val Danger = Color(0xFFFF5C6C)

/** The single accent, used sparingly: focus, selection, send. */
val Accent = FocusBlue

/** Ambient light behind floating surfaces; never a flat black. */
val BackdropTop = Color(0xFF0A0B10)
val BackdropBottom = Color(0xFF05060A)
val GlowPrimary = Color(0x336E8BFF)
val GlowSecondary = Color(0x26A97EFE)

// ---------------------------------------------------------------- type
private val Sans = FontFamily.SansSerif

private val RakazoTypography = Typography(
    displaySmall = TextStyle(
        fontFamily = Sans,
        fontWeight = FontWeight.Bold,
        fontSize = 34.sp,
        lineHeight = 40.sp,
        letterSpacing = (-0.6).sp,
    ),
    headlineMedium = TextStyle(
        fontFamily = Sans,
        fontWeight = FontWeight.Bold,
        fontSize = 28.sp,
        lineHeight = 34.sp,
        letterSpacing = (-0.4).sp,
    ),
    titleLarge = TextStyle(
        fontFamily = Sans,
        fontWeight = FontWeight.SemiBold,
        fontSize = 21.sp,
        lineHeight = 27.sp,
        letterSpacing = (-0.2).sp,
    ),
    titleMedium = TextStyle(
        fontFamily = Sans,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 22.sp,
        letterSpacing = (-0.1).sp,
    ),
    bodyLarge = TextStyle(
        fontFamily = Sans,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        // Comfortable reading in the chat: generous leading, slightly loose tracking.
        lineHeight = 26.sp,
        letterSpacing = 0.1.sp,
    ),
    bodyMedium = TextStyle(
        fontFamily = Sans,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 21.sp,
        letterSpacing = 0.1.sp,
    ),
    bodySmall = TextStyle(
        fontFamily = Sans,
        fontWeight = FontWeight.Normal,
        fontSize = 13.sp,
        lineHeight = 18.sp,
    ),
    labelLarge = TextStyle(
        fontFamily = Sans,
        fontWeight = FontWeight.Medium,
        fontSize = 13.sp,
        lineHeight = 18.sp,
        letterSpacing = 0.2.sp,
    ),
    labelMedium = TextStyle(
        fontFamily = Sans,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.4.sp,
    ),
    labelSmall = TextStyle(
        fontFamily = Sans,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 14.sp,
        letterSpacing = 0.6.sp,
    ),
)

// ---------------------------------------------------------------- shape
val CardShape = RoundedCornerShape(26.dp)
val SheetShape = RoundedCornerShape(topStart = 30.dp, topEnd = 30.dp)
val PillShape = RoundedCornerShape(percent = 50)
val FieldShape = RoundedCornerShape(22.dp)
val BubbleShape = RoundedCornerShape(24.dp)
val BubbleTailShape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp, bottomStart = 24.dp, bottomEnd = 8.dp)
val BubbleTailLeftShape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp, bottomStart = 8.dp, bottomEnd = 24.dp)

private val RakazoShapes = Shapes(
    extraSmall = RoundedCornerShape(12.dp),
    small = RoundedCornerShape(16.dp),
    medium = RoundedCornerShape(20.dp),
    large = CardShape,
    extraLarge = RoundedCornerShape(32.dp),
)

private val RakazoColors = darkColorScheme(
    primary = Accent,
    onPrimary = Color.White,
    primaryContainer = Color(0xFF28304F),
    onPrimaryContainer = AccentSoft,
    secondary = UnreadPurple,
    onSecondary = Color.White,
    background = Page,
    onBackground = TextPrimary,
    surface = Surface,
    onSurface = TextPrimary,
    surfaceVariant = Elevated,
    onSurfaceVariant = TextSecondary,
    surfaceContainer = Main,
    surfaceContainerHigh = Elevated,
    surfaceContainerHighest = ElevatedHigh,
    outline = BorderStrong,
    outlineVariant = Border,
    error = Danger,
)

// ---------------------------------------------------------------- motion
/** Press and settle: quick, slightly under-damped so it feels physical. */
fun <T> springy() = spring<T>(dampingRatio = 0.72f, stiffness = Spring.StiffnessMediumLow)

/** Entrances and content swaps. */
fun <T> eased(durationMillis: Int = 240) = tween<T>(durationMillis, easing = FastOutSlowInEasing)

// ---------------------------------------------------------------- depth
/**
 * A soft, wide shadow. Compose's default elevation shadow is tight and dark; this
 * spreads it and tints it so cards read as floating above the backdrop.
 */
fun Modifier.softShadow(
    elevation: androidx.compose.ui.unit.Dp = 18.dp,
    shape: Shape = CardShape,
    ambient: Color = Color.Black.copy(alpha = 0.45f),
    spot: Color = Color.Black.copy(alpha = 0.55f),
): Modifier = shadow(elevation = elevation, shape = shape, clip = false, ambientColor = ambient, spotColor = spot)

/** Scales down slightly while pressed and springs back, for anything tappable. */
@Composable
fun Modifier.pressScale(
    interactionSource: MutableInteractionSource,
    pressedScale: Float = 0.97f,
): Modifier {
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by androidx.compose.animation.core.animateFloatAsState(
        targetValue = if (pressed) pressedScale else 1f,
        animationSpec = springy(),
        label = "press",
    )
    return this.scale(scale)
}

/**
 * The floating-surface treatment: a translucent layer over the backdrop with a hairline
 * top light and a wide shadow. This is the haze-style scrim (no real backdrop blur) so it
 * stays cheap on every device and needs no experimental effect.
 */
@Composable
fun glassSurface(
    shape: Shape = CardShape,
    tint: Color = Elevated.copy(alpha = 0.82f),
    elevation: androidx.compose.ui.unit.Dp = 20.dp,
): Pair<Color, Modifier> {
    val border = BorderStroke(1.dp, Color.White.copy(alpha = 0.06f))
    val modifier = Modifier
        .softShadow(elevation = elevation, shape = shape)
        .clip(shape)
        .background(tint)
        .border(border, shape)
    return tint to modifier
}

/**
 * The backdrop: a deep vertical gradient with two soft light pools, so the page is never
 * a flat black behind the floating surfaces.
 */
@Composable
fun GradientBackdrop(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit,
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(BackdropTop, BackdropBottom)))
            .background(
                Brush.radialGradient(
                    colors = listOf(GlowPrimary, Color.Transparent),
                    center = Offset(0.18f * 1080f, 0.05f * 1920f),
                    radius = 900f,
                ),
            )
            .background(
                Brush.radialGradient(
                    colors = listOf(GlowSecondary, Color.Transparent),
                    center = Offset(0.92f * 1080f, 0.62f * 1920f),
                    radius = 760f,
                ),
            ),
        content = content,
    )
}

@Composable
fun RakazoTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = RakazoColors,
        typography = RakazoTypography,
        shapes = RakazoShapes,
        content = content,
    )
}
