package com.music.bitchord.ui.theme

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.foundation.border
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.util.lerp
import kotlinx.coroutines.launch
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material3.Icon
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

/** Signature Zune & Windows Phone Metro accent colors. */
val ZuneOrange = Color(0xFFF17A22)
val ZuneCoral = Color(0xFFEF5852)
val ZunePinkDefault = Color(0xFFEA3B8D)
val ZuneMagenta = Color(0xFFD81B60)

/** Global reactive Metro accent state so picking a swatch updates the whole UI live. */
val metroAccentState = mutableStateOf(ZunePinkDefault)

/** Current active Metro accent color (defaults to signature Zune Pink). */
val ZunePink: Color
    @Composable
    @ReadOnlyComposable
    get() = metroAccentState.value

/** Horizontal Zune hub title gradient brush ending in the active Metro accent. */
val ZuneGradientBrush: Brush
    @Composable
    @ReadOnlyComposable
    get() = Brush.horizontalGradient(
        colors = listOf(ZuneOrange, ZuneCoral, metroAccentState.value),
    )

data class MetroAccentOption(val name: String, val argb: Long)

/** Full 20-color Windows Phone Metro Personalise Accent palette (all unlocked). */
val MetroAccentPalette: List<MetroAccentOption> = listOf(
    MetroAccentOption("cobalt", 0xFF0050EF),
    MetroAccentOption("lime", 0xFFA4C400),
    MetroAccentOption("green", 0xFF60A917),
    MetroAccentOption("emerald", 0xFF008A00),
    MetroAccentOption("teal", 0xFF00ABA9),
    MetroAccentOption("cyan", 0xFF1BA1E2),
    MetroAccentOption("indigo", 0xFF6A00FF),
    MetroAccentOption("violet", 0xFFAA00FF),
    MetroAccentOption("zune pink", 0xFFEA3B8D),
    MetroAccentOption("crimson", 0xFFA20025),
    MetroAccentOption("red", 0xFFE51400),
    MetroAccentOption("orange", 0xFFFA6800),
    MetroAccentOption("amber", 0xFFF0A30A),
    MetroAccentOption("yellow", 0xFFE3C800),
    MetroAccentOption("brown", 0xFF825A2C),
    MetroAccentOption("olive", 0xFF6D8764),
    MetroAccentOption("steel", 0xFF647687),
    MetroAccentOption("mauve", 0xFF76608A),
    MetroAccentOption("pink", 0xFFF472D0),
    MetroAccentOption("taupe", 0xFF87794E),
)

/** Reusable Windows Phone 5x4 Accent Colour swatch selector grid. */
@Composable
fun MetroAccentGrid(
    selectedArgb: Long,
    onSelect: (Long) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        MetroAccentPalette.chunked(5).forEach { rowColors ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                rowColors.forEach { option ->
                    val chosen = option.argb == selectedArgb
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .metroTilt(maxAngle = 5f)
                            .background(Color(option.argb), RectangleShape)
                            .then(
                                if (chosen) {
                                    Modifier.border(2.5.dp, Color.White, RectangleShape)
                                } else {
                                    Modifier.border(0.5.dp, Color.White.copy(alpha = 0.12f), RectangleShape)
                                },
                            )
                            .clickable { onSelect(option.argb) },
                        contentAlignment = Alignment.Center,
                    ) {
                        if (chosen) {
                            Icon(
                                imageVector = Icons.Rounded.Check,
                                contentDescription = option.name,
                                tint = Color.White,
                                modifier = Modifier.size(22.dp),
                            )
                        }
                    }
                }
            }
        }
    }
}

/** Sharp Metro tile shape (0.dp corners). */
val MetroShape = RectangleShape

/** Exponential deceleration curve used by Windows Phone / Zune transitions. */
val MetroExpoOut = CubicBezierEasing(0.10f, 0.90f, 0.20f, 1.0f)
val MetroExpoIn = CubicBezierEasing(0.70f, 0.0f, 0.90f, 0.30f)

