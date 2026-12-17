package com.music.bitchord.ui.components

import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.EnterExitState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.music.bitchord.ui.theme.LocalMetroReduceMotion
import com.music.bitchord.ui.theme.MetroExpoIn
import com.music.bitchord.ui.theme.MetroExpoOut

@Composable
internal fun AnimatedVisibilityScope.metroPageTurn(modifier: Modifier): Modifier {
    if (LocalMetroReduceMotion.current) return modifier

    val fold by transition.animateFloat(
        transitionSpec = {
            if (targetState == EnterExitState.Visible) tween(185, easing = MetroExpoOut)
            else tween(125, easing = MetroExpoIn)
        },
        label = "page fold",
    ) { state -> if (state == EnterExitState.Visible) 0f else 1f }
    val isRtl = LocalLayoutDirection.current == LayoutDirection.Rtl

    return modifier.graphicsLayer {
        val progress = fold
        transformOrigin = TransformOrigin(if (isRtl) 1f else 0f, 0.5f)
        rotationY = progress * if (isRtl) -76f else 76f
        cameraDistance = 14.dp.toPx()
        // Keep the face readable until it is nearly edge-on.
        alpha = ((1f - progress) * 2.6f).coerceIn(0f, 1f)
    }
}
