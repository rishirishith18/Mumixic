package com.music.bitchord.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.EnterExitState
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.updateTransition
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import com.music.bitchord.ui.theme.LocalMetroAnimationScale
import com.music.bitchord.ui.theme.LocalMetroReduceMotion
import com.music.bitchord.ui.theme.metroDuration

private data class Page<T>(val value: T, val depth: Int)

@Composable
internal fun <T> MetroPageContent(
    targetState: T,
    depth: Int,
    label: String,
    modifier: Modifier = Modifier,
    contentKey: (T) -> Any? = { it },
    content: @Composable AnimatedVisibilityScope.(T, Modifier) -> Unit,
) {
    val navigation = updateTransition(Page(targetState, depth), label = label)
    val initialDepth = remember { depth }
    val segment = navigation.segment
    val foreground = if (segment.targetState.depth >= segment.initialState.depth) {
        segment.targetState
    } else {
        segment.initialState
    }
    navigation.AnimatedContent(
        modifier = modifier,
        contentKey = { contentKey(it.value) },
        transitionSpec = {
            val zIndex = (this.targetState.depth - initialDepth).toFloat()
            (EnterTransition.None togetherWith ExitTransition.KeepUntilTransitionsFinished).apply {
                targetContentZIndex = zIndex
            }.using(null)
        },
    ) { page ->
        val layer = if (page == foreground) metroPageTurn(Modifier.fillMaxSize()) else Modifier.fillMaxSize()
        content(page.value, layer)
    }
}

private val openCurve = CubicBezierEasing(0.16f, 0.68f, 0.28f, 1f)
private val closeCurve = CubicBezierEasing(0.48f, 0f, 0.85f, 0.4f)

@Composable
internal fun AnimatedVisibilityScope.metroPageTurn(modifier: Modifier): Modifier {
    if (LocalMetroReduceMotion.current) return modifier
    val animScale = LocalMetroAnimationScale.current
    val angle by transition.animateFloat(
        transitionSpec = {
            if (targetState == EnterExitState.Visible) tween(metroDuration(360, animScale), easing = openCurve)
            else tween(metroDuration(190, animScale), easing = closeCurve)
        },
        label = "Metro page angle",
    ) { state -> if (state == EnterExitState.Visible) 0f else 90f }
    val rtl = LocalLayoutDirection.current == LayoutDirection.Rtl
    val moving = transition.currentState != transition.targetState
    return modifier.graphicsLayer {
        transformOrigin = TransformOrigin(if (rtl) 1f else 0f, 0.5f)
        rotationY = if (rtl) -angle else angle
        cameraDistance = size.width.coerceAtLeast(1f) * 2f
        clip = true
    }.then(if (moving) Modifier.background(MaterialTheme.colorScheme.background) else Modifier)
}