/** Allows disabling Metro motion globally when "Reduce animations" is active. */
val LocalMetroReduceMotion = compositionLocalOf { false }

/**
 * Windows Phone / Zune 3D press-tilt modifier.
 *
 * Observes pointer down/up without consuming events, so clickable and scrollable
 * ancestors/children continue working normally. Tilts toward the touch point
 * and springs cleanly back to flat on release.
 */
fun Modifier.metroTilt(
    enabled: Boolean = true,
    maxAngle: Float = 4.2f,
    pressScale: Float = 0.972f,
): Modifier = composed {
    val reduceMotion = LocalMetroReduceMotion.current
    if (!enabled || reduceMotion) return@composed this

    val scope = rememberCoroutineScope()
    val tilt = remember { Animatable(0f) }
    var normX by remember { mutableFloatStateOf(0f) }
    var normY by remember { mutableFloatStateOf(0f) }
    var size by remember { mutableStateOf(IntSize.Zero) }

    val tiltSpec = remember {
        spring<Float>(
            dampingRatio = 0.78f,
            stiffness = Spring.StiffnessHigh,
        )
    }

    val density = LocalDensity.current.density

    this
        .onSizeChanged { size = it }
        .pointerInput(Unit) {
            awaitEachGesture {
                val down = awaitFirstDown(requireUnconsumed = false, pass = PointerEventPass.Initial)
                val w = size.width.coerceAtLeast(1).toFloat()
                val h = size.height.coerceAtLeast(1).toFloat()
                normX = ((down.position.x / w) * 2f - 1f).coerceIn(-1f, 1f)
                normY = ((down.position.y / h) * 2f - 1f).coerceIn(-1f, 1f)
                scope.launch { tilt.animateTo(1f, tiltSpec) }
                try {
                    while (true) {
                        val event = awaitPointerEvent(PointerEventPass.Initial)
                        val pointer = event.changes.firstOrNull { it.id == down.id }
                        if (pointer == null || !pointer.pressed) break
                    }
                } finally {
                    scope.launch { tilt.animateTo(0f, tiltSpec) }
                }
            }
        }
        .graphicsLayer {
            val p = tilt.value
            val s = lerp(1f, pressScale, p)
            scaleX = s
            scaleY = s
            rotationX = -normY * maxAngle * p
            rotationY = normX * maxAngle * p
            cameraDistance = 12f * density
        }
}

/**
 * Staggered Metro Turnstile entrance animation for rows, tiles, and menu items.
 * Swings gently into place around the left edge with exponential deceleration.
 */
fun Modifier.metroTurnstileEnter(
    index: Int,
    triggerKey: Any? = Unit,
    enabled: Boolean = true,
): Modifier = composed {
    val reduceMotion = LocalMetroReduceMotion.current
    if (!enabled || reduceMotion) return@composed this

    val progress = remember(triggerKey) { Animatable(0f) }
    val density = LocalDensity.current

    LaunchedEffect(triggerKey) {
        val delayMs = (index.coerceIn(0, 5) * 16L)
        if (delayMs > 0L) delay(delayMs)
        progress.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 220, easing = MetroExpoOut),
        )
    }

    val slidePx = with(density) { 16.dp.toPx() }
    this.graphicsLayer {
        val p = progress.value
        alpha = p
        rotationY = (1f - p) * 22f
        translationX = (1f - p) * slidePx
        transformOrigin = TransformOrigin(0f, 0.5f)
        cameraDistance = 14f * density.density
    }
}

/** Rank of a title's Zune Jump bucket (`#` = 0, `A`..`Z` = 1..26, `~` = 27) for contiguous alphabetical sorting. */
fun zuneJumpSortRank(title: String): Int {
    val bucket = zuneJumpBucket(title)
    return when (bucket) {
        '#' -> 0
        in 'A'..'Z' -> 1 + (bucket - 'A')
        else -> 27
    }
}

