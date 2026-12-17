package com.music.bitchord.ui.player

import androidx.compose.animation.animateColorAsState
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.unit.constrainHeight
import androidx.compose.ui.unit.constrainWidth
import androidx.compose.ui.unit.offset
import androidx.compose.ui.unit.constrain
import androidx.compose.ui.unit.Constraints
import com.music.bitchord.playback.PlaybackPosition
import com.music.bitchord.sharedui.resources.*

import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.animation.Crossfade
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.core.Animatable
import com.music.bitchord.ui.theme.rememberPlayerTint
import kotlinx.coroutines.launch
import kotlinx.coroutines.channels.Channel
import androidx.compose.animation.core.AnimationVector1D
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animate
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.awaitVerticalTouchSlopOrCancellation
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.verticalDrag
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.ui.draw.alpha
import kotlinx.coroutines.delay
import kotlin.math.abs
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.Undo
import androidx.compose.material.icons.rounded.Bluetooth
import androidx.compose.material.icons.rounded.FastForward
import androidx.compose.material.icons.rounded.FastRewind
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.IosShare
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.MoreHoriz
import androidx.compose.material.icons.rounded.PhoneAndroid
import androidx.compose.material.icons.rounded.Speaker
import androidx.compose.material.icons.rounded.Tv
import androidx.compose.material.icons.rounded.Usb
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.MutableFloatState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.movableContentOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.runtime.snapshots.Snapshot
import androidx.compose.runtime.withFrameMillis
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.first
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.stringArrayResource
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.graphics.rememberGraphicsLayer
import androidx.compose.ui.layout.positionOnScreen
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.geometry.lerp
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.zIndex
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.AwaitPointerEventScope
import androidx.compose.ui.input.pointer.PointerInputChange
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.positionChange
import androidx.compose.ui.input.pointer.util.VelocityTracker
import androidx.compose.ui.input.pointer.util.addPointerInputChange
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.layout.boundsInRoot
import androidx.compose.ui.layout.layout
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.lerp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import coil3.compose.AsyncImagePainter
import com.music.bitchord.ui.components.ExplicitBadge
import com.music.bitchord.ui.theme.HideStatusBar
import com.music.bitchord.ui.theme.StatusBarIcons
import com.music.bitchord.ui.theme.stableStatusBarInsets
import com.music.bitchord.ui.theme.rememberArtworkTopBandLuminance
import com.music.bitchord.ui.theme.topBandScrimAlpha
import com.music.bitchord.ui.LyricsProviderState
import com.music.bitchord.ui.components.optimizedHazeEffect
import com.music.bitchord.ui.haptics.Haptic
import com.music.bitchord.ui.haptics.rememberHaptics
import com.music.bitchord.ui.icons.BitChordIcons
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.music.bitchord.data.canvas.CanvasSource
import com.music.bitchord.data.lyrics.LyricLine
import com.music.bitchord.data.lyrics.LyricsSource
import com.music.bitchord.data.settings.LastPlayerScreen
import com.music.bitchord.data.model.LikeStatus
import com.music.bitchord.data.model.PlaybackSourceType
import com.music.bitchord.data.model.PLAYER_ART_PX
import com.music.bitchord.data.model.Song
import com.music.bitchord.playback.BACK_RESTARTS_AFTER_MS
import com.music.bitchord.ui.theme.MetroExpoOut
import com.music.bitchord.ui.theme.ZunePink
import com.music.bitchord.ui.theme.metroTilt
import dev.chrisbanes.haze.HazeInputScale
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.HazeStyle
import dev.chrisbanes.haze.HazeTint
import dev.chrisbanes.haze.ExperimentalHazeApi
import dev.chrisbanes.haze.hazeSource
import dev.chrisbanes.haze.materials.ExperimentalHazeMaterialsApi
import kotlin.math.abs
import kotlin.math.pow
import kotlin.math.roundToInt


/** Collapsed-header geometry, shared by the layout and its animation. */
/**
 * Comfortably over the sleeve's drawn size on a phone, without wasting bytes.
 *
 * A rung on the app-wide ladder rather than a number of the player's own, so a
 * large home-screen widget asks for the same copy — see [PLAYER_ART_PX].
 */
internal const val ART_PX = PLAYER_ART_PX

/**
 * How many further goes a cover that failed to load gets.
 *
 * Small on purpose. This is here for the connection that drops for a moment or
 * the request that loses a race with the app coming back to the foreground, not
 * for a track whose artwork has genuinely gone: past a few tries the answer is
 * not going to change, and the placeholder tile is the honest thing to draw.
 */
internal const val ART_RETRIES = 3

/** How long to leave it before trying a failed cover again. */
internal const val ART_RETRY_DELAY_MS = 1_500L

/**
 * How long a canvas lookup waits for the track's album name before giving up
 * on it. Long enough to cover the album lookup on a normal connection, short
 * enough not to be noticed on a track that has no album to find.
 */
internal const val ALBUM_SETTLE_MS = 700L

/** Long enough for the post-upgrade rollback cue to be noticed without lingering. */
private const val REVERT_CUE_MS = 2_600L

/**
 * How close the player's reported position has to get to a released scrub
 * handle before the handle stops being drawn where it was dropped. Wide enough
 * to swallow a coarse progress tick, tight enough that the handle doesn't hand
 * over while it is still visibly wrong.
 */
internal const val SEEK_SETTLE_TOLERANCE_MS = 1_500L

/**
 * How long that handle is held at the drop point regardless. A backstop, not a
 * schedule: a seek normally settles in a tick or two, and this only decides how
 * long a seek that never settles can freeze the bar for. Generous enough that a
 * slow buffer still hands over smoothly rather than snapping back.
 */
internal const val SEEK_SETTLE_TIMEOUT_MS = 4_000L

private val THUMB_SIZE = 54.dp
private val HEADER_HEIGHT = 76.dp
private val ART_TITLE_GAP = 14.dp
/**
 * How long the sleeve takes to travel the whole way between the full player and
 * the queue's header.
 *
 * Spent in proportion rather than in full: a drag released four fifths of the
 * way up has a fifth of the journey left and gets a fifth of the time for it.
 * Only the toggle, which travels end to end, ever spends all of it.
 */
private const val QUEUE_TRAVEL_MS = 420
/**
 * How far up the sleeve has to have been dragged for a release to carry on
 * opening the queue rather than falling back, as a share of the sleeve's travel.
 *
 * Well under half, because the gesture is only ever *started* deliberately —
 * there is nothing else an upward drag on the artwork could have meant — so the
 * doubt a halfway line exists to settle isn't there.
 */
private const val QUEUE_CARRY_FRACTION = 0.3f
/**
 * How fast a release has to be moving, in pixels a second, to decide the queue
 * on its own and overrule [QUEUE_CARRY_FRACTION].
 *
 * A flick is a whole gesture in its own right: it says "open" without ever
 * asking the finger to travel, and the distance it covered is beside the point.
 */
private const val QUEUE_FLICK_VELOCITY = 450f
/**
 * The handle strip above the artwork, which always hands drags to the sheet.
 *
 * It isn't the only place that does — the artwork and the credits under it pass
 * theirs on as well, which is what makes the whole top of the player closable
 * rather than just its topmost 32dp. See the dismiss band in `NowPlayingScreen`.
 */
private val DISMISS_STRIP_HEIGHT = 54.dp
/** The breathing room above the sleeve, needed twice: once to apply, once to measure past. */
private val ART_BOX_TOP_PAD = 8.dp
/**
 * How far below the sleeve's top edge the video/audio pill floats.
 *
 * Far enough to clear the artwork's rounded corners, so the pill reads as
 * something laid on the cover rather than something clipped by it.
 */
private val VERSION_PILL_ART_INSET = 12.dp
/**
 * Share of the motion-artwork banner's height given over to its dissolve.
 *
 * Generous on purpose: the banner has no card edge to stop at, so anything
 * short enough to still be reading as artwork where it ends reads as a picture
 * that was cut off rather than one that ran out.
 */
private const val HERO_FADE_FRACTION = 0.42f
/** Kept transparent so the cover remains edge-to-edge, while aiding icon contrast. */
/** A modest floor while a subview replaces the hero with its artwork-derived mesh. */
private const val SUBVIEW_STATUS_SCRIM_MIN_ALPHA = 0.40f

/**
 * How often the backdrop re-reads the colours of a playing Canvas clip.
 *
 * Every three seconds, with `MESH_FADE_MS` easing each read into the last so
 * the backdrop arrives at its new colour rather than cutting to it. The read is
 * the expensive half — a texture readback off the GPU — and this is the number
 * that decides how many of them there are; the fade is the cheap half and is
 * over well inside the gap, which leaves the backdrop still for most of it.
 */
private const val MESH_REFRESH_MS = 3_000L

/** The player's side margin. Scrollable panels reach back across it. */
internal val PLAYER_GUTTER = 30.dp
/**
 * How wide the player's content is ever allowed to get. A sleeve and a volume
 * slider stretched right across a tablet aren't a bigger player, just a coarser
 * one; past this the column stops growing and centres itself instead. Phones
 * are narrower than this, so for them it does nothing.
 */
internal val PLAYER_MAX_WIDTH = 560.dp
/**
 * The width from which the player counts as tablet-sized: its backdrop is
 * the full-cover blur in every state rather than the phone's seam-aware
 * mesh, and Settings keeps the full-bleed artwork switch listed — see
 * [fullBleedArtworkAvailable].
 *
 * 700dp is the figure the docked-player layout used to call "tablet sized"
 * (a 360dp page beside a 340dp pane). That layout is gone; the number stays,
 * so removing it moved no breakpoint.
 */
private val TABLET_PLAYER_MIN_WIDTH = 700.dp

/**
 * The least a landscape window has to offer before the player splits into its
 * two columns: enough that each half still holds what it is given — the sleeve
 * above the lyrics / output / queue row on the left, the credits and transport
 * on the right — with the bottom row's three-up capsule still fitting across
 * the narrower half.
 *
 * Low enough to take in a phone turned sideways, which is the point: a phone in
 * landscape and a tablet in landscape are the same shape, and they get the same
 * layout rather than the portrait player squashed into a window it was never
 * drawn for.
 */
private val LANDSCAPE_PLAYER_MIN_WIDTH = 560.dp

/**
 * The artwork's own play/pause/scrub pose in the landscape layout. Three flat
 * scales and one priority rule: paused always wins outright over a scrub in
 * progress, rather than the two combining — there is one artwork, in one of
 * three settled poses, never a blend of two.
 */
private const val ARTWORK_EXPANDED_SCALE = 1f
private const val ARTWORK_PAUSE_SHRINK_SCALE = 0.88f
private const val ARTWORK_DRAG_SHRINK_SCALE = 0.94f

/**
 * The curve and duration those three poses move between — an ease-out cubic
 * over 500ms rather than a spring. A spring reads wrong for a press-and-release
 * gesture specifically: it visibly lags a quick scrub and keeps settling after
 * the finger has already lifted.
 *
 * The phone layout keeps its own bouncy spring ([artScale]) — it is answering a
 * different thing there, a sleeve that also collapses into a header, and the
 * bounce is the signature.
 */
private val ArtworkScaleEasing = CubicBezierEasing(0.215f, 0.61f, 0.355f, 1f)
private const val ARTWORK_SCALE_DURATION_MS = 500

/**
 * How far a tall screen is allowed to push the transport from the blocks either
 * side of it.
 *
 * The spare height has to land somewhere, and above and below the play button is
 * where it reads as room rather than as a hole. Past this it stops reading as one
 * group of controls, so the rest goes back to the artwork block.
 */
private val CONTROL_GAP_SPREAD_MAX = 24.dp
/**
 * The spread [NowPlayingScreen] settled on the last time it was laid out.
 *
 * It follows from the window, so it is very nearly the same answer on every open
 * — and the player is torn down with its sheet, so without this the first frame
 * of each open would show the unspread gaps and then step to the real ones. Only
 * a head start: the frame after re-derives it either way. A plain var because
 * that is all it is, a cache of a measurement, not state anything observes.
 */
private var lastControlSpread: Dp = 0.dp

/**
 * Whether the full-bleed banner had settled the last time the player was open
 * — the same kind of head start as [lastControlSpread], for the same reason:
 * the player is torn down with its sheet, and without this every open would
 * start on the card and then grow it out into the banner it was a moment ago.
 */
private var lastHeroSettled = false

/**
 * How much of the sheet's travel the rest of the player has gone by before
 * the artwork arrives at the mini player: it is fully faded with this share of
 * the way still to go.
 */
private const val DOCK_FADE_LEAD = 0.15f

/** The least the faded player is drawn at while docking — see the player's fade. */
private const val DOCK_FADE_FLOOR = 1f / 255f

/**
 * What one frame of docking into the mini player worked out — see
 * [PlayerDock]. Written while the sleeve is laid out and read further down
 * the same frame, by the tile inside the sleeve and by the player's draw; plain
 * fields rather than state, because nothing should recompose or re-lay out for
 * them — the sheet's offset already drives every frame that reads them.
 */
private class DockFrame {
    /**
     * Where the player sits on screen with the sheet fully open. State, the
     * one field here that is: it arrives a frame after the sheet first lays
     * out, and the frame it arrives in has to hear about it.
     */
    var anchor: Offset? by mutableStateOf(null)
    /** The player's size [anchor] was measured at. */
    var anchorFor = IntSize.Zero
    /** The mini player's cover, in the sleeve's box. */
    var miniInBox: Rect? = null
    /** The sheet's offset this frame, in the whole pixels it is placed at. */
    var offset = 0f
    /** How much of that the artwork rides — see `dockRide`. */
    var ride = 0f
    /** The sleeve as laid out, in the same box. */
    var sleeve: Rect = Rect.Zero
    /**
     * The sleeve's corner as a shape, made again only when its radius moves:
     * both of the sleeve's clipping layers ask for it, on every frame of any
     * transition, and an unchanged radius needs no new shape.
     */
    private var cornerRadius = Dp.Unspecified
    private var corner: Shape = RectangleShape
    fun cornerShape(radius: Dp): Shape {
        if (radius != cornerRadius) {
            cornerRadius = radius
            corner = RoundedCornerShape(radius)
        }
        return corner
    }
    /** Where the sleeve's pixels land in the player, for drawing it on top. */
    var portalLeft = 0f
    var portalTop = 0f
    /**
     * How much smaller than laid out the sleeve is drawn there. Always 1 for
     * the portrait sleeve, which is re-laid out at its size each frame; the
     * landscape one keeps its layout and is scaled down onto the cover.
     */
    var portalScale = 1f
    /** The player itself, for placing the landscape sleeve within it. */
    var host: LayoutCoordinates? = null
    /** The landscape sleeve, as last placed. */
    var landscapeArt: LayoutCoordinates? = null
}

