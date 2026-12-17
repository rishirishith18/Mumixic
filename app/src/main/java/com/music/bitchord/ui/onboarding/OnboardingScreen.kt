package com.music.bitchord.ui.onboarding

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.isImeVisible
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.music.bitchord.R
import com.music.bitchord.data.settings.AppSettings
import com.music.bitchord.sharedui.resources.Res
import com.music.bitchord.sharedui.resources.ic_google_g
import com.music.bitchord.sharedui.resources.ic_logo
import com.music.bitchord.ui.theme.MetroAccentGrid
import com.music.bitchord.ui.theme.LocalMetroAnimationScale
import com.music.bitchord.ui.theme.MetroExpoOut
import com.music.bitchord.ui.theme.metroDuration
import com.music.bitchord.ui.theme.ZunePink
import com.music.bitchord.ui.theme.metroTilt
import kotlinx.coroutines.delay
import org.jetbrains.compose.resources.painterResource

/**
 * Authentic Zune / Windows Phone 7 Metro Onboarding flow:
 * 1. Welcome ("welcome / back / to the / music.") over a live dimmed album-art mosaic wall
 * 2. Name & Personalise ("Accent colour" 5x4 Metro palette picker)
 * 3. Connect YouTube Music ("sign in with google" or "skip for now")
 */
@Composable
fun OnboardingScreen(
    signedIn: Boolean,
    initialName: String,
    /** Saves the party name. Called on Next, before the connect page. */
    onNameChosen: (String) -> Unit,
    /** Opens Google sign-in. Caller finishes onboarding once signed in. */
    onSignIn: () -> Unit,
    onFinish: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var page by rememberSaveable { mutableIntStateOf(PAGE_WELCOME) }
    var name by rememberSaveable { mutableStateOf(initialName) }
    val focusManager = LocalFocusManager.current

    BackHandler(enabled = page > PAGE_WELCOME) {
        page = (page - 1).coerceAtLeast(PAGE_WELCOME)
    }

    LaunchedEffect(signedIn, page) {
        if (signedIn && page == PAGE_CONNECT) onFinish()
    }

    Box(
        modifier
            .fillMaxSize()
            .background(Color.Black)
            .pointerInput(Unit) { detectTapGestures { focusManager.clearFocus() } },
    ) {
        // Full-screen animated album cover tile mosaic dimmed behind OLED scrim
        OnboardingAlbumWallBackdrop(Modifier.fillMaxSize())

        val animScale = LocalMetroAnimationScale.current
        AnimatedContent(
            targetState = page,
            transitionSpec = {
                val forward = targetState >= initialState
                val slide = tween<IntOffset>(durationMillis = metroDuration(420, animScale), easing = MetroExpoOut)
                (slideInHorizontally(slide) { if (forward) it / 3 else -it / 3 } +
                    fadeIn(tween(metroDuration(320, animScale), metroDuration(60, animScale))))
                    .togetherWith(
                        slideOutHorizontally(slide) { if (forward) -it / 3 else it / 3 } +
                            fadeOut(tween(metroDuration(220, animScale))),
                    )
            },
            label = "metroOnboardingPage",
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding()
                .imePadding(),
        ) { shown ->
            OnboardingPage {
                when (shown) {
                    PAGE_WELCOME -> WelcomePage(
                        onStart = { page = PAGE_NAME },
                    )
                    PAGE_NAME -> NameAndAccentPage(
                        name = name,
                        onNameChange = { name = it.take(NAME_LIMIT) },
                        onBack = { page = PAGE_WELCOME },
                        onNext = next@{
                            val chosen = name.trim()
                            if (chosen.isEmpty()) return@next
                            focusManager.clearFocus()
                            onNameChosen(chosen)
                            if (signedIn) onFinish() else page = PAGE_CONNECT
                        },
                    )
                    else -> ConnectPage(
                        onBack = { page = PAGE_NAME },
                        onSignIn = onSignIn,
                        onSkip = onFinish,
                    )
                }
            }
        }
    }
}

@Composable
private fun OnboardingPage(content: @Composable ColumnScope.() -> Unit) {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            Modifier
                .fillMaxSize()
                .widthIn(max = 540.dp)
                .padding(horizontal = 18.dp, vertical = 14.dp),
            content = content,
        )
    }
}

/**
 * Step 1: Giant bleeding Zune typography ("welcome / back / to the / music.")
 * + bottom-left Mumixic logo mark aligned directly opposite bottom-right `( -> ) start`.
 */
