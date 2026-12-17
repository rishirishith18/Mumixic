package com.music.bitchord.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.union
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.MoreHoriz
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.music.bitchord.data.settings.AppSettings
import com.music.bitchord.ui.haptics.Haptic
import com.music.bitchord.ui.haptics.rememberHaptics
import com.music.bitchord.ui.theme.LocalMetroAnimationScale
import com.music.bitchord.ui.theme.MetroExpoIn
import com.music.bitchord.ui.theme.MetroExpoOut
import com.music.bitchord.ui.theme.ZunePink
import com.music.bitchord.ui.theme.metroDuration
import com.music.bitchord.ui.theme.metroTilt
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.materials.ExperimentalHazeMaterialsApi
import dev.chrisbanes.haze.materials.HazeMaterials

/**
 * Windows Phone 7 / Zune Application Bar for root navigation and quick actions.
 *
 * Crisp dark/light surface anchored flush at the bottom with circular outlined glyphs
 * for the primary Pivot destinations (`home`, `explore`, `library`, `search`) and an
 * expandable `...` Metro drawer revealing lowercase icon labels and quick shortcuts
 * (`now playing`, `history`, `replay`, `equalizer`, `settings`).
 */
@OptIn(ExperimentalHazeMaterialsApi::class)
@Composable
fun MetroAppBar(
    tabs: List<BottomTab>,
    selectedIndex: Int,
    onTabSelected: (Int) -> Unit,
    hasActiveSong: Boolean,
    onOpenNowPlaying: () -> Unit,
    onOpenHistory: () -> Unit,
    onOpenReplay: () -> Unit,
    onOpenEqualizer: () -> Unit,
    onOpenSettings: () -> Unit,
    hazeState: HazeState? = null,
    compact: Boolean = false,
    profileAction: (@Composable () -> Unit)? = null,
    modifier: Modifier = Modifier,
) {
    var expanded by remember { mutableStateOf(false) }
    val haptics = rememberHaptics()
    val reduceDynamicBlur by AppSettings.reduceDynamicBlur.collectAsStateWithLifecycle()
    val barBg = MaterialTheme.colorScheme.surface
    val onBg = MaterialTheme.colorScheme.onBackground
    val insets = WindowInsets.navigationBars.union(WindowInsets.ime)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(barBg)
            .windowInsetsPadding(insets),
    ) {
        HorizontalDivider(
            thickness = 0.5.dp,
            color = MaterialTheme.colorScheme.outline,
        )

        // Primary row: profile button on the bottom-left, circular outlined Metro tab icons, and `...` AppBar toggle
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(if (compact) 46.dp else 54.dp)
                .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            if (profileAction != null) {
                profileAction()
                Spacer(Modifier.width(4.dp))
            }
            Row(
                modifier = Modifier.weight(1f),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                tabs.forEachIndexed { index, tab ->
                    val selected = index == selectedIndex
                    MetroAppBarIconButton(
                        icon = tab.icon,
                        label = tab.label.lowercase(),
                        selected = selected,
                        showLabel = expanded,
                        onClick = {
                            if (!selected) haptics.play(Haptic.Select)
                            expanded = false
                            onTabSelected(index)
                        },
                    )
                }
            }

            Spacer(Modifier.width(8.dp))

            // Authentic WP7 "..." ellipsis trigger on the far right
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .metroTilt()
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                    ) {
                        haptics.play(Haptic.Tap)
                        expanded = !expanded
                    },
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = Icons.Rounded.MoreHoriz,
                    contentDescription = "more",
                    tint = if (expanded) ZunePink else onBg.copy(alpha = 0.78f),
                    modifier = Modifier.size(24.dp),
                )
            }
        }

        // Expandable WP7 AppBar drawer with lowercase menu items
        val animScale = LocalMetroAnimationScale.current
        AnimatedVisibility(
            visible = expanded,
            enter = expandVertically(
                animationSpec = tween(metroDuration(280, animScale), easing = MetroExpoOut),
                expandFrom = Alignment.Bottom,
            ) + fadeIn(tween(metroDuration(230, animScale))),
            exit = shrinkVertically(
                animationSpec = tween(metroDuration(210, animScale), easing = MetroExpoIn),
                shrinkTowards = Alignment.Bottom,
            ) + fadeOut(tween(metroDuration(170, animScale))),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                if (hasActiveSong) {
                    MetroDrawerItem(
                        icon = Icons.Rounded.PlayArrow,
                        label = "now playing",
                        accent = true,
                        onClick = {
                            expanded = false
                            onOpenNowPlaying()
                        },
                    )
                }
                MetroDrawerItem(
                    icon = Icons.Rounded.History,
                    label = "history",
                    onClick = {
                        expanded = false
                        onOpenHistory()
                    },
                )
                MetroDrawerItem(
                    icon = Icons.Rounded.AutoAwesome,
                    label = "replay",
                    onClick = {
                        expanded = false
                        onOpenReplay()
                    },
                )
                MetroDrawerItem(
                    icon = Icons.Rounded.GraphicEq,
                    label = "equalizer",
                    onClick = {
                        expanded = false
                        onOpenEqualizer()
                    },
                )
                MetroDrawerItem(
                    icon = Icons.Rounded.Settings,
                    label = "settings",
                    onClick = {
                        expanded = false
                        onOpenSettings()
                    },
                )
            }
        }
    }
}

@Composable
private fun MetroAppBarIconButton(
    icon: ImageVector,
    label: String,
    selected: Boolean,
    showLabel: Boolean,
    onClick: () -> Unit,
) {
    val onBg = MaterialTheme.colorScheme.onBackground
    val ringColor by animateColorAsState(
        targetValue = if (selected) ZunePink else onBg.copy(alpha = 0.65f),
        animationSpec = tween(200),
        label = "metroBarRing",
    )
    val iconColor by animateColorAsState(
        targetValue = if (selected) ZunePink else onBg.copy(alpha = 0.85f),
        animationSpec = tween(200),
        label = "metroBarIcon",
    )
    val bgAlpha by animateFloatAsState(
        targetValue = if (selected) 0.14f else 0f,
        animationSpec = tween(200),
        label = "metroBarFill",
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .metroTilt(maxAngle = 5f)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick,
            )
            .padding(horizontal = 8.dp, vertical = 2.dp),
    ) {
        Box(
            modifier = Modifier
                .size(34.dp)
                .clip(CircleShape)
                .background(ZunePink.copy(alpha = bgAlpha))
                .border(
                    width = if (selected) 1.75.dp else 1.25.dp,
                    color = ringColor,
                    shape = CircleShape,
                ),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = iconColor,
                modifier = Modifier.size(18.dp),
            )
        }
        if (showLabel) {
            Spacer(Modifier.height(2.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontSize = 10.sp,
                    fontWeight = if (selected) FontWeight.Medium else FontWeight.Light,
                ),
                color = iconColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
private fun MetroDrawerItem(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit,
    accent: Boolean = false,
) {
    val color = if (accent) ZunePink else MaterialTheme.colorScheme.onBackground
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .metroTilt(maxAngle = 2.5f)
            .clickable(onClick = onClick)
            .padding(vertical = 10.dp, horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = color,
            modifier = Modifier.size(20.dp),
        )
        Spacer(Modifier.width(16.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.titleLarge.copy(
                fontSize = 22.sp,
                fontWeight = FontWeight.Light,
                letterSpacing = (-0.4).sp,
            ),
            color = color,
        )
    }
}