/**
 * One frame of the landscape sleeve's trip to the mini player: where it is
 * drawn in the player, and how small. See `landscapeDockPose`.
 */
private class LandscapeDockPose(val left: Float, val top: Float, val scale: Float)

/** The placeholder tile's corners — sharp 0dp Metro tile. */
private val TileShape = RectangleShape

/**
 * [content], for as long as [shown] says so.
 *
 * Asked in a scope of its own, which is the whole point: the player's
 * collapse thresholds flip partway through a moving sleeve, and read where the
 * gated thing sits — in the player's own body, or in the box around the
 * artwork — each flip recomposed all of that on a frame of the movement, for
 * one caption or one line of stats coming or going.
 */
@Composable
private fun WhileShown(shown: () -> Boolean, content: @Composable () -> Unit) {
    if (shown()) content()
}

/**
 * Whether the full-bleed artwork switch is worth listing in Settings for a
 * window this wide. Public so the settings sheet can leave the switch out
 * entirely where it would do nothing.
 *
 * A window narrow enough that the player fills it is where the setting
 * acts: edge to edge there means the artwork *is* the screen. The tablet
 * half is left from the docked player, whose phone-width pane ran the
 * artwork edge to edge too; with the pane gone the portrait player no
 * longer goes full bleed at these widths, but the switch is still listed
 * there, unchanged, until that is decided on its own.
 */
fun fullBleedArtworkAvailable(windowWidth: Dp): Boolean =
    playerFillsWindow(windowWidth) || tabletSizedPlayer(windowWidth)

/**
 * Whether a player given the whole of a window this wide is still narrow enough
 * to run its artwork edge to edge.
 */
private fun playerFillsWindow(windowWidth: Dp): Boolean =
    windowWidth <= PLAYER_MAX_WIDTH + PLAYER_GUTTER * 2

/**
 * Whether the player is tablet-sized — see [TABLET_PLAYER_MIN_WIDTH].
 *
 * [windowWidth] is the width of the *window*, measured rather than read off
 * `Configuration.screenWidthDp`: in a freeform or desktop window that can
 * report the display instead of the window, and it lands a beat late when
 * the window is dragged.
 */
private fun tabletSizedPlayer(windowWidth: Dp): Boolean =
    windowWidth >= TABLET_PLAYER_MIN_WIDTH

/**
 * Whether the player takes its landscape shape: the sleeve and the lyrics /
 * output / queue row in the left column, and the right column showing the
 * credits and transport, the lyrics or the queue — one of the three at a time.
 *
 * The same answer for a tablet and a phone on its side. Both are asked the
 * same question, the window's own proportions, rather than what kind of
 * device this is.
 *
 * Width alone isn't enough: a tablet held upright can be as wide as a phone
 * held sideways, and the two-column layout is a landscape shape, not a "wide
 * enough" one. Upright, every device gets the portrait player — a tall window
 * is the shape it was drawn for.
 */
fun landscapePlayerAvailable(windowWidth: Dp, windowHeight: Dp): Boolean =
    windowWidth > windowHeight && windowWidth >= LANDSCAPE_PLAYER_MIN_WIDTH

/** How long the player stands under the lyrics untouched before standing down. */
private const val LYRICS_CONTROLS_IDLE_MS = 5_000L
/** Default Spotify Canvas delay before its optional automatic collapse. */
private const val SPOTIFY_CANVAS_CONTROLS_IDLE_MS = 5_000L
/** One shared travel time keeps the deck, credits and stats moving as a unit. */
private const val SPOTIFY_CANVAS_CONTROLS_ANIMATION_MS = 420
/** The deck's fade back in on returning from lyrics or the queue. */
private const val PLAYER_DECK_FADE_IN_MS = 700
/** Shared top-only scrim transition for the Canvas lower deck. */
private const val SPOTIFY_DECK_TOP_FADE_FRACTION = 0.28f

// The lower glass and the controls use one piece of motion. Keeping the slide
// specification here prevents a busy frame from exposing slightly different
// timings between the surface and the player drawn over it.
private fun playerDeckSlideIn() = slideInVertically(
    animationSpec = tween(
        SPOTIFY_CANVAS_CONTROLS_ANIMATION_MS,
        easing = FastOutSlowInEasing,
    ),
    initialOffsetY = { it },
)

private fun playerDeckSlideOut() = slideOutVertically(
    animationSpec = tween(
        SPOTIFY_CANVAS_CONTROLS_ANIMATION_MS,
        easing = FastOutSlowInEasing,
    ),
    targetOffsetY = { it },
)

/**
 * One lower-deck component, with one animation value owning both its pixels
 * and the space it occupies.
 *
 * A slide-only AnimatedVisibility kept the full height until its last frame;
 * combining slide and size transitions fixed that but let two transition
 * layers overlap when the presentation mode changed while returning to main.
 * This layout reports a fraction of the deck's real height instead. Since the
 * weighted player/panel above it consumes the remainder, the deck's top and
 * everything drawn from it move together. The subtree is removed only after
 * the exit reaches zero, retaining neither an invisible player nor a duplicate.
 *
 * [fadeIn], read at the moment [visible] turns true, reveals the deck at its
 * full height at once and fades it up instead. Returning to the main player
 * with the deck stood down, the sleeve sized itself against the deck's missing
 * height and was then squeezed as the deck slid up under it — the artwork
 * swelling to fill the screen and shrinking back over one 420ms trip.
 */
@Composable
private fun SlidingPlayerDeck(
    visible: Boolean,
    reveal: Animatable<Float, AnimationVector1D>,
    modifier: Modifier = Modifier,
    fadeIn: () -> Boolean = { false },
    content: @Composable () -> Unit,
) {
    var mounted by remember { mutableStateOf(visible) }
    val alpha = remember { Animatable(1f) }

    LaunchedEffect(visible) {
        if (visible) {
            if (fadeIn() && reveal.value < 1f) {
                alpha.snapTo(0f)
                reveal.snapTo(1f)
                mounted = true
                // Slower than the slide, and linear: on FastOutSlowIn the deck
                // was most of the way up within a few frames and read as
                // simply being there.
                alpha.animateTo(
                    1f,
                    tween(PLAYER_DECK_FADE_IN_MS, easing = LinearEasing),
                )
            } else {
                // Hidden part-way through a fade: the slide starts from
                // wherever the height is, with the pixels whole again.
                alpha.snapTo(1f)
                mounted = true
                reveal.animateTo(
                    1f,
                    tween(
                        SPOTIFY_CANVAS_CONTROLS_ANIMATION_MS,
                        easing = FastOutSlowInEasing,
                    ),
                )
            }
        } else {
            reveal.animateTo(
                0f,
                tween(
                    SPOTIFY_CANVAS_CONTROLS_ANIMATION_MS,
                    easing = FastOutSlowInEasing,
                ),
            )
            mounted = false
        }
    }

    if (mounted) {
        Box(
            modifier = modifier
                .graphicsLayer { this.alpha = alpha.value }
                .layout { measurable, constraints ->
                    val placeable = measurable.measure(constraints.copy(minHeight = 0))
                    val animatedHeight = (placeable.height * reveal.value)
                        .roundToInt()
                        .coerceIn(constraints.minHeight, constraints.maxHeight)
                    layout(placeable.width, animatedHeight) {
                        // No second translation: the weighted sibling above moves
                        // this component's origin as its reported height changes.
                        placeable.placeRelative(0, 0)
                    }
                },
        ) {
            content()
        }
    }
}

/**
 * Apple Music's Now Playing, closely: artwork that shrinks when paused, a
 * hairline scrubber with elapsed / remaining either side, oversized transport
 * glyphs, a volume capsule flanked by speaker icons, and lyrics / AirPlay /
 * queue along the bottom.
 */
