package com.music.bitchord.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.music.bitchord.ui.theme.ZuneGradientBrush
import com.music.bitchord.ui.theme.metroTilt
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.floor
import kotlin.math.roundToInt

/**
 * Authentic Zune / Windows Phone Panorama + Pivot header.
 *
 * - Top row: oversized Zune-gradient `mumixic` title (`84.sp`, thin weight) that glides
 *   horizontally with seamless cyclic parallax (`scrollPosition`) across infinite tab wraps.
 * - Bottom row: lowercase light Pivot tab strip (`home`, `explore`, `library`,
 *   `search`) that tracks `scrollPosition` frame-by-frame with continuous
 *   opacity cross-focus and Metro tilt feedback.
 */
@Composable
fun WindowsPhoneTabSwitcher(
    tabs: List<BottomTab>,
    selectedIndex: Int,
    onTabSelected: (Int) -> Unit,
    scrollPosition: () -> Float = { selectedIndex.toFloat() },
    panoramaPosition: () -> Float = { 0f },
    compact: Boolean = false,
    modifier: Modifier = Modifier,
) {
    if (tabs.isEmpty()) return
    val count = tabs.size
    val density = LocalDensity.current
    val startPaddingPx = with(density) { 20.dp.roundToPx() }
    val minStartPaddingPx = with(density) { 12.dp.roundToPx() }
    val maxHeaderShiftPx = with(density) { (if (compact) 4.dp else 8.dp).roundToPx() }
    val headerFontSize = if (compact) 54.sp else 98.sp
    val headerLineHeight = if (compact) 52.sp else 92.sp
    val tabFontSize = if (compact) 28.sp else 36.sp

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clipToBounds()
            .pointerInput(selectedIndex, count) {
                var dragAccum = 0f
                detectHorizontalDragGestures(
                    onDragStart = { dragAccum = 0f },
                    onHorizontalDrag = { _, amount -> dragAccum += amount },
                    onDragEnd = {
                        if (abs(dragAccum) > 40f) {
                            val step = if (dragAccum < 0f) 1 else -1
                            onTabSelected((selectedIndex + step).mod(count))
                        }
                    },
                )
            },
    ) {
        // The hub title follows the pan at a fraction of the content speed.
        Layout(
            content = {
                Text(
                    text = "mumixic",
                    style = MaterialTheme.typography.displayLarge.copy(
                        fontSize = headerFontSize,
                        lineHeight = headerLineHeight,
                        fontWeight = FontWeight.Thin,
                        letterSpacing = if (compact) (-2.0).sp else (-4.0).sp,
                        brush = ZuneGradientBrush,
                    ),
                    maxLines = 1,
                    softWrap = false,
                    overflow = TextOverflow.Visible,
                )
            },
            modifier = Modifier.fillMaxWidth(),
        ) { measurables, constraints ->
            val placeable = measurables.first().measure(constraints.copy(minWidth = 0, maxWidth = Int.MAX_VALUE, minHeight = 0))
            val wordHeight = placeable.height.coerceAtLeast(headerLineHeight.roundToPx())

            val rawPos = scrollPosition()
            val normPos = ((rawPos % count) + count) % count
            val phase = (normPos / count.toFloat()) * (2.0 * Math.PI)
            val gentleShiftPx = ((0.5f - 0.5f * cos(phase).toFloat()) * maxHeaderShiftPx).roundToInt()

            val panFrac = panoramaPosition()
            val panPx = (constraints.maxWidth * 0.28f * panFrac).roundToInt()
            val availWidth = (constraints.maxWidth - startPaddingPx - 8).coerceAtLeast(1)
            val fitScale = if (panFrac <= 0.01f && placeable.width > availWidth) {
                (availWidth.toFloat() / placeable.width.toFloat()).coerceIn(0.6f, 1f)
            } else 1f

            layout(constraints.maxWidth, wordHeight) {
                val maxAllowedX = (constraints.maxWidth - (placeable.width * fitScale).roundToInt() - minStartPaddingPx)
                    .coerceAtLeast(minStartPaddingPx)
                val baseX = (startPaddingPx - gentleShiftPx).coerceIn(minStartPaddingPx, maxAllowedX)
                val x = baseX - panPx
                placeable.placeRelativeWithLayer(x, 0) {
                    if (fitScale < 0.999f) {
                        transformOrigin = androidx.compose.ui.graphics.TransformOrigin(0f, 0.5f)
                        scaleX = fitScale
                        scaleY = fitScale
                    }
                }
            }
        }

        // 3-cycle circular Pivot track driven continuously by scrollPosition()
        Layout(
            content = {
                for (cycle in 0..2) {
                    tabs.forEachIndexed { index, tab ->
                        val isSelected = (index == selectedIndex)
                        Text(
                            text = tab.label.lowercase(),
                            style = MaterialTheme.typography.displaySmall.copy(
                                fontSize = tabFontSize,
                                fontWeight = FontWeight.Light,
                                letterSpacing = (-1.0).sp,
                            ),
                            color = MaterialTheme.colorScheme.onBackground,
                            maxLines = 1,
                            softWrap = false,
                            overflow = TextOverflow.Clip,
                            modifier = Modifier
                                .metroTilt(enabled = !isSelected, maxAngle = 3.5f)
                                .graphicsLayer {
                                    // Normalize large virtual pager coordinates modulo `count`
                                    val posMod = ((scrollPosition() % count) + count) % count
                                    val rawDist = abs(posMod - index)
                                    val wrappedDist = minOf(rawDist, count - rawDist)
                                    alpha = (1f - wrappedDist.coerceIn(0f, 1f) * 0.66f)
                                }
                                .clickable(
                                    interactionSource = remember { MutableInteractionSource() },
                                    indication = null,
                                    onClick = { onTabSelected(index) },
                                )
                                .padding(vertical = 2.dp),
                        )
                    }
                }
            },
            modifier = Modifier.fillMaxWidth(),
        ) { measurables, constraints ->
            val placeables = measurables.map { it.measure(constraints.copy(minWidth = 0, minHeight = 0)) }
            val gapPx = 22.dp.roundToPx()

            val xPositions = IntArray(measurables.size)
            var currentX = 0
            for (i in placeables.indices) {
                xPositions[i] = currentX
                currentX += placeables[i].width + gapPx
            }
            val cycleWidth = if (count > 0 && count < placeables.size) {
                xPositions[count] - xPositions[0]
            } else currentX / 3

            val pos = scrollPosition()
            val baseFloor = floor(pos).toInt()
            val frac = pos - baseFloor
            val idx0 = (count + ((baseFloor % count) + count) % count).coerceIn(0, xPositions.lastIndex)
            val idx1 = (idx0 + 1).coerceIn(0, xPositions.lastIndex)
            val x0 = xPositions[idx0].toFloat()
            val x1 = xPositions[idx1].toFloat()
            val interpolatedX = x0 + (x1 - x0) * frac
            val baseOffset = (startPaddingPx - interpolatedX).roundToInt()

            val rowHeight = (placeables.maxOfOrNull { it.height } ?: 48.dp.roundToPx()).coerceAtLeast(48.dp.roundToPx())
            layout(constraints.maxWidth, rowHeight) {
                for (i in placeables.indices) {
                    var itemX = baseOffset + xPositions[i]
                    // Wrap items cleanly into viewport when near cycle boundaries
                    if (cycleWidth > 0) {
                        while (itemX + placeables[i].width < -cycleWidth / 2) itemX += cycleWidth * 3
                        while (itemX > constraints.maxWidth + cycleWidth / 2) itemX -= cycleWidth * 3
                    }
                    if (itemX + placeables[i].width > -40 && itemX < constraints.maxWidth + 40) {
                        placeables[i].placeRelative(itemX, (rowHeight - placeables[i].height) / 2)
                    }
                }
            }
        }
    }
}