/** Exact 28-slot Zune / Windows Phone Jump List alphabet grid. */
val ZUNE_JUMP_LETTERS: List<Char> = listOf(
    '#', 'A', 'B', 'C',
    'D', 'E', 'F', 'G',
    'H', 'I', 'J', 'K',
    'L', 'M', 'N', 'O',
    'P', 'Q', 'R', 'S',
    'T', 'U', 'V', 'W',
    'X', 'Y', 'Z', '~',
)

/** Maps an item title to its Zune Jump List bucket (`#`, `A`..`Z`, or `~`). */
fun zuneJumpBucket(title: String): Char {
    val first = title.trimStart().firstOrNull() ?: return '~'
    val upper = first.uppercaseChar()
    return when {
        upper in 'A'..'Z' -> upper
        first.isDigit() || first in "#@&*+-_0123456789" -> '#'
        else -> '~'
    }
}

/**
 * Authentic Zune / Windows Phone Jump List Alphabet Picker overlay.
 *
 * Mirrors the 4x7 grid from Zune HD / Windows Phone Music Hub:
 * populated buckets glow crisp white and respond with Metro tilt;
 * empty buckets dim quietly into the dark scrim.
 */
@Composable
fun ZuneJumpListOverlay(
    visible: Boolean,
    availableLetters: Set<Char>,
    onSelectLetter: (Char) -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
    hintText: String = "tap a letter to jump",
) {
    val reduceMotion = LocalMetroReduceMotion.current

    AnimatedVisibility(
        visible = visible,
        enter = if (reduceMotion) fadeIn(tween(1)) else fadeIn(tween(180, easing = MetroExpoOut)) +
            scaleIn(initialScale = 0.94f, animationSpec = tween(200, easing = MetroExpoOut)),
        exit = if (reduceMotion) fadeOut(tween(1)) else fadeOut(tween(130, easing = MetroExpoIn)) +
            scaleOut(targetScale = 0.95f, animationSpec = tween(130, easing = MetroExpoIn)),
        modifier = modifier,
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.90f))
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = onDismiss,
                ),
            contentAlignment = Alignment.Center,
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 340.dp)
                    .fillMaxWidth()
                    .padding(horizontal = 28.dp)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = {},
                    ),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = hintText.lowercase(),
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Light,
                        fontSize = 18.sp,
                        letterSpacing = (-0.2).sp,
                    ),
                    color = Color.White.copy(alpha = 0.45f),
                    textAlign = TextAlign.Center,
                )
                Spacer(Modifier.height(10.dp))
                HorizontalDivider(
                    thickness = 0.5.dp,
                    color = Color.White.copy(alpha = 0.18f),
                )
                Spacer(Modifier.height(16.dp))

                val rows = remember { ZUNE_JUMP_LETTERS.chunked(4) }
                rows.forEach { rowLetters ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                    ) {
                        rowLetters.forEach { letter ->
                            val active = letter in availableLetters
                            Box(
                                modifier = Modifier
                                    .size(64.dp)
                                    .metroTilt(enabled = active)
                                    .clickable(
                                        enabled = active,
                                        interactionSource = remember { MutableInteractionSource() },
                                        indication = null,
                                    ) {
                                        onSelectLetter(letter)
                                    },
                                contentAlignment = Alignment.Center,
                            ) {
                                Text(
                                    text = letter.toString(),
                                    style = MaterialTheme.typography.headlineLarge.copy(
                                        fontSize = 32.sp,
                                        fontWeight = FontWeight.Light,
                                    ),
                                    color = if (active) Color.White else Color.White.copy(alpha = 0.16f),
                                    textAlign = TextAlign.Center,
                                )
                            }
                        }
                    }
                    Spacer(Modifier.height(6.dp))
                }
            }
        }
    }
}