@Composable
@OptIn(ExperimentalHazeApi::class, ExperimentalHazeMaterialsApi::class)
fun NowPlayingScreen(
    song: Song,
    /** Who selected this track in the active Listen Together session. */
    playedBy: String? = null,
    isPlaying: Boolean,
    isLoading: Boolean,
    /**
     * The playhead, read only where it is drawn — never here. Passed as the
     * object rather than its value because a value read at this level is a
     * read in this function's own scope, and it ticks twice a second: the whole
     * player recomposed with it. See [PlaybackPosition].
     */
    position: PlaybackPosition,
    durationMs: Long,
    /** A version switch (video vs audio-only), triggered from the player's
     * menu, is fetching and measuring the target cut. */
    audioVersionSwitching: Boolean,
    /** The player has just swapped this item to a higher-quality source. */
    qualityUpgraded: Boolean,
    queue: List<Song>,
    queueIndex: Int,
    hasPrevious: Boolean,
    hasNext: Boolean,
    repeatMode: Int,
    shuffleEnabled: Boolean,
    autoplayEnabled: Boolean,
    signedIn: Boolean,
    accountName: String?,
    likeStatus: LikeStatus,
    onToggleLike: () -> Unit,
    onPlayPause: () -> Unit,
    onNext: () -> Unit,
    onPrevious: () -> Unit,
    /**
     * A control the host has taken away was reached for anyway.
     *
     * The buttons are gone while a party is locked, but a swipe has no button
     * to remove — so the gesture answers instead of silently doing nothing.
     */
    onBlockedControl: () -> Unit,
    onSeek: (Long) -> Unit,
    /**
     * Seek to a fraction of the track, for the scrubber.
     *
     * Separate from [onSeek] because the scrubber is the one caller that knows
     * *where along the bar* it wants to go rather than a time. Converting that
     * here would use this screen's cached duration, which lags a track change by
     * however long the session takes to report the new one — long enough to drop
     * the handle on a bar still scaled to the previous song and seek to the
     * wrong fraction of the current one. The conversion belongs wherever the
     * freshest duration is.
     */
    onSeekFraction: (Float) -> Unit,
    onToggleShuffle: () -> Unit,
    onCycleRepeat: () -> Unit,
    onToggleAutoplay: () -> Unit,
    onJumpTo: (Int) -> Unit,
    onRemoveFromQueue: (Int) -> Unit,
    onMoveInQueue: (Int, Int) -> Unit,
    /**
     * A queue row started or stopped being dragged.
     *
     * Lets the caller tell a jam's party sync that a reorder is in progress, so
     * it can hold its publish until the row is dropped instead of sending one
     * for every neighbour the drag crosses. See [PartySync.beginQueueDrag].
     */
    onQueueDragActiveChange: (Boolean) -> Unit = {},
    onClearQueue: () -> Unit,
    onOpenMenu: () -> Unit,
    onOpenAlbum: (String) -> Unit,
    /**
     * Opens an artist's page. [browseId] is null for anyone but the lead credit:
     * a track carries a channel id for its main artist and nothing for the rest,
     * so the host resolves those by [name].
     */
    onOpenArtist: (browseId: String?, name: String) -> Unit,
    /** Return to the queue-level page named by the caption above the player. */
    onOpenPlaybackSource: () -> Unit,
    /**
     * Open Listen Together, from the party half of the output capsule.
     *
     * The player does not decide whether it has to get out of the way first:
     * the settings page it opens is drawn under the player sheet, and closing
     * the sheet is the caller's business.
     */
    onListenTogether: () -> Unit,
    lyrics: List<LyricLine>?,
    lyricsSource: LyricsSource?,
    lyricsProviderStates: Map<LyricsSource, LyricsProviderState>,
    onSelectLyricsProvider: (LyricsSource) -> Unit,
    lyricsUnavailable: Boolean,
    lyricsOffsetOpen: Boolean,
    onDismissLyricsOffset: () -> Unit,
    onSwitchToVideo: (() -> Unit)? = null,
    onSwitchToAudio: (() -> Unit)? = null,
    /** The width of the window the player is in — see [fullBleedArtworkAvailable]. */
    windowWidth: Dp,
    /**
     * The window's height, alongside [windowWidth] — needed for exactly one
     * thing: telling a portrait window apart from a landscape one, in
     * [landscapePlayerAvailable]. Width alone can't; a big tablet's portrait
     * width comfortably clears a phone's landscape width.
     */
    windowHeight: Dp,
    customBackgroundUri: String? = null,
    onDismiss: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
) {
    val density = LocalDensity.current
    val haptics = rememberHaptics()

    // Remote tracks whose art lives inside the file resolve it here, once —
    // every surface below reads the same value rather than each triggering
    // its own extraction.
    val remoteArt = rememberRemoteArtworkUrl(song)
    // The player is a separate overlay from the page behind it, so the chosen
    // app background has to be used as this screen's own backdrop source.
    val playerBackgroundArt = customBackgroundUri?.takeIf(String::isNotBlank) ?: remoteArt
    // This is produced by the palette's existing 128 px decode and cache. It
    // samples the upper band rather than the whole sleeve because that is what
    // lies beneath the status bar when the player expands to full bleed.
    val artTopLuminance = rememberArtworkTopBandLuminance(remoteArt, ART_PX)
    val artworkStatusScrimAlpha = topBandScrimAlpha(artTopLuminance)
    // The sleeve's own colour, lifted pale, read off the decode the scrim above
    // already made. Plain white until it is known, and for a sleeve with no
    // colour to give.
    val artworkTint = rememberPlayerTint(playerBackgroundArt, ART_PX) ?: Color.White

    // Media-player convention: the player always owns light status icons. The
    // top treatment below, rather than a window-flag flip per cover, provides
    // their contrast and stays visually stable through artwork transitions.
    StatusBarIcons(dark = false)
    // Composed only while the player is, so closing it brings the bar back.
    // The layout below reads [stableStatusBarInsets] and keeps its place.
    val hideStatusBar by PlayerSettings.hideStatusBar.collectAsStateWithLifecycle()
    HideStatusBar(hideStatusBar)

    // Kept local to the player: a modal player is not in the page's Haze
    // source tree, so it needs its own source for the same frosted material as
    // the bottom navigation pill.
    val playerHaze = remember { HazeState() }
    var showAudioPipeline by remember { mutableStateOf(false) }
    var showCast by remember { mutableStateOf(false) }
    var showAudioOutput by remember { mutableStateOf(false) }
    var showLyricsProviders by remember { mutableStateOf(false) }
    // Gated on the Bluetooth permission the first time — see [rememberOutputPicker].
    val openAudioOutput = rememberOutputPicker { showAudioOutput = true }
    // Listening in a party whose host has taken the controls: the transport
    // keeps only play/pause, which from here moves this device alone.
    val controlsLocked = rememberControlsLocked()
    var showListenTogetherMembers by remember { mutableStateOf(false) }
    // Who's actually in the party is worth a look before the settings page —
    // see [ListenTogetherMembersSheet]. Only meaningful once there is a party
    // to show, so the pill and the caption fall back to [onListenTogether]
    // itself (create/join) when there isn't one.
    val openListenTogetherMembers: () -> Unit = { showListenTogetherMembers = true }

    val syncedLyricsEnabled by PlayerSettings.syncedLyrics.collectAsStateWithLifecycle()
    val showSeekTrackLyrics by PlayerSettings.showSeekTrackLyrics.collectAsStateWithLifecycle()
    val showUpNextOnNowPlaying by PlayerSettings.showUpNextOnNowPlaying.collectAsStateWithLifecycle()
    val lyricsOffsetMs by PlayerSettings.lyricsOffsetMs.collectAsStateWithLifecycle()
    // A lambda, not a value: read by the lyric strip and panel in scopes of
    // their own, so a tick recomposes them and not the player around them.
    val lyricsPlayhead = rememberLyricPlayhead(position)
    val seekToLyric: (Long) -> Unit = { lineTimeMs ->
        onSeek(adjustedLyricsSeekTarget(lineTimeMs, lyricsOffsetMs))
    }
    val hideVolumeBar by PlayerSettings.hideVolumeBar.collectAsStateWithLifecycle()
    val hideSongStatus by PlayerSettings.hideSongStatus.collectAsStateWithLifecycle()

    // Animated cover art: the looping video some labels publish alongside a
    // release, laid over the sleeve. A miss is the normal answer — see
    // CanvasRepository, which is also where the "is this actually the right
    // track" check lives.
    val spotifyCanvasAutoHide by PlayerSettings.spotifyCanvasAutoHide.collectAsStateWithLifecycle()
    val mixing by PlayerSettings.smartMixInProgress.collectAsStateWithLifecycle()
    val canvas = rememberCanvasArtwork(song)
    var canvasAspect by remember(canvas) { mutableFloatStateOf(0f) }
    // Whether the clip actually has a frame on screen right now, and one of
    // them — used to blow the sleeve out to the full-bleed hero treatment and
    // to re-tint the backdrop off the clip's own colours rather than the
    // still sleeve's.
    // All five keyed on the clip rather than the song, so a switch that keeps
    // the same clip — the common case, same title, same search — carries them
    // through untouched: the player never re-reports a first frame, the
    // sleeve never flashes back in under a clip that never went away, and
    // the Spotify deck keeps its state and captured measurements instead of
    // snapping open mid-loop. A different clip resets them with itself.
    val canvasRenderedState = remember(canvas?.url) { mutableStateOf(false) }
    var canvasRendered by canvasRenderedState
    var canvasFrame by remember(canvas?.url) { mutableStateOf<ImageBitmap?>(null) }
    var videoModeActive by remember(song.videoId) { mutableStateOf(song.isVideo) }
    LaunchedEffect(song.isVideo) { videoModeActive = song.isVideo }
    // Spotify's phone presentation starts with the full control deck over its
    // video. It leaves on a Canvas tap, or after the optional idle timeout.
    var spotifyCanvasControlsOpen by remember(canvas?.url) { mutableStateOf(true) }
    // Captured while the deck is fully laid out. SlidingPlayerDeck collapses
    // that deck's measured height, which makes the weighted region grow;
    // retaining both measurements keeps the credits' destination stationary.
    var spotifyCanvasDeckHeight by remember(canvas?.url) { mutableStateOf(0.dp) }
    var spotifyCanvasExpandedTopHeight by remember(canvas?.url) { mutableStateOf(0.dp) }
    // How much of the still artwork the clip is covering, reported by the clip
    // itself. Read from a draw scope rather than in composition: it moves every
    // frame of the fade, and the still art it governs is an AsyncImage whose
    // request is rebuilt on each pass and so would not be skipped.
    val canvasCover = remember(canvas?.url) { mutableFloatStateOf(0f) }
    // v1.5's backdrop, kept behind a switch — see [PlayerSettings.legacyMeshGradient].
    val legacyMesh by PlayerSettings.legacyMeshGradient.collectAsStateWithLifecycle()
    // The backdrop's colours, taken off the artwork's own arrangement rather
    // than quantised out of it — see [ArtworkMesh].
    //
    // Only read for the backdrop that uses it. Each of these keeps a decode and
    // a pixel readback of its own on every track change, and the two answer the
    // same picture in two different ways, so whichever is not on screen is pure
    // cost — the legacy path pays [rememberArtworkColors] instead.
    // Asked of every non-Spotify clip — see CanvasArtworkPlayer's
    // refreshFrameEveryMs. Spotify now occupies the full phone screen and has no
    // frame-derived backdrop to re-tint; other providers retain that treatment.
    //
    // Often enough that the backdrop moves with the clip rather than catching up
    // with it every few seconds. What keeps that affordable is the size of each
    // read, not the number of them: the frame comes back at `frameCapturePx`
    // rather than full-bleed, and is averaged on a stride off the main thread.
    val meshRefreshMs = MESH_REFRESH_MS

    val scrub = rememberPlayerScrub(song.videoId, position, durationMs)
    // Read by the scrubber itself — see [PlayerScrubber.shown].
    val shown: () -> Float = { scrub.shown(position.positionMs, durationMs) }
    // Back restarts the track rather than stepping back once it is a few
    // seconds in. Derived, so this scope hears about the playhead once, when
    // it crosses that point, rather than on every tick.
    val pastRestartPoint by remember(position) {
        derivedStateOf { position.positionMs > BACK_RESTARTS_AFTER_MS }
    }
    // The queue lives inside the player, Apple-style, rather than in a sheet.
    // Read once when this expanded-player instance is created. Every change is
    // written below, so reopening the player (and a process restart) returns to
    // the same surface on phones and tablets without making this UI state a
    // continuously collected setting.
    val restoredPlayerScreen = remember { PlayerSettings.lastPlayerScreen.value }
    val initialPagerPage = when (restoredPlayerScreen) {
        LastPlayerScreen.LYRICS -> 1
        LastPlayerScreen.QUEUE -> 2
        else -> 0
    }
    val playerPagerState = rememberPagerState(initialPage = initialPagerPage, pageCount = { 3 })
    val pagerScope = rememberCoroutineScope()
    var queueOpen by remember {
        mutableStateOf(restoredPlayerScreen == LastPlayerScreen.QUEUE)
    }
    var lyricsOpen by remember {
        mutableStateOf(restoredPlayerScreen == LastPlayerScreen.LYRICS)
    }
    val navigateToPortraitPage: (Int) -> Unit = { target ->
        pagerScope.launch {
            playerPagerState.animateScrollToPage(
                target.coerceIn(0, 2),
                animationSpec = tween(durationMillis = 260, easing = MetroExpoOut),
            )
        }
    }
    val queueSlide = remember { mutableFloatStateOf(0f) }
    // Expensive, song-scoped preparation is deliberately staggered. The small
    // backdrop decode runs after the track hand-off has settled; lyrics and
    // queue are then composed offscreen on separate beats rather than all three
    // competing with the song change. Opening a panel early bypasses its wait.
    var playerPrewarmStage by remember(song.videoId) { mutableIntStateOf(0) }
    LaunchedEffect(song.videoId) {
        delay(600)
        playerPrewarmStage = 1 // 128px backdrop decode + CPU blur
        delay(650)
        playerPrewarmStage = 2 // lyrics layout
        delay(650)
        playerPrewarmStage = 3 // queue layout and initial scroll
    }
    // Whether the lyrics or queue list is actively mid-scroll. The player's own
    // swipe gestures — skip-by-drag and the dismiss band — are suppressed for
    // as long as either is true, so a scroll that grazes past a list's edge
    // can never be misread as a drag meant for the player underneath it. Reset
    // whenever the owning panel closes, since a list scrolled mid-transition
    // out never gets a matching "stopped scrolling" event of its own.
    var lyricsScrolling by remember { mutableStateOf(false) }
    var queueScrolling by remember { mutableStateOf(false) }
    LaunchedEffect(lyricsOpen) { if (!lyricsOpen) lyricsScrolling = false }
    LaunchedEffect(queueOpen) { if (!queueOpen) queueScrolling = false }
    val panelScrolling = lyricsScrolling || queueScrolling
    var lyricsControlsOpen by remember {
        mutableStateOf(restoredPlayerScreen == LastPlayerScreen.LYRICS)
    }
    var queueControlsOpen by remember { mutableStateOf(true) }
    // Shared with Spotify's title placement below. The deck and credits must
    // read one clock: the weighted region changes size as this value moves, so
    // independently animating the title towards that moving target makes it
    // trail behind and overlap the deck on the way back in.
    val playerDeckReveal = remember { Animatable(1f) }
    val playerDeckSettledOpen by remember(playerDeckReveal) {
        derivedStateOf { playerDeckReveal.value >= 0.999f }
    }
    LaunchedEffect(lyricsOpen, queueOpen) {
        PlayerSettings.setLastPlayerScreen(
            when {
                lyricsOpen -> LastPlayerScreen.LYRICS
                queueOpen -> LastPlayerScreen.QUEUE
                else -> LastPlayerScreen.MAIN
            },
        )
        // A fresh visit always starts with the half player present. Scrolling
        // the queue can then dismiss it without this effect firing again.
        if (queueOpen) queueControlsOpen = true
    }
    // Change the panel and its controls in the same snapshot. Driving the
    // controls from a LaunchedEffect left one composed frame where lyrics were
    // open but the half-player was not, so every trip into lyrics briefly
    // started an exit animation and reversed it on the following frame.
    val openLyrics: () -> Unit = {
        lyricsControlsOpen = true
        lyricsOpen = true
        queueOpen = false
        navigateToPortraitPage(1)
    }
    val closeLyrics: () -> Unit = {
        lyricsControlsOpen = false
        lyricsOpen = false
        navigateToPortraitPage(0)
    }
    val toggleLyrics: () -> Unit = {
        if (lyricsOpen) closeLyrics() else openLyrics()
    }
    val toggleQueue: () -> Unit = {
        val opening = !queueOpen
        if (opening && lyricsOpen) queueSlide.floatValue = 1f
        // With the queue rather than after it, for the reason [openLyrics]
        // gives: left to the effect above, it was a second recomposition of
        // the whole player on the sleeve's first frame of moving.
        if (opening) queueControlsOpen = true
        queueOpen = opening
        if (opening) closeLyrics()
        navigateToPortraitPage(if (opening) 2 else 0)
    }
    val lyricsLoadingLines = stringArrayResource(Res.array.lyrics_loading_lines)
    val lyricsLoadingText = remember(song.videoId) { lyricsLoadingLines.random() }
    val lyricsTranslation = rememberLyricsTranslation(
        trackId = song.videoId,
        lyrics = lyrics,
        lyricsSource = lyricsSource,
        lyricsUnavailable = lyricsUnavailable,
        loadingText = lyricsLoadingText,
        haptics = haptics,
    )
    // The drawer holding the finished card, set the moment Share is confirmed.
    // Nothing is drawn here: the picture is a bitmap and a canvas, which is the
    // phone's to make, so the request is handed down and the sheet comes back
    // through [PlayerHost.LyricsShareSheet].
    var lyricsShare by remember { mutableStateOf<LyricsShareRequest?>(null) }
    val lyricsShareEnabled = lyricsShareAvailable
    val lyricPicker = rememberLyricsPicker(
        song = song,
        lines = lyrics,
        subLines = lyricsTranslation.subLines,
        artworkUrl = remoteArt,
        haptics = haptics,
        onCard = { lyricsShare = it },
    )
    // Nothing here resets [lyricsOpen] on a track change, deliberately. The
    // panel is a place, not a property of the track: someone reading along who
    // skips — or who simply lets the queue run on — means to carry on reading,
    // so the words change underneath them and the panel stays. Closing it
    // dropped them back onto the artwork every few minutes with no gesture of
    // their own behind it.
    // A brief, non-modal confirmation that the three-dot menu now contains a
    // way back to the original YouTube rendition. The control keeps its usual
    // action — opening the menu — so the cue teaches rather than surprises.
    var showRevertCue by remember(song.videoId) { mutableStateOf(false) }
    LaunchedEffect(song.videoId, qualityUpgraded) {
        if (!qualityUpgraded) {
            showRevertCue = false
            return@LaunchedEffect
        }
        showRevertCue = true
        delay(REVERT_CUE_MS)
        showRevertCue = false
    }

    // Lyrics are meant to be read continuously, so hold off the device's normal
    // screen timeout — but only while the panel is actually up. Closing it hands
    // the screen back, and the system starts its own timeout from that moment
    // rather than from whenever the panel was opened.
    //
    // Keyed to [lyricsOpen] rather than written from a SideEffect on every
    // recomposition: this is a piece of state on the window, not a per-frame
    // value, and the panel now outlives a track change (see above), so there is
    // no longer a whole-player recomposition standing behind it as a backstop.
    KeepScreenOn(enabled = lyricsOpen)

    val landscape = landscapePlayerAvailable(windowWidth, windowHeight)

    PlayerBackHandler(enabled = !landscape && playerPagerState.currentPage != 0) {
        navigateToPortraitPage(0)
    }

    // Back out of the lyrics panel to the player, and only from the player
    // itself out to the mini player.
    //
    // See [PlayerBackHandler] for why this needs more than a BackHandler.
    // Controls being visible must not insert an extra navigation level. Back
    // always leaves lyrics in one step, whether it starts over the lyrics list
    // or over the half-player at the bottom.
    PlayerBackHandler(enabled = landscape && lyricsOpen, onBack = closeLyrics)

    // Back out of the queue to the player.
    PlayerBackHandler(enabled = landscape && queueOpen) {
        queueOpen = false
        navigateToPortraitPage(0)
    }

    // Registered ahead of the pipeline dialog's own handler below: the
    // pipeline is now only ever opened from the row at the bottom of this
    // drawer, so it is always the topmost of the two when both are up, and
    // back has to close it first rather than taking the drawer out from
    // under it.
    PlayerBackHandler(enabled = showAudioOutput) { showAudioOutput = false }

    PlayerBackHandler(enabled = showLyricsProviders) { showLyricsProviders = false }

    PlayerBackHandler(enabled = showListenTogetherMembers) { showListenTogetherMembers = false }

    PlayerBackHandler(enabled = showAudioPipeline) { showAudioPipeline = false }

    PlayerBackHandler(enabled = showCast) { showCast = false }

    PlayerBackHandler(enabled = lyricsOffsetOpen, onBack = onDismissLyricsOffset)

    // Both of these sit ahead of [lyricsOpen]'s own handler — see the note on
    // the queue above — because both are drawn *over* the panel rather than
    // instead of it: back should take away whichever of them is up and leave the
    // lyrics underneath exactly where the reader left them.
    PlayerBackHandler(enabled = lyricsShare != null) { lyricsShare = null }

    // Backing out of a pick drops the pick, not the panel: somebody who changed
    // their mind lands on the same verses they started from rather than having
    // to open the whole panel again.
    PlayerBackHandler(enabled = lyricPicker.picking) { lyricPicker.cancel() }

    // 0 = full sleeve, 1 = queue. Everything that moves reads off this.
    //
    // Plain state driven by an animation rather than [animateFloatAsState],
    // because it has two drivers and only one of them is an animation: the
    // toggle at the foot of the player, which travels end to end, and a finger
    // dragging the sleeve upward, which sets it outright. An animation keyed on
    // [queueOpen] cannot be pushed around mid-flight by a drag — and a drag that
    // could only move the *target* would have nothing to show for itself until
    // it was released, then jump from wherever the animation had got to.
    //
    // Read only inside layout and draw lambdas and the thresholds below, never
    // as a value here — see [p].
    // Whether a finger is on the sleeve right now. Parks the settle below rather
    // than leaving the two to write the same value on alternate frames.
    var queueDragging by remember { mutableStateOf(false) }
    // Bumped when a drag hands the value back, so the settle runs again even
    // though [queueOpen] may not have moved: a swipe that gave up short of
    // [QUEUE_CARRY_FRACTION] has to fall back to 0 just as surely as one that
    // carried has to finish reaching 1.
    var queueReleased by remember { mutableIntStateOf(0) }
    LaunchedEffect(queueOpen, queueDragging, queueReleased) {
        if (queueDragging) return@LaunchedEffect
        val target = if (queueOpen) 1f else 0f
        val from = queueSlide.floatValue
        if (from == target) return@LaunchedEffect
        animate(
            initialValue = from,
            targetValue = target,
            animationSpec = tween(
                durationMillis = (QUEUE_TRAVEL_MS * abs(target - from)).roundToInt(),
                easing = FastOutSlowInEasing,
            ),
        ) { value, _ -> queueSlide.floatValue = value }
    }

    // Horizontal fling anywhere on the player skips tracks; the artwork
    // follows the finger so the gesture has something to hold on to.
    val swipeThreshold = with(density) { 72.dp.toPx() }
    // Where the finger has dragged the sleeve to, and the sleeve springing
    // after it. What animateFloatAsState does inside — a conflated channel of
    // targets, each chased from the current velocity — but fed straight from
    // the gesture: as state read here, every pointer move recomposed the whole
    // player just to hand the spring a new target, when the only readers are
    // draw-phase layers.
    val swipeSettle = remember { Animatable(0f) }
    val swipeTargets = remember { Channel<Float>(Channel.CONFLATED) }
    LaunchedEffect(swipeTargets) {
        for (target in swipeTargets) {
            val newest = swipeTargets.tryReceive().getOrNull() ?: target
            launch {
                if (newest != swipeSettle.targetValue) {
                    swipeSettle.animateTo(newest, spring(stiffness = Spring.StiffnessMediumLow))
                }
            }
        }
    }
    val setSwipeOffset: (Float) -> Unit = { swipeTargets.trySend(it) }
    // The skip hint under the sleeve only needs composing while there is a
    // drag to hint at, and which way it points; its fade is drawn, not composed.
    val swipeHintShown by remember(swipeThreshold) {
        derivedStateOf { abs(swipeSettle.value) / swipeThreshold > 0.01f }
    }
    val swipeHintNext by remember { derivedStateOf { swipeSettle.value > 0f } }

    // Signature Apple Music touch: the sleeve shrinks back while paused.
    val artScale by animateFloatAsState(
        targetValue = if (isPlaying) 1f else 0.86f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioLowBouncy,
            stiffness = Spring.StiffnessLow,
        ),
        label = "artScale",
    )

    val volume = rememberPlayerVolume()
    // Present when you arrive, out of the way once you are actually reading.
    //
    // The panel opens with the player under it so the scrubber and transport
    // are there to be reached, and this is the other half of that bargain: left
    // alone for [LYRICS_CONTROLS_IDLE_MS] it stands down and gives the words the
    // whole screen. Scrolling up brings it back and restarts the wait, since
    // that write to [lyricsControlsOpen] re-keys this effect.
    //
    // Never while a finger is on the scrubber or the volume bar: those are the
    // two controls that are *being used* while nothing else on screen moves,
    // and timing out underneath them would take the thing away mid-gesture.
    LaunchedEffect(lyricsOpen, lyricsControlsOpen, scrub.scrubbing, volume.dragging) {
        if (lyricsOpen && lyricsControlsOpen && !scrub.scrubbing && !volume.dragging) {
            delay(LYRICS_CONTROLS_IDLE_MS)
            lyricsControlsOpen = false
        }
    }
    // How collapsed the sleeve is, whichever surface asked for it — one 420ms
    // ease for the queue and the lyrics both.
    val animatedCollapse = animateFloatAsState(
        targetValue = if (lyricsOpen || queueOpen) 1f else 0f,
        animationSpec = tween(durationMillis = 420, easing = FastOutSlowInEasing),
        label = "sleeveCollapse",
    )
    // A queue tap/drag already owns a 420ms progress value. Reusing it avoids
    // driving this large layout from two independent animations on every frame.
    // Lyrics retain the ordinary collapse animation; switching queue -> lyrics
    // stays at one because its target never changed.
    //
    // A function rather than a value. It moves on every frame of a 420ms
    // collapse and of a finger dragging the queue, and read here as a value it
    // recomposed this whole function on each of those frames — the sleeve, the
    // credits, both panels and the controls, just to move a few of them. Layout
    // and draw lambdas call it where they place or paint; composition only asks
    // the thresholds below, each of which changes once per collapse.
    val p: () -> Float = {
        val queueOwnsCollapse = !lyricsOpen &&
            (queueOpen || queueDragging || queueSlide.floatValue > 0.001f)
        if (queueOwnsCollapse) queueSlide.floatValue else animatedCollapse.value
    }
    val collapseStarted by remember { derivedStateOf { p() > 0f } }
    val collapseAtRest by remember { derivedStateOf { p() == 0f } }
    val collapsePastSettling by remember { derivedStateOf { p() >= 0.01f } }
    val collapsePastHalf by remember { derivedStateOf { p() >= 0.5f } }
    val collapseAlmostDone by remember { derivedStateOf { p() >= 0.999f } }
    val collapseDone by remember { derivedStateOf { p() >= 1f } }
    val queueShowing by remember { derivedStateOf { queueSlide.floatValue > 0.01f } }

    // Whether the sleeve has finished getting out of the way, and how far the
    // panel that replaces it has faded up since.
    //
    // The lyric sheet and the queue list are the two most expensive things this
    // screen can compose — measuring every line of a song, or building a lazy
    // list with drag-reorder state per row — and both used to be composed on
    // the frame the panel was asked for, which is the frame the 420ms collapse
    // above starts on. That put the single heaviest composition of the whole
    // screen directly on top of the one animation the eye is following, and it
    // read as the open stuttering.
    //
    // Held back until [p] has actually arrived, the expensive frame lands while
    // nothing is moving, where a dropped frame costs nothing to look at, and
    // the panel then fades up on its own short curve. The open is a little
    // longer end to end and visibly smoother for it.
    //
    // Declared out here rather than beside either panel on purpose: an
    // [animateFloatAsState] created at the moment its target becomes true is
    // created *at* that target and has nothing left to animate. Living above
    // both panels, this one is already at 0 when they mount.
    //
    // Followed off the snapshot rather than handed a target in composition:
    // read here, [collapseDone] recomposed this whole screen on the first frame
    // of every close — a sleeve already moving, and the heaviest pass this
    // player has, landing on its second frame.
    val panelFade = remember {
        // Already up for a player opened onto a panel, as the animated value
        // this replaces started at its first target.
        Animatable(if (Snapshot.withoutReadObservation { collapseDone }) 1f else 0f)
    }
    LaunchedEffect(Unit) {
        snapshotFlow { collapseDone }.collectLatest { settled ->
            panelFade.animateTo(
                if (settled) 1f else 0f,
                tween(durationMillis = 200, easing = FastOutSlowInEasing),
            )
        }
    }
    val fullBleedArt by PlayerSettings.fullBleedArtwork.collectAsStateWithLifecycle()
    val spotifyCanvasOnPhone = canvas?.source == CanvasSource.SPOTIFY &&
        playerFillsWindow(windowWidth)
    val heroMode = false

    // Whether there's a still image to blow out — a placeholder tile is a card
    // or it is nothing, and going full-bleed with one would just tint the top
    // third of the screen.
    //
    // Keyed on the artwork rather than on the track, because that is what it
    // actually describes and because only Coil can set it back to true. Two
    // tracks off one album share a cover, so skipping between them leaves the
    // request below byte-identical: the painter keeps the Success it already
    // had and never re-emits, so the `onState` that is the sole writer here
    // never fires again. Keyed on the cover there is nothing to reset: the
    // bitmap really is still loaded, so the state stays true.
    val art = rememberPlayerArtwork(remoteArt)
    // Sticky, unlike [PlayerArtwork.loaded]: the banner is the shape of the player rather
    // than a property of the track in it. Waiting on each new cover would
    // collapse the banner into a card and blow it back out on every skip —
    // twice the length of the whole screen's worth of movement for a change the
    // artwork itself already announces. The frame stays; the cover arrives in
    // it, fading in as Coil fades in everywhere else.
    //
    // Latched off the clip as well as the still art, for a cover that never
    // arrives at all and leaves the banner standing on the clip alone: the clip
    // gives its frame up and takes it back every time the app leaves the screen,
    // and a banner that answered only to that would collapse behind the user's
    // back and blow itself out again in front of them on the way in.
    //
    // Carried across opens too — see [lastHeroSettled]. Settling afresh on
    // every open would be the card visibly growing into the banner each time.
    var heroSettled by remember { mutableStateOf(lastHeroSettled) }
    // Listened for rather than keyed on. As keys, a clip's first frame — which
    // can land in the middle of the sleeve coming back out of a panel —
    // recomposed this whole screen to run a block that, every time after the
    // first, had nothing left to do.
    LaunchedEffect(art, canvasRenderedState) {
        if (heroSettled) return@LaunchedEffect
        snapshotFlow { art.loaded || canvasRenderedState.value }.first { it }
        heroSettled = true
        lastHeroSettled = true
    }
    // The clip that gets the banner, if any. Hoisted because the sleeve keys
    // its opacity on exactly what is mounted here: both are decided in the same
    // composition pass, so the still art is whole again in the very frame the
    // clip goes, rather than a frame later with no artwork anywhere.
    val heroClip = canvas?.takeIf { heroMode && !collapsePastHalf }
    val spotifyCanvasFullscreen = spotifyCanvasOnPhone &&
        heroClip?.source == CanvasSource.SPOTIFY
    val spotifyCanvasPresentation = spotifyCanvasFullscreen && canvasRendered
    val canvasFirstPortrait = !spotifyCanvasFullscreen &&
        heroClip != null && canvasAspect > 0f && canvasAspect < 1f
    // The clip's player, which outlives [heroClip] by the second half of a
    // collapse: mounted from the moment the player is asked back, and let go
    // of once the sleeve has settled into the header. Faded out by the half
    // either way (see its `presentationAlpha`), so nothing on screen tells
    // the two apart — but tearing a decoder and its TextureView down at the
    // half, and building them again there on the way back, blocked the main
    // thread in the middle of the one movement the eye was following. At rest
    // it costs a frame nobody is watching; on the way back it rides the
    // composition the tap already pays for.
    //
    // Everything it is handed is worked out for this clip rather than read off
    // [heroClip], which has gone by the time it is still lingering: re-read
    // off that, its last few frames would resize the view and rebuild its
    // fade for a picture nobody can see.
    val heroClipMounted = canvas?.takeIf {
        heroMode && (!(lyricsOpen || queueOpen) || !collapseDone)
    }
    val clipFullscreen = spotifyCanvasOnPhone &&
        heroClipMounted?.source == CanvasSource.SPOTIFY
    val clipPortrait = !clipFullscreen &&
        heroClipMounted != null && canvasAspect > 0f && canvasAspect < 1f

    // The setting defaults on, restoring the five-second stand-down, but the
    // listener can keep the deck open indefinitely from Spotify integration.
    // Pausing or interacting with a continuous control suspends the countdown;
    // it starts fresh once playback/interaction resumes.
    LaunchedEffect(
        spotifyCanvasPresentation,
        spotifyCanvasControlsOpen,
        spotifyCanvasAutoHide,
        isPlaying,
        scrub.scrubbing,
        volume.dragging,
        lyricsOpen,
        queueOpen,
        mixing,
    ) {
        if (!spotifyCanvasPresentation || !spotifyCanvasControlsOpen ||
            !spotifyCanvasAutoHide || !isPlaying || scrub.scrubbing || volume.dragging ||
            lyricsOpen || queueOpen || mixing
        ) return@LaunchedEffect
        delay(SPOTIFY_CANVAS_CONTROLS_IDLE_MS)
        spotifyCanvasControlsOpen = false
    }

    // Returning from a subview, or regaining the TextureView after backgrounding,
    // is a fresh visit, so show the deck again before any optional countdown.
    LaunchedEffect(spotifyCanvasPresentation, lyricsOpen, queueOpen) {
        if (spotifyCanvasPresentation && !lyricsOpen && !queueOpen) {
            spotifyCanvasControlsOpen = true
        }
    }
    // A transition can begin while Canvas is standing alone. Restore and pin
    // the compact deck so both the outgoing and incoming song are identified;
    // normal tap/idle collapsing resumes as soon as the mix finishes.
    LaunchedEffect(spotifyCanvasPresentation, mixing) {
        if (spotifyCanvasPresentation && mixing) spotifyCanvasControlsOpen = true
    }
    // Portrait clips always use the existing artwork mesh, even if the user
    // selected the legacy backdrop for ordinary artwork.
    val artMesh = if (legacyMesh && !canvasFirstPortrait) null else
        key(song.videoId, playerBackgroundArt) {
            rememberArtworkMesh(playerBackgroundArt, if (customBackgroundUri == null) canvasFrame else null, ART_PX)
        }
    // Whether the banner is the presentation at all: full-bleed is on, and there
    // is something to blow out. The collapse is deliberately *not* part of this:
    // the sleeve goes from banner to thumbnail as one movement, rather than the
    // banner waiting on a threshold and then dissolving into a finished
    // thumbnail — see `sleeveRect` down in the layout.
    val heroT = animateFloatAsState(
        targetValue = if (
            // Latched first, so a clip coming and going isn't listened for
            // once the banner has settled — see [heroSettled].
            heroMode && (heroSettled || art.loaded || canvasRendered)
        ) 1f else 0f,
        animationSpec = tween(durationMillis = 420, easing = FastOutSlowInEasing),
        label = "heroCanvas",
    )
    val spotifyChromeAlpha by animateFloatAsState(
        targetValue = if (!spotifyCanvasPresentation || spotifyCanvasControlsOpen) 1f else 0f,
        animationSpec = tween(durationMillis = 180, easing = FastOutSlowInEasing),
        label = "spotifyCanvasChrome",
    )
    // How tall that banner is, worked out down in the layout where the sleeve's
    // own geometry is known. Zero until the first measure, which is fine: there
    // is nothing to show that early either.
    var heroHeight by remember { mutableStateOf(0.dp) }
    var playerBounds by remember { mutableStateOf(IntSize.Zero) }
    // The bottom of a top-aligned, contained clip in the full-player view.
    // Use measured pixels and the decoded display aspect, never screen constants.
    fun canvasBottom(portrait: Boolean): Dp =
        if (portrait && playerBounds.width > 0 && playerBounds.height > 0) {
            val viewAspect = playerBounds.width.toFloat() / playerBounds.height
            val videoHeight = if (canvasAspect >= viewAspect) playerBounds.width / canvasAspect
                else playerBounds.height.toFloat()
            with(density) { videoHeight.toDp() }
        } else 0.dp
    val renderedCanvasBottom = canvasBottom(canvasFirstPortrait)
    // The same for the mounted clip — see [heroClipMounted].
    val clipBottom = canvasBottom(clipPortrait)
    // Match the old hero's fade height in physical pixels, not its much larger
    // percentage of a portrait video. The mask ends at the real video bottom.
    val clipFadeFraction = if (clipBottom > 0.dp) {
        (heroHeight.value * HERO_FADE_FRACTION / clipBottom.value).coerceIn(0f, 1f)
    } else 0f
    val statusBarTop = stableStatusBarInsets().asPaddingValues().calculateTopPadding()
    // What sits between the status bar and the artwork: the drag strip. Read
    // in three places — the strip itself,
    // the scrim drawn over it and the banner's own height — which all have to
    // agree or the artwork and the credits under it move.
    val topStrip = DISMISS_STRIP_HEIGHT

    // The band of the player a vertical drag belongs to rather than to whatever
    // is under it: from the top of the artwork to the bottom of the credits, in
    // root coordinates. Everything in between is one block — the full sleeve
    // with the title and artist beneath it — and a drag on it closes the player
    // downwards and opens the queue upwards.
    //
    // Read off the layout rather than recomputed, so it stays the block's own
    // shape whatever the screen: a height-bound sleeve on a tablet, a full-bleed
    // banner on a phone.
    //
    // Only ever the *expanded* block, though. Once a panel is up the band is not
    // this pair at all but the header, worked out from the state instead — see
    // the gesture below. The two edges do travel with the sleeve as it collapses,
    // which reads like the band could simply follow them the whole way, and that
    // is exactly what went wrong: the sleeve takes [QUEUE_TRAVEL_MS] to get
    // there, and for that whole half second the queue was already listed and
    // scrollable underneath a band still lying across it. A drag on a row came
    // out as the player closing.
    //
    // Bare numbers rather than a rect: the band runs the full width of the
    // player either way, and on a height-bound sleeve the bare backdrop down
    // each side of it should close the player too — it is part of the same
    // gesture, and a hole there would be a strip the finger mysteriously
    // slides off.
    //
    // Both start at zero, which is a band with no height and so no hole at all
    // until the first layout pass. There is nothing on screen to drag then
    // either.
    var dismissBandTop by remember { mutableFloatStateOf(0f) }
    var dismissBandBottom by remember { mutableFloatStateOf(0f) }
    // The suppressing Column's own coordinates, to put a pointer's local
    // position into the same space as the two edges above.
    var dismissBandSpace by remember { mutableStateOf<LayoutCoordinates?>(null) }

    // Where the caption above the credits leads: the party for a track someone
    // else queued, the queue itself for a queue-built session, and otherwise
    // back to the album or playlist the session was started from.
    val openPlaybackOrigin: () -> Unit = {
        if (playedBy != null) {
            onListenTogether()
        } else if (song.playbackSourceType == PlaybackSourceType.QUEUE) {
            queueOpen = true
            lyricsOpen = false
            navigateToPortraitPage(2)
        } else {
            onOpenPlaybackSource()
        }
    }

    // Horizontal fling skips tracks. The portrait player hangs it on the whole
    // screen, the landscape one on the sleeve alone — the right column there is
    // full of horizontal sliders and a lyric list that should not be one stray
    // sideways drag away from changing the song.
    val skipSwipeGesture = Modifier.pointerInput(showAudioPipeline, showCast, panelScrolling, controlsLocked) {
        if (showAudioPipeline || showCast || panelScrolling) return@pointerInput
        var total = 0f
        detectHorizontalDragGestures(
            onDragStart = { total = 0f },
            onDragCancel = { setSwipeOffset(0f) },
            onDragEnd = {
                // The same two buzzes the transport glyphs give, so swiping the
                // sleeve and tapping skip feel like one gesture with two
                // spellings.
                val crossed = total <= -swipeThreshold || total >= swipeThreshold
                when {
                    // Still tracks the finger and still springs back, so the
                    // sleeve does not feel dead — it just says why it did not
                    // move on.
                    controlsLocked -> if (crossed) onBlockedControl()
                    total <= -swipeThreshold -> {
                        haptics.play(Haptic.SkipNext)
                        onNext()
                    }
                    total >= swipeThreshold -> {
                        haptics.play(Haptic.SkipPrevious)
                        onPrevious()
                    }
                }
                setSwipeOffset(0f)
            },
            onHorizontalDrag = { _, delta ->
                total += delta
                // Damped: it's a hint, not a drag-to-position.
                setSwipeOffset(total * 0.35f)
            },
        )
    }

    // The scrubber's two halves, shared by both layouts so a drop point is held
    // the same way in each — see [PlayerScrub.pendingSeek].
    val onScrub: (Float) -> Unit = scrub::drag
    val onScrubFinished: () -> Unit = {
        // On release only. Ticking the whole way along the bar turns a scrub
        // into a rattle, and the beat that matters is the one that says where
        // the playhead landed.
        haptics.play(Haptic.Select)
        scrub.release(onSeekFraction)
    }
    val onVolumeChange: (Float) -> Unit = volume::drag
    val onVolumeChangeFinished: () -> Unit = volume::release

    // Lyrics, output and queue, with the output name under them — the row both
    // layouts end on, and the only thing in the landscape player's left column
    // besides the sleeve.
    val playerActions: @Composable () -> Unit = {
        PlayerActionRow(
            lyricsOpen = lyricsOpen,
            queueOpen = queueOpen,
            shuffleEnabled = shuffleEnabled,
            repeatMode = repeatMode,
            autoplayEnabled = autoplayEnabled,
            onToggleLyrics = toggleLyrics,
            onToggleQueue = toggleQueue,
            onToggleShuffle = onToggleShuffle,
            onCycleRepeat = onCycleRepeat,
            onToggleAutoplay = onToggleAutoplay,
            onOpenOutput = openAudioOutput,
            onListenTogether = onListenTogether,
            onOpenListenTogetherMembers = openListenTogetherMembers,
        )
        // Keep the current output caption visible in every state.
        Spacer(Modifier.height(8.dp))
        Box(
            modifier = Modifier.fillMaxWidth().height(20.dp),
            contentAlignment = Alignment.TopCenter,
        ) {
            OutputCaption(
                accountName = accountName,
                onOpenOutput = openAudioOutput,
                onOpenMembers = openListenTogetherMembers,
            )
        }
    }

    // The drawers and dialogs the player raises over itself. Mounted by
    // whichever layout is on screen — they are overlays over the player, not
    // part of either shape of it.
    val playerOverlays: @Composable () -> Unit = {
        if (showAudioOutput) {
            AudioOutputSheet(
                hazeState = playerHaze,
                accountName = accountName,
                onDismiss = { showAudioOutput = false },
                onOpenPipeline = { showAudioPipeline = true },
                onOpenCast = { showCast = true },
            )
        }
        if (showLyricsProviders) {
            LyricsProviderSheet(
                hazeState = playerHaze,
                currentSource = lyricsSource,
                states = lyricsProviderStates,
                onSelect = onSelectLyricsProvider,
                onDismiss = { showLyricsProviders = false },
            )
        }
        if (showAudioPipeline) {
            AudioPipelineDialog(
                hazeState = playerHaze,
                isPlaying = isPlaying,
                onDismiss = { showAudioPipeline = false },
            )
        }
        if (showCast) {
            PlayerPlatform.host.CastDialog(
                hazeState = playerHaze,
                onDismiss = { showCast = false },
            )
        }
        if (showListenTogetherMembers) {
            ListenTogetherMembersSheet(
                hazeState = playerHaze,
                onDismiss = { showListenTogetherMembers = false },
                onManage = {
                    showListenTogetherMembers = false
                    onListenTogether()
                },
            )
        }
        if (lyricsOffsetOpen) {
            LyricsOffsetSheet(
                hazeState = playerHaze,
                onDismiss = onDismissLyricsOffset,
            )
        }
        lyricsShare?.let { request ->
            PlayerPlatform.host.LyricsShareSheet(
                hazeState = playerHaze,
                request = request,
                onDismiss = { lyricsShare = null },
            )
        }
    }

    // A landscape window — a tablet, or a phone on its side — takes an entirely
    // different shape from the portrait player below: two columns rather than
    // one, see [landscapePlayerAvailable] and [LandscapePlayerLayout].
    //
    // A separate branch rather than something woven into the layout below:
    // the portrait player's collapsing sleeve, hero banner and vertical drag
    // gesture exist to let one tall column be the player, the lyrics and the
    // queue in turn, and in landscape none of them has anything to do — the
    // sleeve never has to get out of anything's way.
    LaunchedEffect(playerPagerState.settledPage, landscape) {
        if (!landscape) {
            val settled = playerPagerState.settledPage
            val wantLyrics = settled == 1
            val wantQueue = settled == 2
            if (lyricsOpen != wantLyrics) lyricsOpen = wantLyrics
            if (queueOpen != wantQueue) queueOpen = wantQueue
            if (wantLyrics) lyricsControlsOpen = true
            if (wantQueue) queueControlsOpen = true
        }
    }
    // The full player keeps an artwork-derived blur behind its cover and
    // controls. On small devices it is prepared at thumbnail size off-thread.
    val tabletArtworkBackdrop = tabletSizedPlayer(windowWidth)
    // Owned by the song-level player composition, not by any one screen state.
    // Opening lyrics/queue, and rotating into or out of landscape, therefore
    // reuse the same tiny pre-blurred bitmap instead of running a screen-sized
    // effect.
    val fullArtworkBlurImage = rememberFullArtworkBlurImage(
        imageUrl = playerBackgroundArt,
        artPx = ART_PX,
        prepare = true,
    )
    // One movable Image node, not two backdrop call sites. Compose carries it
    // between the portrait and landscape players; only the cached bitmap
    // changes when the artwork preparation above completes for another song.
    val currentFullArtworkBlurImage = rememberUpdatedState(fullArtworkBlurImage)
    val currentArtworkTint = rememberUpdatedState(artworkTint)
    val fullArtworkBlurContent = remember {
        movableContentOf<Modifier> { backdropModifier ->
            FullArtworkBlurBackdrop(
                image = currentFullArtworkBlurImage.value,
                fallback = FallbackBackdrop,
                modifier = backdropModifier,
            )
        }
    }

    // Docking into the mini player — see [PlayerDock]. Both shapes of the
    // player take part: the portrait sleeve morphs into the cover (see the
    // sleeve), the landscape one is carried and scaled onto it (see
    // [landscapeDockPose]).
    val dock = LocalPlayerDock.current
    if (dock != null) {
        // Attached on first placement below rather than here: until then the
        // sheet's window may not have drawn anything, and the mini player's
        // cover is the only artwork on screen.
        DisposableEffect(dock) {
            onDispose { dock.attached = false }
        }
    }
    val dockFrame = remember { DockFrame() }
    // 1 with the player fully open, falling to 0 as the sheet reaches the mini
    // player. Held at 1 — the player exactly as it always was — with no dock,
    // no cover to dock into, or before the sheet's first placement has told
    // this where on screen it is.
    //
    // The sheet's fraction is read first and always, whatever comes of it: the
    // layout and draw blocks calling this are re-run only for the state they
    // read, and one that bailed out before reading it would never hear the
    // sheet move.
    val dockT: () -> Float = {
        if (dock == null) {
            1f
        } else {
            val open = dock.openFraction()
            if (dockFrame.anchor != null && dock.hasMiniArt()) open else 1f
        }
    }
    val docking: () -> Boolean = { dockT() < 1f }
    // The same, for composition: derived, so it recomposes the player twice a
    // trip — as the sheet leaves fully open and as it gets back — rather than
    // on each frame between.
    //
    // What it is for: a clip decoding behind the player while the artwork is
    // flying is work nobody can see — the player is fading out round it — and
    // it was costing frames of exactly the movement the eye is on. Paused for
    // the trip, as for the collapse into the lyrics or the queue; a paused
    // clip keeps its last frame, so nothing blinks.
    val dockMoving by remember { derivedStateOf { docking() } }
    // The rest of the player gets out of the way a little ahead of the artwork,
    // so the cover lands on the bar rather than on a ghost of the player.
    val dockFade: () -> Float = { ((dockT() - DOCK_FADE_LEAD) / (1f - DOCK_FADE_LEAD)).coerceIn(0f, 1f) }
    // The sleeve, drawn over the faded player while it docks — see the sleeve.
    val sleeveLayer = rememberGraphicsLayer()

    // The player's own end of the docking, for whichever shape it takes: where
    // it sits on screen, the fade, and the artwork drawn over that fade.
    val dockHost: Modifier = Modifier
        .then(
            if (dock != null) {
                Modifier.onGloballyPositioned { coordinates ->
                    dockFrame.host = coordinates
                    // Where the player would be fully open, on screen: its
                    // position now, less the sheet's offset that placed it
                    // there. Constant for the life of the sheet, and that
                    // plus the offset of any later frame is where the
                    // player is in that frame.
                    //
                    // Measured once, and again only if the player's size
                    // changes: this is called on every frame the sheet
                    // moves, with the same answer each time. Measuring it
                    // each time also walked the artwork back and forth by a
                    // pixel, the sheet rounding its offset its own way.
                    if (dockFrame.anchor != null && dockFrame.anchorFor == coordinates.size) {
                        return@onGloballyPositioned
                    }
                    val offset = dock.offset() ?: return@onGloballyPositioned
                    dockFrame.anchorFor = coordinates.size
                    dockFrame.anchor = coordinates.positionOnScreen() - Offset(0f, offset.toInt().toFloat())
                    if (!dock.attached) dock.attached = true
                }
            } else {
                Modifier
            },
        )
        // Outside the fade below, so the artwork is the one thing on the
        // player that doesn't fade on its way to the bar. Drawn on top of
        // everything while it travels, as the one thing still moving.
        .drawWithContent {
            drawContent()
            if (docking()) {
                translate(dockFrame.portalLeft, dockFrame.portalTop) {
                    val portalScale = dockFrame.portalScale
                    scale(portalScale, portalScale, pivot = Offset.Zero) { drawLayer(sleeveLayer) }
                }
            }
        }
        // Never quite zero while docking. A layer at alpha 0 is skipped
        // outright, children and all — and the sleeve records itself for
        // the draw above from inside it, so for the last stretch of the
        // way home the cover went on being drawn from a stale recording,
        // bigger and higher than the bar's. One step of 255 is nothing to
        // look at and keeps the subtree drawing.
        .graphicsLayer { alpha = if (docking()) dockFade().coerceAtLeast(DOCK_FADE_FLOOR) else 1f }

    // Every secondary line and glyph in the player — artist, timestamps,
    // quality badge, the lyrics/output/queue row — reads this rather than a
    // fixed white, see [LocalPlayerTint].
    // Back to plain white while a Spotify Canvas fills the screen: the video
    // is the backdrop then, not the sleeve the tint was read from.
    val playerTint by animateColorAsState(
        targetValue = if (spotifyCanvasPresentation) Color.White else artworkTint,
        animationSpec = tween(durationMillis = 360, easing = FastOutSlowInEasing),
        label = "playerTint",
    )
    CompositionLocalProvider(LocalPlayerTint provides playerTint) {
        if (landscape) {
            // Paused always wins outright over a scrub in progress — see
            // [ARTWORK_PAUSE_SHRINK_SCALE].
            val landscapeArtScale by animateFloatAsState(
                targetValue = when {
                    !isPlaying -> ARTWORK_PAUSE_SHRINK_SCALE
                    scrub.scrubbing -> ARTWORK_DRAG_SHRINK_SCALE
                    else -> ARTWORK_EXPANDED_SCALE
                },
                animationSpec = tween(durationMillis = ARTWORK_SCALE_DURATION_MS, easing = ArtworkScaleEasing),
                label = "landscapeArtworkScale",
            )
            val versionAligning by PlayerSettings.versionAlignmentInProgress.collectAsStateWithLifecycle()
            val transitionWindow by PlayerSettings.smartTransitionWindow.collectAsStateWithLifecycle()
            val panelOpen = lyricsOpen || queueOpen

            // Where the sleeve is drawn this frame on its way to or from the mini
            // player's cover, or null when it can't be worked out.
            //
            // Unlike the portrait sleeve, this one keeps its layout and is carried:
            // it is square and so is the cover, so a move and a scale take it the
            // whole way, with nothing about the picture's crop to re-lay out. It
            // rides as much of the sheet's travel as it can without passing the
            // cover — the same share, for the same reason, as the portrait
            // sleeve's `dockRide`.
            fun landscapeDockPose(): LandscapeDockPose? {
                if (dock == null) return null
                val t = dockT()
                val mini = dock.miniArtOnScreen() ?: return null
                val anchor = dockFrame.anchor ?: return null
                val host = dockFrame.host?.takeIf { it.isAttached } ?: return null
                val sleeve = dockFrame.landscapeArt?.takeIf { it.isAttached } ?: return null
                val offset = (dock.offset() ?: return null).toInt().toFloat()
                val travel = dock.sheetTravel.takeIf { it > 0f } ?: return null
                if (sleeve.size.width <= 0) return null
                val open = Rect(
                    offset = anchor + host.localPositionOf(sleeve, Offset.Zero),
                    size = Size(sleeve.size.width.toFloat(), sleeve.size.height.toFloat()),
                )
                val ride = ((mini.top - open.top) / travel).coerceIn(0f, 1f)
                val rect = lerp(mini, open.translate(0f, offset * ride), t)
                // In the player's own pixels, where it sits this frame.
                return LandscapeDockPose(
                    left = rect.left - anchor.x,
                    top = rect.top - anchor.y - offset,
                    scale = rect.width / open.width,
                )
            }
            // The sleeve's corner as laid out, rounding off into the cover's as it
            // lands. Laid out at full size and drawn scaled, so asked for as the
            // radius that comes out right once it has been scaled.
            val landscapeArtShape: () -> Shape = {
                val t = dockT()
                if (dock == null || t >= 1f) {
                    dockFrame.cornerShape(LANDSCAPE_ART_CORNER)
                } else {
                    val scale = landscapeDockPose()?.scale?.takeIf { it > 0f } ?: 1f
                    dockFrame.cornerShape(lerp(dock.miniArtCorner(), LANDSCAPE_ART_CORNER, t) / scale)
                }
            }

            Box(modifier = modifier.fillMaxSize().then(dockHost)) {
                LandscapePlayerLayout(
                    pane = when {
                        lyricsOpen -> PlayerPane.Lyrics
                        queueOpen -> PlayerPane.Queue
                        else -> PlayerPane.Main
                    },
                    background = { backgroundModifier ->
                        val landscapeHasCover = customBackgroundUri?.isNotBlank() == true || remoteArt != null
                        Box(backgroundModifier.hazeSource(playerHaze).background(Color.Black)) {
                            if (landscapeHasCover) {
                                AsyncImage(
                                    model = customBackgroundUri?.takeIf(String::isNotBlank) ?: art.request,
                                    contentDescription = null,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .graphicsLayer { alpha = 0.44f },
                                )
                                Box(
                                    Modifier
                                        .fillMaxSize()
                                        .background(
                                            Brush.verticalGradient(
                                                0f to Color.Black.copy(alpha = 0.46f),
                                                0.45f to Color.Black.copy(alpha = 0.56f),
                                                1f to Color.Black.copy(alpha = 0.80f),
                                            ),
                                        ),
                                )
                            } else {
                                fullArtworkBlurContent(Modifier.fillMaxSize())
                            }
                        }
                    },
                    artwork = { artworkModifier ->
                        LandscapeArtwork(
                            artRequest = art.request,
                            artLoaded = art.loaded,
                            onArtState = art::onState,
                            canvas = canvas,
                            canvasRendered = canvasRendered,
                            isPlaying = isPlaying,
                            onCanvasRenderedChange = { canvasRendered = it },
                            // A clip decoding behind a player on its way to the
                            // bar is work nobody sees — see [dockMoving].
                            pausedForTransition = dockMoving,
                            sleeveShape = landscapeArtShape,
                            // Let go of on the way to the mini player, whose
                            // cover sits flat in its bar.
                            shadowFraction = dockT,
                            modifier = artworkModifier
                                .then(
                                    if (dock != null) {
                                        Modifier.onGloballyPositioned { dockFrame.landscapeArt = it }
                                    } else {
                                        Modifier
                                    },
                                )
                                // While it docks the sleeve is drawn by the player
                                // itself, over everything and outside the player's
                                // fade — see [dockHost] — at the place and size
                                // [landscapeDockPose] gives it.
                                .drawWithContent {
                                    val pose = if (docking()) landscapeDockPose() else null
                                    if (pose != null) {
                                        dockFrame.portalLeft = pose.left
                                        dockFrame.portalTop = pose.top
                                        dockFrame.portalScale = pose.scale
                                        sleeveLayer.record { this@drawWithContent.drawContent() }
                                    } else {
                                        if (docking()) {
                                            // Nowhere to fly to this frame: the
                                            // portal draws nothing rather than a
                                            // stale copy.
                                            dockFrame.portalScale = 0f
                                        }
                                        drawContent()
                                    }
                                }
                                .then(skipSwipeGesture)
                                .graphicsLayer {
                                    // The paused shrink and the swipe nudge are
                                    // let go of on the way, as the portrait
                                    // sleeve's are: the cover does neither.
                                    val t = dockT()
                                    val scale = if (t >= 1f) landscapeArtScale else 1f + (landscapeArtScale - 1f) * t
                                    scaleX = scale
                                    scaleY = scale
                                    translationX = if (t >= 1f) swipeSettle.value else swipeSettle.value * t
                                }
                                // With a panel up the sleeve is the way back to
                                // the player, as the portrait thumbnail is.
                                .clickable(
                                    enabled = panelOpen,
                                    interactionSource = remember { MutableInteractionSource() },
                                    indication = null,
                                ) {
                                    queueOpen = false
                                    closeLyrics()
                                },
                        ) {
                            // The stats belong to the player, not to the sleeve, so
                            // they leave it along with the rest of the player.
                            SleeveNerdStats(
                                song = song,
                                modifier = Modifier
                                    .align(Alignment.BottomCenter)
                                    .padding(horizontal = 10.dp, vertical = 8.dp)
                                    // Faded with the player rather than flown with
                                    // the sleeve: the cover in the bar has none.
                                    .graphicsLayer { alpha = if (panelOpen) 0f else dockFade() },
                            )
                        }
                    },
                    actions = playerActions,
                    mainPane = { compact ->
                        LandscapeMainPane(
                            compact = compact,
                            caption = if (hideSongStatus) null else playbackOriginText(song, playedBy),
                            onOpenCaption = openPlaybackOrigin,
                            credits = {
                                LandscapeCredits(
                                    song = song,
                                    signedIn = signedIn,
                                    likeStatus = likeStatus,
                                    showRevertCue = showRevertCue,
                                    onToggleLike = onToggleLike,
                                    onOpenMenu = onOpenMenu,
                                    onOpenAlbum = onOpenAlbum,
                                    onOpenArtist = onOpenArtist,
                                )
                            },
                            lyricStrip = if (syncedLyricsEnabled && showSeekTrackLyrics) {
                                {
                                    CurrentLyricStrip(
                                        lines = lyricsTranslation.displayedLyrics,
                                        trackKey = song.videoId,
                                        playhead = lyricsPlayhead,
                                        isPlaying = isPlaying && position.advancing,
                                        durationMs = durationMs,
                                        lyricsUnavailable = lyricsUnavailable,
                                        loadingText = lyricsLoadingText,
                                        onClick = openLyrics,
                                    )
                                }
                            } else {
                                null
                            },
                            scrubber = {
                                PlayerScrubber(
                                    shown = shown,
                                    durationMs = durationMs,
                                    loading = versionAligning || audioVersionSwitching,
                                    mixing = mixing && !scrub.scrubbing,
                                    transitionWindow = transitionWindow
                                        ?.takeIf { !scrub.scrubbing && it.end > it.start }
                                        ?.let { it.start..it.end },
                                    onScrub = onScrub,
                                    onScrubFinished = onScrubFinished,
                                )
                            },
                            transport = {
                                TransportRow(
                                    isPlaying = isPlaying,
                                    isLoading = isLoading || audioVersionSwitching,
                                    previousEnabled = !controlsLocked &&
                                        (hasPrevious || pastRestartPoint),
                                    nextEnabled = !controlsLocked && hasNext,
                                    onPrevious = onPrevious,
                                    onPlayPause = onPlayPause,
                                    onNext = onNext,
                                    compact = compact,
                                )
                            },
                            volume = if (hideVolumeBar) {
                                null
                            } else {
                                {
                                    VolumeRow(
                                        value = { volume.level.value },
                                        onValueChange = onVolumeChange,
                                        onValueChangeFinished = onVolumeChangeFinished,
                                    )
                                }
                            },
                        )
                    },
                    lyricsPane = {
                        LandscapeLyricsPane(
                            hasLyrics = lyricsTranslation.displayedLyrics.isNotEmpty(),
                            placeholder = if (lyricsUnavailable) {
                                stringResource(Res.string.lyrics_not_available)
                            } else {
                                lyricsLoadingText
                            },
                            status = lyricsTranslation.status,
                            onStatusClick = { showLyricsProviders = true },
                            picking = lyricPicker.picking,
                            pickBar = {
                                LyricsPickBar(
                                    shareEnabled = lyricPicker.picks.isNotEmpty() &&
                                        !lyricPicker.overBudget,
                                    onCancel = lyricPicker.cancel,
                                    onShare = lyricPicker.share,
                                )
                            },
                            romanizationToggle = {
                                RomanizationToggleButton(
                                    state = lyricsTranslation.romanizationState,
                                    showingRomanization = lyricsTranslation.showingRomanization,
                                    enabled = !lyrics.isNullOrEmpty(),
                                    onClick = lyricsTranslation.toggleRomanization,
                                )
                            },
                            translationToggle = {
                                TranslationToggleButton(
                                    state = lyricsTranslation.translationState,
                                    showingTranslation = lyricsTranslation.showingTranslation,
                                    enabled = !lyrics.isNullOrEmpty(),
                                    onClick = lyricsTranslation.toggleTranslation,
                                )
                            },
                        ) { panelModifier ->
                            LyricsTranslationMotion(
                                trigger = lyricsTranslation.transition,
                                reduceMotion = lyricsTranslation.reduceMotion,
                                modifier = panelModifier,
                            ) { particleProgress ->
                                // [controlsOpen] is a constant `true`: that flag
                                // exists because the portrait player hides its
                                // transport behind the lyrics and needs a tap to
                                // bring it back. Here there is nothing hidden for
                                // a tap to reveal, and leaving the reveal gesture
                                // armed would only eat taps meant for the lines.
                                LyricsPanel(
                                    lines = lyrics.orEmpty(),
                                    subLines = lyricsTranslation.subLines,
                                    trackKey = song.videoId,
                                    playhead = lyricsPlayhead,
                                    looking = !lyricsUnavailable,
                                    isPlaying = isPlaying && position.advancing,
                                    onSeekToLine = seekToLyric,
                                    controlsOpen = true,
                                    onRevealControls = {},
                                    onHideControls = {},
                                    translationProgress = particleProgress,
                                    canPick = lyricsShareEnabled,
                                    picking = lyricPicker.picking,
                                    picked = lyricPicker.picks,
                                    onPickLine = lyricPicker.pick,
                                    onTogglePick = lyricPicker.toggle,
                                    modifier = Modifier.fillMaxSize(),
                                )
                            }
                        }
                    },
                    queuePane = {
                        InlineQueue(
                            queue = queue,
                            currentIndex = queueIndex,
                            autoplayEnabled = autoplayEnabled,
                            controlsLocked = controlsLocked,
                            onJumpTo = onJumpTo,
                            onRemove = onRemoveFromQueue,
                            onMove = onMoveInQueue,
                            onClear = onClearQueue,
                            onDragActiveChange = onQueueDragActiveChange,
                            modifier = Modifier.fillMaxSize(),
                        )
                    },
                )
                playerOverlays()
            }
        } else {
            val portraitArtPausedScale by animateFloatAsState(
                targetValue = if (isPlaying) 1f else 0.90f,
                animationSpec = tween(durationMillis = ARTWORK_SCALE_DURATION_MS, easing = ArtworkScaleEasing),
                label = "portraitArtPausedScale",
            )
            val versionAligning by PlayerSettings.versionAlignmentInProgress.collectAsStateWithLifecycle()
            val versionSwitching = versionAligning || audioVersionSwitching
            val transitionWindow by PlayerSettings.smartTransitionWindow.collectAsStateWithLifecycle()
            fun portraitDockPose(): LandscapeDockPose? {
                if (dock == null || playerPagerState.currentPage != 0) return null
                val t = dockT()
                val mini = dock.miniArtOnScreen() ?: return null
                val anchor = dockFrame.anchor ?: return null
                val host = dockFrame.host?.takeIf { it.isAttached } ?: return null
                val sleeve = dockFrame.landscapeArt?.takeIf { it.isAttached } ?: return null
                val offset = (dock.offset() ?: return null).toInt().toFloat()
                val travel = dock.sheetTravel.takeIf { it > 0f } ?: return null
                if (sleeve.size.width <= 0) return null
                val open = Rect(
                    offset = anchor + host.localPositionOf(sleeve, Offset.Zero),
                    size = Size(sleeve.size.width.toFloat(), sleeve.size.height.toFloat()),
                )
                val ride = ((mini.top - open.top) / travel).coerceIn(0f, 1f)
                val rect = lerp(mini, open.translate(0f, offset * ride), t)
                return LandscapeDockPose(
                    left = rect.left - anchor.x,
                    top = rect.top - anchor.y - offset,
                    scale = rect.width / open.width,
                )
            }
            val portraitArtShape: () -> Shape = {
                val t = dockT()
                if (dock == null || t >= 1f) {
                    RectangleShape
                } else {
                    val scale = portraitDockPose()?.scale?.takeIf { it > 0f } ?: 1f
                    dockFrame.cornerShape(lerp(dock.miniArtCorner(), 0.dp, t) / scale)
                }
            }

            Box(
                modifier = modifier
                    .fillMaxSize()
                    .onSizeChanged { playerBounds = it }
                    .then(dockHost)
                    .background(Color.Black),
            ) {
                val hasCoverArt = customBackgroundUri?.isNotBlank() == true || remoteArt != null
                if (hasCoverArt) {
                    AsyncImage(
                        model = customBackgroundUri?.takeIf(String::isNotBlank) ?: art.request,
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxSize()
                            .graphicsLayer { alpha = 0.56f },
                    )
                    Box(
                        Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    0f to Color.Black.copy(alpha = 0.40f),
                                    0.48f to Color.Black.copy(alpha = 0.54f),
                                    1f to Color.Black.copy(alpha = 0.90f),
                                ),
                            ),
                    )
                } else {
                    val fullArtworkBackdropAlpha by animateFloatAsState(
                        targetValue = if (fullArtworkBlurImage != null) 1f else 0f,
                        animationSpec = tween(durationMillis = 360, easing = FastOutSlowInEasing),
                        label = "fullArtworkBackdropCrossfade",
                    )
                    fullArtworkBlurContent(
                        Modifier
                            .fillMaxSize()
                            .graphicsLayer { alpha = fullArtworkBackdropAlpha },
                    )
                }

                // Subtle giant Zune watermark near the foot of the Now Playing tab
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .fillMaxWidth()
                        .padding(start = 10.dp, end = 10.dp, bottom = 74.dp)
                        .clipToBounds()
                        .graphicsLayer {
                            val dist = abs(playerPagerState.currentPage + playerPagerState.currentPageOffsetFraction)
                            alpha = (1f - dist).coerceIn(0f, 1f)
                        },
                ) {
                    Column {
                        Text(
                            text = song.artist.uppercase(),
                            style = MaterialTheme.typography.displayLarge.copy(
                                fontSize = 42.sp,
                                lineHeight = 42.sp,
                                fontWeight = FontWeight.Black,
                                letterSpacing = (-1.2).sp,
                            ),
                            color = Color.White.copy(alpha = 0.08f),
                            maxLines = 1,
                            softWrap = false,
                        )
                        val wmAlbum = song.albumName?.takeIf { it.isNotBlank() }
                        if (wmAlbum != null) {
                            Text(
                                text = wmAlbum.uppercase(),
                                style = MaterialTheme.typography.displayMedium.copy(
                                    fontSize = 32.sp,
                                    lineHeight = 32.sp,
                                    fontWeight = FontWeight.Light,
                                    letterSpacing = (-0.8).sp,
                                ),
                                color = Color.White.copy(alpha = 0.07f),
                                maxLines = 1,
                                softWrap = false,
                            )
                        }
                    }
                }

                val currentPage = playerPagerState.currentPage
                val lyricsShareGlyphVisible = currentPage == 1 && lyricsShareEnabled &&
                    !lyrics.isNullOrEmpty() && !lyricPicker.picking

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .windowInsetsPadding(stableStatusBarInsets())
                        .navigationBarsPadding(),
                ) {
                    NowPlayingTopBar(
                        accountName = accountName,
                        playedBy = playedBy,
                        hideSongStatus = hideSongStatus,
                        showRevertCue = showRevertCue,
                        pickingLyrics = currentPage == 1 && lyricPicker.picking,
                        canShareLyrics = lyricsShareGlyphVisible,
                        onDismiss = onDismiss,
                        onShareLyrics = lyricPicker.beginPicking,
                        onCancelPick = lyricPicker.cancel,
                        onOpenMenu = onOpenMenu,
                    )

                    NowPlayingPivotHeader(
                        pagerState = playerPagerState,
                        tabs = listOf("now playing", "lyrics", "up next"),
                        onSelectTab = navigateToPortraitPage,
                    )

                    HorizontalPager(
                        state = playerPagerState,
                        beyondViewportPageCount = 1,
                        userScrollEnabled = !lyricPicker.picking && !queueDragging && !scrub.scrubbing,
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth(),
                    ) { pageIndex ->
                        when (pageIndex) {
                            0 -> {
                                // Main Now Playing page matching the reference screenshot layout
                                Column(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(horizontal = 24.dp),
                                ) {
                                    BoxWithConstraints(
                                        modifier = Modifier
                                            .weight(1f)
                                            .widthIn(max = PLAYER_MAX_WIDTH)
                                            .fillMaxWidth()
                                            .padding(vertical = 8.dp),
                                        contentAlignment = Alignment.Center,
                                    ) {
                                        val artSide = minOf(maxWidth * 0.78f, maxHeight * 0.88f).coerceAtLeast(96.dp)
                                        Box(
                                            modifier = Modifier
                                                .size(artSide)
                                                .then(
                                                    if (dock != null) {
                                                        Modifier.onGloballyPositioned { dockFrame.landscapeArt = it }
                                                    } else {
                                                        Modifier
                                                    },
                                                )
                                                .drawWithContent {
                                                    val pose = if (docking()) portraitDockPose() else null
                                                    if (pose != null) {
                                                        dockFrame.portalLeft = pose.left
                                                        dockFrame.portalTop = pose.top
                                                        dockFrame.portalScale = pose.scale
                                                        sleeveLayer.record { this@drawWithContent.drawContent() }
                                                    } else {
                                                        if (docking()) dockFrame.portalScale = 0f
                                                        drawContent()
                                                    }
                                                }
                                                .graphicsLayer {
                                                    val t = dockT()
                                                    val scale = if (t >= 1f) portraitArtPausedScale else 1f + (portraitArtPausedScale - 1f) * t
                                                    scaleX = scale
                                                    scaleY = scale
                                                    shape = portraitArtShape()
                                                    clip = true
                                                    shadowElevation = if (art.loaded) 14.dp.toPx() * t else 0f
                                                }
                                                .background(if (art.loaded || canvasRendered) Color.Transparent else Color.White.copy(alpha = 0.08f)),
                                            contentAlignment = Alignment.Center,
                                        ) {
                                            if (!art.loaded && !canvasRendered) {
                                                Icon(
                                                    imageVector = BitChordIcons.MusicNote,
                                                    contentDescription = null,
                                                    tint = Color.White.copy(alpha = 0.35f),
                                                    modifier = Modifier.size(40.dp),
                                                )
                                            }
                                            AsyncImage(
                                                model = art.request,
                                                contentDescription = null,
                                                contentScale = ContentScale.Crop,
                                                onState = art::onState,
                                                modifier = Modifier
                                                    .fillMaxSize()
                                                    .drawWithContent { if (art.loaded || !canvasRendered) drawContent() },
                                            )
                                            if ((videoModeActive || song.isVideo) && canvas != null) {
                                                WhileShown({ playerPagerState.currentPage == 0 }) {
                                                    CanvasArtworkPlayer(
                                                        canvas = canvas,
                                                        isPlaying = isPlaying,
                                                        pausedForTransition = playerPagerState.currentPage != 0 || dockMoving,
                                                        onRenderedChanged = { canvasRendered = it },
                                                        modifier = Modifier.fillMaxSize(),
                                                    )
                                                }
                                            }
                                            SleeveNerdStats(
                                                song = song,
                                                modifier = Modifier
                                                    .align(Alignment.BottomCenter)
                                                    .padding(horizontal = 10.dp, vertical = 8.dp),
                                            )
                                        }
                                    }

                                    // Left-aligned song title, artist, album matching reference
                                    Column(
                                        modifier = Modifier
                                            .widthIn(max = PLAYER_MAX_WIDTH)
                                            .fillMaxWidth()
                                            .align(Alignment.CenterHorizontally),
                                    ) {
                                        var titleOverflowing by remember { mutableStateOf(false) }
                                        Crossfade(
                                            targetState = song.title to song.artist,
                                            animationSpec = tween(durationMillis = 280),
                                            label = "portraitCredits",
                                            modifier = Modifier.fillMaxWidth(),
                                        ) {
                                            val scrolling = playerPagerState.currentPage == 0
                                            Column(Modifier.fillMaxWidth()) {
                                                MarqueeText(
                                                    text = song.title,
                                                    style = MaterialTheme.typography.titleLarge.copy(
                                                        fontSize = 34.sp,
                                                        lineHeight = 36.sp,
                                                        fontWeight = FontWeight.Light,
                                                        letterSpacing = (-0.9).sp,
                                                    ),
                                                    color = Color.White,
                                                    enabled = scrolling,
                                                    leading = if (song.isExplicit == true) {
                                                        { ExplicitBadge(color = Color.White) }
                                                    } else {
                                                        null
                                                    },
                                                    onOverflowChange = { titleOverflowing = it },
                                                    modifier = Modifier.opensPage(song.albumId, onOpenAlbum),
                                                )
                                                Spacer(Modifier.height(4.dp))
                                                ArtistCreditsMarquee(
                                                    text = song.artist,
                                                    credits = remember(song.artist, song.artists, song.artistId) {
                                                        artistCredits(song.artist, song.artists, song.artistId)
                                                    },
                                                    style = MaterialTheme.typography.titleMedium.copy(
                                                        fontSize = 18.sp,
                                                        fontWeight = FontWeight.Light,
                                                        letterSpacing = (-0.3).sp,
                                                    ),
                                                    color = Color.White.copy(alpha = 0.88f),
                                                    enabled = scrolling,
                                                    startDelayMillis = if (titleOverflowing) MARQUEE_ARTIST_STAGGER_MS else 0L,
                                                    onOpenArtist = onOpenArtist,
                                                )
                                                val albumLine = song.albumName?.takeIf { it.isNotBlank() }
                                                if (albumLine != null) {
                                                    Spacer(Modifier.height(2.dp))
                                                    Text(
                                                        text = albumLine,
                                                        style = MaterialTheme.typography.bodyMedium.copy(
                                                            fontSize = 14.sp,
                                                            fontWeight = FontWeight.Light,
                                                            letterSpacing = (-0.2).sp,
                                                        ),
                                                        color = Color.White.copy(alpha = 0.56f),
                                                        maxLines = 1,
                                                        overflow = TextOverflow.Ellipsis,
                                                        modifier = Modifier.opensPage(song.albumId, onOpenAlbum),
                                                    )
                                                }
                                            }
                                        }

                                        Spacer(Modifier.height(12.dp))

                                        PlayerScrubber(
                                            shown = shown,
                                            durationMs = durationMs,
                                            loading = versionSwitching,
                                            mixing = mixing && !scrub.scrubbing,
                                            transitionWindow = transitionWindow
                                                ?.takeIf { !scrub.scrubbing && it.end > it.start }
                                                ?.let { it.start..it.end },
                                            onScrub = onScrub,
                                            onScrubFinished = onScrubFinished,
                                        )

                                        Spacer(Modifier.height(8.dp))

                                        TransportRow(
                                            isPlaying = isPlaying,
                                            isLoading = isLoading || audioVersionSwitching,
                                            previousEnabled = !controlsLocked && (hasPrevious || pastRestartPoint),
                                            nextEnabled = !controlsLocked && hasNext,
                                            onPrevious = onPrevious,
                                            onPlayPause = onPlayPause,
                                            onNext = onNext,
                                        )

                                        Spacer(Modifier.height(14.dp))

                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceEvenly,
                                            verticalAlignment = Alignment.CenterVertically,
                                        ) {
                                            if (signedIn && song.localUri == null) {
                                                val liked = likeStatus == LikeStatus.LIKE
                                                MetroNowPlayingTextAction(
                                                    text = if (liked) "★ liked" else "like",
                                                    active = liked,
                                                    onClick = onToggleLike,
                                                )
                                            }
                                            MetroNowPlayingTextAction(
                                                text = "shuffle",
                                                active = shuffleEnabled,
                                                enabled = !controlsLocked,
                                                onClick = { if (controlsLocked) onBlockedControl() else onToggleShuffle() },
                                            )
                                            MetroNowPlayingTextAction(
                                                text = when (repeatMode) {
                                                    RepeatModes.ALL -> "repeat all"
                                                    RepeatModes.ONE -> "repeat one"
                                                    else -> "repeat off"
                                                },
                                                active = repeatMode != RepeatModes.OFF,
                                                enabled = !controlsLocked,
                                                onClick = { if (controlsLocked) onBlockedControl() else onCycleRepeat() },
                                            )
                                        }

                                        Spacer(Modifier.height(16.dp))

                                        Box(
                                            modifier = Modifier.fillMaxWidth(),
                                            contentAlignment = Alignment.Center,
                                        ) {
                                            MetroAudioOutputButton(
                                                accountName = accountName,
                                                onOpenOutput = openAudioOutput,
                                                onOpenMembers = openListenTogetherMembers,
                                            )
                                        }

                                        Spacer(Modifier.height(14.dp))
                                    }
                                }
                            }

                            1 -> {
                                // Lyrics tab — sharp, non-blurred dimmed artwork backdrop
                                Column(Modifier.fillMaxSize()) {
                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .fillMaxWidth()
                                            .padding(horizontal = 16.dp),
                                    ) {
                                        LyricsTranslationMotion(
                                            trigger = lyricsTranslation.transition,
                                            reduceMotion = lyricsTranslation.reduceMotion,
                                            modifier = Modifier.fillMaxSize(),
                                        ) { particleProgress ->
                                            LyricsPanel(
                                                lines = lyrics.orEmpty(),
                                                subLines = lyricsTranslation.subLines,
                                                trackKey = song.videoId,
                                                playhead = lyricsPlayhead,
                                                looking = !lyricsUnavailable,
                                                isPlaying = isPlaying && position.advancing,
                                                active = currentPage == 1,
                                                onSeekToLine = seekToLyric,
                                                controlsOpen = true,
                                                onRevealControls = { lyricsControlsOpen = true },
                                                onHideControls = {},
                                                translationProgress = particleProgress,
                                                onScrollingChange = { lyricsScrolling = it },
                                                canPick = lyricsShareEnabled,
                                                picking = lyricPicker.picking,
                                                picked = lyricPicker.picks,
                                                onPickLine = lyricPicker.pick,
                                                onTogglePick = lyricPicker.toggle,
                                                modifier = Modifier.fillMaxSize(),
                                            )
                                        }
                                        if (!lyricPicker.picking) {
                                            Box(Modifier.align(Alignment.BottomStart).padding(bottom = 8.dp)) {
                                                RomanizationToggleButton(
                                                    state = lyricsTranslation.romanizationState,
                                                    showingRomanization = lyricsTranslation.showingRomanization,
                                                    enabled = currentPage == 1 && !lyrics.isNullOrEmpty(),
                                                    onClick = lyricsTranslation.toggleRomanization,
                                                )
                                            }
                                            Box(Modifier.align(Alignment.BottomEnd).padding(bottom = 8.dp)) {
                                                TranslationToggleButton(
                                                    state = lyricsTranslation.translationState,
                                                    showingTranslation = lyricsTranslation.showingTranslation,
                                                    enabled = currentPage == 1 && !lyrics.isNullOrEmpty(),
                                                    onClick = lyricsTranslation.toggleTranslation,
                                                )
                                            }
                                        } else {
                                            LyricsPickBar(
                                                shareEnabled = lyricPicker.picks.isNotEmpty() && !lyricPicker.overBudget,
                                                onCancel = lyricPicker.cancel,
                                                onShare = lyricPicker.share,
                                                modifier = Modifier.align(Alignment.BottomCenter),
                                            )
                                        }
                                    }
                                    if (!lyricPicker.picking) {
                                        Column(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(horizontal = 24.dp, vertical = 8.dp),
                                        ) {
                                            LyricsStatusWithChange(
                                                status = lyricsTranslation.status,
                                                onStatusClick = { showLyricsProviders = true },
                                                modifier = Modifier.fillMaxWidth().padding(bottom = 4.dp),
                                            )
                                            PlayerScrubber(
                                                shown = shown,
                                                durationMs = durationMs,
                                                loading = versionSwitching,
                                                mixing = mixing && !scrub.scrubbing,
                                                transitionWindow = transitionWindow
                                                    ?.takeIf { !scrub.scrubbing && it.end > it.start }
                                                    ?.let { it.start..it.end },
                                                onScrub = onScrub,
                                                onScrubFinished = onScrubFinished,
                                            )
                                            Spacer(Modifier.height(4.dp))
                                            TransportRow(
                                                isPlaying = isPlaying,
                                                isLoading = isLoading || audioVersionSwitching,
                                                previousEnabled = !controlsLocked && (hasPrevious || pastRestartPoint),
                                                nextEnabled = !controlsLocked && hasNext,
                                                onPrevious = onPrevious,
                                                onPlayPause = onPlayPause,
                                                onNext = onNext,
                                                compact = true,
                                            )
                                            Spacer(Modifier.height(6.dp))
                                        }
                                    }
                                }
                            }

                            else -> {
                                // Up Next tab — clean queue without background blur
                                Column(Modifier.fillMaxSize()) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 24.dp, vertical = 6.dp),
                                        horizontalArrangement = Arrangement.SpaceEvenly,
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        MetroNowPlayingTextAction(
                                            text = "shuffle",
                                            active = shuffleEnabled,
                                            enabled = !controlsLocked,
                                            onClick = { if (controlsLocked) onBlockedControl() else onToggleShuffle() },
                                        )
                                        MetroNowPlayingTextAction(
                                            text = when (repeatMode) {
                                                RepeatModes.ALL -> "repeat all"
                                                RepeatModes.ONE -> "repeat one"
                                                else -> "repeat off"
                                            },
                                            active = repeatMode != RepeatModes.OFF,
                                            enabled = !controlsLocked,
                                            onClick = { if (controlsLocked) onBlockedControl() else onCycleRepeat() },
                                        )
                                        MetroNowPlayingTextAction(
                                            text = "autoplay",
                                            active = autoplayEnabled,
                                            enabled = !controlsLocked,
                                            onClick = { if (controlsLocked) onBlockedControl() else onToggleAutoplay() },
                                        )
                                    }
                                    InlineQueue(
                                        queue = queue,
                                        currentIndex = queueIndex,
                                        autoplayEnabled = autoplayEnabled,
                                        controlsLocked = controlsLocked,
                                        onJumpTo = onJumpTo,
                                        onRemove = onRemoveFromQueue,
                                        onMove = onMoveInQueue,
                                        onClear = onClearQueue,
                                        onScrollingChange = { queueScrolling = it },
                                        onDragActiveChange = onQueueDragActiveChange,
                                        collapsePlayerOnScroll = false,
                                        onRevealPlayer = { queueControlsOpen = true },
                                        onHidePlayer = {},
                                        modifier = Modifier
                                            .weight(1f)
                                            .fillMaxWidth()
                                            .padding(horizontal = 16.dp),
                                    )
                                }
                            }
                        }
                    }
                }
                playerOverlays()
            }
        }
    }
}