@Composable
private fun ColumnScope.WelcomePage(onStart: () -> Unit) {
    val accent = ZunePink
    Spacer(Modifier.height(10.dp))

    BoxWithConstraints(Modifier.fillMaxWidth().clipToBounds()) {
        val compact = maxWidth < 360.dp
        val displaySize = if (compact) 88.sp else 116.sp
        val lineHeight = if (compact) 74.sp else 96.sp
        Column(Modifier.fillMaxWidth()) {
            DisplayHeroWord("welcome", Color.White, displaySize, lineHeight)
            DisplayHeroWord("back", accent, displaySize, lineHeight)
            DisplayHeroWord("to the", Color.White, displaySize, lineHeight)
            DisplayHeroWord("music.", Color.White, displaySize, lineHeight)
        }
    }

    Spacer(Modifier.weight(1f))

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 6.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Image(
            painter = painterResource(Res.drawable.ic_logo),
            contentDescription = "mumixic",
            modifier = Modifier.size(48.dp),
        )
        CircleStepButton(
            label = "start",
            onClick = onStart,
        )
    }
}

@Composable
private fun DisplayHeroWord(
    text: String,
    color: Color,
    fontSize: androidx.compose.ui.unit.TextUnit,
    lineHeight: androidx.compose.ui.unit.TextUnit,
) {
    Text(
        text = text,
        style = TextStyle(
            fontFamily = FontFamily.SansSerif,
            fontSize = fontSize,
            lineHeight = lineHeight,
            fontWeight = FontWeight.Thin,
            letterSpacing = (-4.5).sp,
        ),
        color = color,
        maxLines = 1,
        softWrap = false,
        overflow = TextOverflow.Clip,
    )
}

/**
 * Step 2: Listener name input + live 5x4 Windows Phone Metro Accent Colour selector.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ColumnScope.NameAndAccentPage(
    name: String,
    onNameChange: (String) -> Unit,
    onBack: () -> Unit,
    onNext: () -> Unit,
) {
    val keyboardUp = WindowInsets.isImeVisible
    val selectedAccent by AppSettings.metroAccentArgb.collectAsStateWithLifecycle()

    BackGlyphButton(onClick = onBack)
    Spacer(Modifier.height(14.dp))

    Column(
        modifier = Modifier
            .weight(1f)
            .fillMaxWidth()
            .verticalScroll(rememberScrollState()),
    ) {
        Text(
            text = "personalise",
            style = TextStyle(
                fontFamily = FontFamily.SansSerif,
                fontSize = 48.sp,
                lineHeight = 48.sp,
                fontWeight = FontWeight.Thin,
                letterSpacing = (-1.6).sp,
            ),
            color = Color.White,
        )
        Text(
            text = "your music.",
            style = TextStyle(
                fontFamily = FontFamily.SansSerif,
                fontSize = 48.sp,
                lineHeight = 48.sp,
                fontWeight = FontWeight.Thin,
                letterSpacing = (-1.6).sp,
            ),
            color = ZunePink,
        )

        Spacer(Modifier.height(18.dp))

        Text(
            text = stringResource(R.string.onboarding_name_prompt).lowercase(),
            style = TextStyle(
                fontFamily = FontFamily.SansSerif,
                fontSize = 15.sp,
                fontWeight = FontWeight.Light,
            ),
            color = Color.White.copy(alpha = 0.85f),
        )
        Spacer(Modifier.height(8.dp))
        MetroNameField(value = name, onValueChange = onNameChange, onDone = onNext)
        Spacer(Modifier.height(6.dp))
        Text(
            text = stringResource(R.string.onboarding_name_footer).lowercase(),
            style = TextStyle(
                fontFamily = FontFamily.SansSerif,
                fontSize = 12.sp,
                fontWeight = FontWeight.Light,
            ),
            color = Color.White.copy(alpha = 0.55f),
        )

        AnimatedVisibility(
            visible = !keyboardUp,
            enter = fadeIn() + expandVertically(),
            exit = fadeOut() + shrinkVertically(),
        ) {
            Column {
                Spacer(Modifier.height(22.dp))
                Text(
                    text = "accent colour",
                    style = TextStyle(
                        fontFamily = FontFamily.SansSerif,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Light,
                        letterSpacing = (-0.3).sp,
                    ),
                    color = Color.White.copy(alpha = 0.90f),
                )
                Spacer(Modifier.height(10.dp))
                MetroAccentGrid(
                    selectedArgb = selectedAccent,
                    onSelect = AppSettings::setMetroAccentArgb,
                )
            }
        }
    }

    Spacer(Modifier.height(10.dp))
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp),
        horizontalArrangement = Arrangement.End,
    ) {
        CircleStepButton(
            label = stringResource(R.string.onboarding_next).lowercase(),
            enabled = name.isNotBlank(),
            onClick = onNext,
        )
    }
}

/**
 * Step 3: Sign in with YouTube Music or skip into guest/local listening.
 */
