package com.music.bitchord.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.unit.dp
import com.music.bitchord.ui.theme.MetroExpoOut
import com.music.bitchord.ui.theme.ZunePink

/**
 * Authentic Windows Phone / Zune Metro rectangular toggle switch.
 * Sharp 0dp geometry: crisp 2dp border frame, inner Zune accent fill when active,
 * and a solid rectangular slider thumb that glides horizontally with Metro ExpoOut easing.
 */
@Composable
fun IosSwitch(
    checked: Boolean,
    onCheckedChange: ((Boolean) -> Unit)?,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    val trackWidth = 52.dp
    val trackHeight = 26.dp
    val thumbWidth = 14.dp

    val animatedOffset by animateDpAsState(
        targetValue = if (checked) trackWidth - thumbWidth else 0.dp,
        animationSpec = tween(durationMillis = 200, easing = MetroExpoOut),
        label = "metroSwitchThumb",
    )

    val dark = isSystemInDarkTheme()
    val borderColor = MaterialTheme.colorScheme.onBackground.copy(alpha = if (enabled) 0.85f else 0.35f)
    val fillColor by animateColorAsState(
        targetValue = when {
            checked -> ZunePink
            dark -> Color.Black
            else -> Color.White
        },
        animationSpec = tween(durationMillis = 180),
        label = "metroSwitchFill",
    )

    Box(
        modifier = modifier
            .size(width = trackWidth, height = trackHeight)
            .clickable(
                enabled = enabled && onCheckedChange != null,
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
            ) {
                onCheckedChange?.invoke(!checked)
            },
        contentAlignment = Alignment.CenterStart,
    ) {
        // Outer sharp Metro border frame
        Box(
            modifier = Modifier
                .size(width = trackWidth, height = trackHeight - 4.dp)
                .border(1.75.dp, borderColor, RectangleShape)
                .padding(3.dp)
                .background(fillColor),
        )
        // Sliding rectangular Metro thumb
        Box(
            modifier = Modifier
                .offset(x = animatedOffset)
                .width(thumbWidth)
                .fillMaxHeight()
                .background(MaterialTheme.colorScheme.onBackground, RectangleShape)
                .border(1.dp, MaterialTheme.colorScheme.background, RectangleShape),
        )
    }
}