@Composable
private fun NowPlayingTopBar(
    accountName: String?,
    playedBy: String?,
    hideSongStatus: Boolean,
    showRevertCue: Boolean,
    pickingLyrics: Boolean,
    canShareLyrics: Boolean,
    onDismiss: (() -> Unit)?,
    onShareLyrics: () -> Unit,
    onCancelPick: () -> Unit,
    onOpenMenu: () -> Unit,
) {
    val haptics = rememberHaptics()
    val listenerLabel = remember(accountName, playedBy) {
        playedBy?.trim()?.lowercase()?.takeIf { it.isNotBlank() }
            ?: accountName?.trim()?.split(Regex("\\s+"))?.firstOrNull()?.lowercase()?.takeIf { it.isNotBlank() }
    }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 18.dp, end = 16.dp, top = 6.dp, bottom = 2.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Row(
            modifier = Modifier
                .weight(1f)
                .metroTilt(enabled = onDismiss != null, maxAngle = 3f)
                .then(
                    if (onDismiss != null) {
                        Modifier.clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                        ) {
                            haptics.play(Haptic.Tap)
                            onDismiss()
                        }
                    } else Modifier,
                )
                .padding(vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (onDismiss != null) {
                Icon(
                    imageVector = Icons.Rounded.KeyboardArrowDown,
                    contentDescription = "dismiss player",
                    tint = Color.White.copy(alpha = 0.88f),
                    modifier = Modifier.size(22.dp),
                )
                Spacer(Modifier.width(8.dp))
            }
            Text(
                text = if (!hideSongStatus && listenerLabel != null) {
                    "now playing · $listenerLabel"
                } else {
                    "now playing"
                },
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.Light,
                    fontSize = 14.sp,
                    letterSpacing = (-0.2).sp,
                ),
                color = Color.White.copy(alpha = 0.84f),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }

        if (pickingLyrics) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .metroTilt(maxAngle = 5f)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                    ) {
                        haptics.play(Haptic.Tap)
                        onCancelPick()
                    },
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = Icons.Rounded.Close,
                    contentDescription = stringResource(Res.string.cancel),
                    tint = Color.White,
                    modifier = Modifier.size(20.dp),
                )
            }
        } else {
            if (canShareLyrics) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .metroTilt(maxAngle = 5f)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                        ) {
                            haptics.play(Haptic.Tap)
                            onShareLyrics()
                        },
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.Rounded.IosShare,
                        contentDescription = stringResource(Res.string.share),
                        tint = Color.White.copy(alpha = 0.88f),
                        modifier = Modifier.size(19.dp),
                    )
                }
            }
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .metroTilt(maxAngle = 5f)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                    ) {
                        haptics.play(Haptic.Tap)
                        onOpenMenu()
                    },
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = if (showRevertCue) Icons.AutoMirrored.Rounded.Undo else Icons.Rounded.MoreHoriz,
                    contentDescription = stringResource(Res.string.more),
                    tint = if (showRevertCue) ZunePink else Color.White.copy(alpha = 0.90f),
                    modifier = Modifier.size(22.dp),
                )
            }
        }
    }
}