@Composable
private fun ColumnScope.ConnectPage(
    onBack: () -> Unit,
    onSignIn: () -> Unit,
    onSkip: () -> Unit,
) {
    BackGlyphButton(onClick = onBack)
    Spacer(Modifier.height(18.dp))

    Text(
        text = "bring your",
        style = TextStyle(
            fontFamily = FontFamily.SansSerif,
            fontSize = 54.sp,
            lineHeight = 52.sp,
            fontWeight = FontWeight.Thin,
            letterSpacing = (-2.0).sp,
        ),
        color = Color.White,
    )
    Text(
        text = "library.",
        style = TextStyle(
            fontFamily = FontFamily.SansSerif,
            fontSize = 54.sp,
            lineHeight = 52.sp,
            fontWeight = FontWeight.Thin,
            letterSpacing = (-2.0).sp,
        ),
        color = ZunePink,
    )

    Spacer(Modifier.height(14.dp))
    Text(
        text = "sign in with youtube music to sync your playlists, likes, and personalized recommendations — or start immediately with local music and search.",
        style = TextStyle(
            fontFamily = FontFamily.SansSerif,
            fontSize = 15.sp,
            lineHeight = 21.sp,
            fontWeight = FontWeight.Light,
        ),
        color = Color.White.copy(alpha = 0.80f),
    )

    Spacer(Modifier.weight(1f))

    MetroActionButton(
        label = "sign in with google",
        onClick = onSignIn,
        primary = true,
        leading = {
            Image(
                painter = painterResource(Res.drawable.ic_google_g),
                contentDescription = null,
                modifier = Modifier.size(18.dp),
            )
        },
    )
    Spacer(Modifier.height(10.dp))
    MetroActionButton(
        label = "skip for now",
        onClick = onSkip,
        primary = false,
    )
    Spacer(Modifier.height(12.dp))
}

/** Full-screen dimmed mosaic wall of diverse real album cover tiles with subtle 3D flips. */
@Composable
private fun OnboardingAlbumWallBackdrop(modifier: Modifier = Modifier) {
    val rows = remember { ONBOARDING_ALBUM_COVERS.chunked(4) }
    Box(modifier = modifier.background(Color.Black)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .alpha(0.26f),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            rows.forEachIndexed { rIdx, rowCovers ->
                Row(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    rowCovers.forEachIndexed { cIdx, pair ->
                        AlbumBackdropTile(
                            frontUrl = pair.first,
                            backUrl = pair.second,
                            flipDelayMs = 1500L + (rIdx * 4 + cIdx) * 900L,
                            flipPeriodMs = 9500L + (cIdx * 1100L),
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight(),
                        )
                    }
                }
            }
        }
        // Dark OLED gradient veil keeping hero text 100% legible over tiles
        Box(
            Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        0.00f to Color.Black.copy(alpha = 0.64f),
                        0.45f to Color.Black.copy(alpha = 0.50f),
                        1.00f to Color.Black.copy(alpha = 0.86f),
                    ),
                ),
        )
    }
}

@Composable
private fun AlbumBackdropTile(
    frontUrl: String,
    backUrl: String,
    flipDelayMs: Long,
    flipPeriodMs: Long,
    modifier: Modifier = Modifier,
) {
    val rotationAnim = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        delay(flipDelayMs)
        var flipped = false
        while (true) {
            val target = if (flipped) 0f else 180f
            rotationAnim.animateTo(
                targetValue = target,
                animationSpec = tween(
                    durationMillis = 720,
                    easing = CubicBezierEasing(0.2f, 0.9f, 0.3f, 1.0f),
                ),
            )
            flipped = !flipped
            delay(flipPeriodMs)
        }
    }
    val angle = rotationAnim.value
    val isBack = angle > 90f
    val density = LocalDensity.current.density
    Box(
        modifier = modifier
            .graphicsLayer {
                rotationX = angle
                cameraDistance = 16f * density
            }
            .clip(RectangleShape)
            .background(Color(0xFF141414)),
    ) {
        AsyncImage(
            model = if (isBack) backUrl else frontUrl,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .then(if (isBack) Modifier.graphicsLayer { rotationX = 180f } else Modifier),
        )
    }
}