/**
 * Windows Phone 7 Pivot header row ("now playing · lyrics · up next"), synced
 * continuously to the HorizontalPager offset so tab names glide into and out of focus.
 */
@Composable
private fun NowPlayingPivotHeader(
    pagerState: androidx.compose.foundation.pager.PagerState,
    tabs: List<String>,
    onSelectTab: (Int) -> Unit,
) {
    val haptics = rememberHaptics()
    val progress = (pagerState.currentPage + pagerState.currentPageOffsetFraction).coerceIn(0f, (tabs.size - 1).toFloat())
    val baseStyle = MaterialTheme.typography.displaySmall.copy(
        fontSize = 40.sp,
        lineHeight = 44.sp,
        fontWeight = FontWeight.Light,
        letterSpacing = (-1.1).sp,
    )
    Layout(
        modifier = Modifier
            .fillMaxWidth()
            .clipToBounds()
            .padding(top = 0.dp, bottom = 10.dp),
        content = {
            tabs.forEachIndexed { index, label ->
                val dist = abs(index - progress).coerceIn(0f, 1f)
                val alpha = 1f - 0.64f * dist
                Text(
                    text = label,
                    style = baseStyle,
                    color = Color.White.copy(alpha = alpha),
                    maxLines = 1,
                    softWrap = false,
                    modifier = Modifier
                        .metroTilt(maxAngle = 4f)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                        ) {
                            haptics.play(Haptic.Select)
                            onSelectTab(index)
                        },
                )
            }
        },
    ) { measurables, constraints ->
        val startPad = 24.dp.roundToPx()
        val gapPx = 28.dp.roundToPx()
        val childConstraints = constraints.copy(minWidth = 0, maxWidth = Constraints.Infinity, minHeight = 0)
        val placeables = measurables.map { it.measure(childConstraints) }
        val positions = IntArray(placeables.size)
        var cursor = 0
        for (i in placeables.indices) {
            positions[i] = cursor
            cursor += placeables[i].width + gapPx
        }
        val floorIdx = progress.toInt().coerceIn(0, tabs.lastIndex)
        val ceilIdx = (floorIdx + 1).coerceIn(0, tabs.lastIndex)
        val frac = progress - floorIdx
        val anchorX = positions[floorIdx] + (positions[ceilIdx] - positions[floorIdx]) * frac
        val height = (placeables.maxOfOrNull { it.height } ?: 48.dp.roundToPx()).coerceAtLeast(48.dp.roundToPx())
        layout(constraints.maxWidth, height) {
            placeables.forEachIndexed { i, placeable ->
                val x = (startPad + positions[i] - anchorX).roundToInt()
                val y = (height - placeable.height) / 2
                placeable.placeRelative(x, y)
            }
        }
    }
}

@Composable
private fun MetroNowPlayingTextAction(
    text: String,
    active: Boolean,
    enabled: Boolean = true,
    onClick: () -> Unit,
) {
    val haptics = rememberHaptics()
    val tint = when {
        !enabled -> Color.White.copy(alpha = 0.25f)
        active -> ZunePink
        else -> Color.White.copy(alpha = 0.48f)
    }
    Box(
        modifier = Modifier
            .metroTilt(enabled = enabled, maxAngle = 4f)
            .clickable(
                enabled = enabled,
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
            ) {
                haptics.play(if (active) Haptic.ToggleOff else Haptic.ToggleOn)
                onClick()
            }
            .padding(horizontal = 12.dp, vertical = 6.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge.copy(
                fontSize = 15.sp,
                fontWeight = if (active) FontWeight.Normal else FontWeight.Light,
                letterSpacing = (-0.2).sp,
            ),
            color = tint,
            maxLines = 1,
        )
    }
}

@Composable
private fun MetroAudioOutputButton(
    accountName: String?,
    onOpenOutput: () -> Unit,
    onOpenMembers: () -> Unit,
) {
    val haptics = rememberHaptics()
    val outputs = rememberAudioOutputs()
    val activeDevice = outputs.firstOrNull { it.isActive }
    val outputName = rememberAudioOutputName(accountName)
    val badge = rememberPartyBadge()
    val displayText = if (badge.inParty) {
        val host = badge.hostFirstName
        if (host != null) stringResource(Res.string.listen_together_jam, host)
        else stringResource(Res.string.listen_together_jam_unnamed)
    } else {
        outputName.lowercase()
    }

    Row(
        modifier = Modifier
            .metroTilt(maxAngle = 4f)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
            ) {
                haptics.play(Haptic.Select)
                if (badge.inParty) onOpenMembers() else onOpenOutput()
            }
            .padding(horizontal = 12.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(28.dp)
                .border(1.2.dp, Color.White.copy(alpha = 0.78f), CircleShape),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = portraitOutputIconFor(activeDevice?.kind ?: AudioOutputKind.PHONE),
                contentDescription = stringResource(Res.string.audio_output),
                tint = Color.White,
                modifier = Modifier.size(15.dp),
            )
        }
        Spacer(Modifier.width(10.dp))
        Text(
            text = displayText,
            style = MaterialTheme.typography.bodyMedium.copy(
                fontSize = 14.sp,
                fontWeight = FontWeight.Light,
                letterSpacing = (-0.2).sp,
            ),
            color = Color.White.copy(alpha = 0.90f),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

private fun portraitOutputIconFor(kind: AudioOutputKind) = when (kind) {
    AudioOutputKind.PHONE -> Icons.Rounded.PhoneAndroid
    AudioOutputKind.WIRED -> Icons.Rounded.Headphones
    AudioOutputKind.USB -> Icons.Rounded.Usb
    AudioOutputKind.BLUETOOTH -> Icons.Rounded.Bluetooth
    AudioOutputKind.HDMI -> Icons.Rounded.Tv
    AudioOutputKind.OTHER -> Icons.Rounded.Speaker
}