@Composable
private fun MetroNameField(value: String, onValueChange: (String) -> Unit, onDone: () -> Unit) {
    val style = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontSize = 20.sp,
        lineHeight = 24.sp,
        fontWeight = FontWeight.Light,
        letterSpacing = (-0.3).sp,
        color = Color.White,
    )
    Box(
        Modifier
            .fillMaxWidth()
            .height(52.dp)
            .clip(RectangleShape)
            .background(Color(0xFF121212))
            .border(1.5.dp, Color.White.copy(alpha = 0.70f), RectangleShape)
            .padding(horizontal = 16.dp),
        contentAlignment = Alignment.CenterStart,
    ) {
        if (value.isEmpty()) {
            Text(
                text = stringResource(R.string.onboarding_name_hint).lowercase(),
                style = style,
                color = Color.White.copy(alpha = 0.42f),
                maxLines = 1,
            )
        }
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            singleLine = true,
            textStyle = style,
            cursorBrush = SolidColor(ZunePink),
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Words,
                autoCorrectEnabled = false,
                imeAction = ImeAction.Next,
            ),
            keyboardActions = KeyboardActions(onNext = { onDone() }),
            modifier = Modifier.fillMaxWidth(),
        )
    }
}

@Composable
private fun MetroActionButton(
    label: String,
    onClick: () -> Unit,
    primary: Boolean,
    enabled: Boolean = true,
    leading: (@Composable () -> Unit)? = null,
) {
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val scale by animateFloatAsState(if (pressed) 0.97f else 1f, spring(stiffness = 900f), label = "actionScale")
    val alpha by animateFloatAsState(if (enabled) 1f else 0.4f, tween(180), label = "actionAlpha")
    Row(
        Modifier
            .fillMaxWidth()
            .height(50.dp)
            .metroTilt(enabled = enabled, maxAngle = 3.5f)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
                this.alpha = alpha
            }
            .clip(RectangleShape)
            .then(
                if (primary) {
                    Modifier.background(ZunePink)
                } else {
                    Modifier
                        .border(1.5.dp, Color.White.copy(alpha = 0.78f), RectangleShape)
                        .background(Color.Transparent)
                },
            )
            .clickable(
                interactionSource = interaction,
                indication = null,
                enabled = enabled,
                onClick = onClick,
            ),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (leading != null) {
            leading()
            Spacer(Modifier.width(10.dp))
        }
        Text(
            text = label.lowercase(),
            style = TextStyle(
                fontFamily = FontFamily.SansSerif,
                fontSize = 16.sp,
                fontWeight = if (primary) FontWeight.SemiBold else FontWeight.Light,
                letterSpacing = (-0.2).sp,
            ),
            color = Color.White,
            textAlign = TextAlign.Center,
            maxLines = 1,
        )
    }
}

@Composable
private fun CircleStepButton(
    label: String,
    onClick: () -> Unit,
    enabled: Boolean = true,
) {
    val alpha by animateFloatAsState(if (enabled) 1f else 0.35f, tween(180), label = "stepBtnAlpha")
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .alpha(alpha)
            .metroTilt(enabled = enabled, maxAngle = 6f)
            .clickable(
                enabled = enabled,
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick,
            )
            .padding(6.dp),
    ) {
        Box(
            modifier = Modifier
                .size(46.dp)
                .clip(CircleShape)
                .border(2.dp, Color.White, CircleShape),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                contentDescription = label,
                tint = Color.White,
                modifier = Modifier.size(22.dp),
            )
        }
        Spacer(Modifier.height(4.dp))
        Text(
            text = label,
            style = TextStyle(
                fontFamily = FontFamily.SansSerif,
                fontSize = 12.sp,
                fontWeight = FontWeight.Light,
            ),
            color = Color.White,
        )
    }
}

@Composable
private fun BackGlyphButton(onClick: () -> Unit) {
    Box(
        Modifier
            .size(38.dp)
            .metroTilt(maxAngle = 6f)
            .clip(CircleShape)
            .border(1.5.dp, Color.White.copy(alpha = 0.85f), CircleShape)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
            contentDescription = stringResource(R.string.onboarding_back),
            tint = Color.White,
            modifier = Modifier.size(18.dp),
        )
    }
}

private const val PAGE_WELCOME = 0
private const val PAGE_NAME = 1
private const val PAGE_CONNECT = 2

/** Long enough for a full name; the party server keeps the first 80. */
private const val NAME_LIMIT = 40

/** 20 pairs of diverse real album artworks rendered across the dimmed backdrop mosaic wall. */
private val ONBOARDING_ALBUM_COVERS = listOf(
    "https://i.scdn.co/image/ab67616d0000b2734718e2b124f79258be7bc452" to "https://i.scdn.co/image/ab67616d0000b2739b6ac98a52f62d5cb473da40",
    "https://i.scdn.co/image/ab67616d0000b2738863bc11d2aa12b54f5aeb36" to "https://i.scdn.co/image/ab67616d0000b273273e04cfb9c2a688192a5d21",
    "https://i.scdn.co/image/ab67616d0000b273bd26ede1ae69327010d49946" to "https://i.scdn.co/image/ab67616d0000b273c5649add07ed3720be9d5526",
    "https://i.scdn.co/image/ab67616d0000b2739e1cfc756886ac782e363d79" to "https://i.scdn.co/image/ab67616d0000b2732a392815160372df3b05b46d",
    "https://i.scdn.co/image/ab67616d0000b27370dbc9f47669d120ad874ec1" to "https://i.scdn.co/image/ab67616d0000b273ede8e9515b630b77dbd348a2",
    "https://i.scdn.co/image/ab67616d0000b2730bf712392ccf4d9ca2a5f7ea" to "https://i.scdn.co/image/ab67616d0000b27395f754318336a95e853c0047",
    "https://i.scdn.co/image/ab67616d0000b27326f7f19c7f0381e56156c94a" to "https://i.scdn.co/image/ab67616d0000b2735492f15e729a633a681d4512",
    "https://i.scdn.co/image/ab67616d0000b273dc30583ba717007b00cceb25" to "https://i.scdn.co/image/ab67616d0000b2739564c73cb7fe668df433ff98",
    "https://i.scdn.co/image/ab67616d0000b273b99cacf86ee46e6db3b6f2f1" to "https://i.scdn.co/image/ab67616d0000b273879e9318d9f46b1425eaae43",
    "https://i.scdn.co/image/ab67616d0000b273e1788f544e1aab620a273e3f" to "https://i.scdn.co/image/ab67616d0000b2734ae1c4c5c45aabe5aec845c3",
    "https://i.scdn.co/image/ab67616d0000b2732a392815160372df3b05b46d" to "https://i.scdn.co/image/ab67616d0000b2734718e2b124f79258be7bc452",
    "https://i.scdn.co/image/ab67616d0000b2739b6ac98a52f62d5cb473da40" to "https://i.scdn.co/image/ab67616d0000b2738863bc11d2aa12b54f5aeb36",
    "https://i.scdn.co/image/ab67616d0000b273c5649add07ed3720be9d5526" to "https://i.scdn.co/image/ab67616d0000b273bd26ede1ae69327010d49946",
    "https://i.scdn.co/image/ab67616d0000b273273e04cfb9c2a688192a5d21" to "https://i.scdn.co/image/ab67616d0000b2739e1cfc756886ac782e363d79",
    "https://i.scdn.co/image/ab67616d0000b273ede8e9515b630b77dbd348a2" to "https://i.scdn.co/image/ab67616d0000b27370dbc9f47669d120ad874ec1",
    "https://i.scdn.co/image/ab67616d0000b27395f754318336a95e853c0047" to "https://i.scdn.co/image/ab67616d0000b2730bf712392ccf4d9ca2a5f7ea",
    "https://i.scdn.co/image/ab67616d0000b2735492f15e729a633a681d4512" to "https://i.scdn.co/image/ab67616d0000b27326f7f19c7f0381e56156c94a",
    "https://i.scdn.co/image/ab67616d0000b2739564c73cb7fe668df433ff98" to "https://i.scdn.co/image/ab67616d0000b273dc30583ba717007b00cceb25",
    "https://i.scdn.co/image/ab67616d0000b273879e9318d9f46b1425eaae43" to "https://i.scdn.co/image/ab67616d0000b273b99cacf86ee46e6db3b6f2f1",
    "https://i.scdn.co/image/ab67616d0000b2734ae1c4c5c45aabe5aec845c3" to "https://i.scdn.co/image/ab67616d0000b273e1788f544e1aab620a273e3f",
)
