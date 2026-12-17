package com.music.bitchord.ui.components

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PageSize
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.music.bitchord.data.model.CARD_ART_PX
import com.music.bitchord.data.model.HomeShelf
import com.music.bitchord.data.model.ShelfItem
import com.music.bitchord.data.model.Song
import com.music.bitchord.data.model.UiState
import com.music.bitchord.data.model.artworkAt
import com.music.bitchord.ui.theme.ZunePink
import com.music.bitchord.ui.theme.metroTilt
import com.music.bitchord.ui.theme.metroTurnstileEnter

private val hubPageSize = object : PageSize {
    override fun Density.calculateMainAxisPageSize(availableSpace: Int, pageSpacing: Int): Int =
        (availableSpace - pageSpacing - 24.dp.roundToPx()).coerceAtLeast(1)
}

/**
 * Authentic Zune / Windows Phone Panorama Hub header section rendered atop Home.
 *
 * Pane 0: Signature lowercase Metro navigation menu (`now playing` / `music`,
 * `explore`, `library`, `search`, `history`, `replay`, `settings`) with the
 * right-edge peek of Pane 1's artwork mosaic inviting horizontal swipe.
 *
 * Pane 1: Zune-style `pins` asymmetric tile mosaic + `recents` sharp tile grid
 * populated live from the user's loaded home shelves / recents.
 */
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ZuneHubPanorama(
    currentSong: Song?,
    isPlaying: Boolean,
    homeState: UiState<List<HomeShelf>>,
    onOpenNowPlaying: () -> Unit,
    onOpenExplore: () -> Unit,
    onOpenLibrary: () -> Unit,
    onOpenSearch: () -> Unit,
    onOpenHistory: () -> Unit,
    onOpenReplay: () -> Unit,
    onOpenSettings: () -> Unit,
    onItemClick: (ShelfItem, String) -> Unit,
    onItemLongPress: ((ShelfItem) -> Unit)? = null,
    modifier: Modifier = Modifier,
) {
    val shelves = (homeState as? UiState.Success)?.data.orEmpty()
    val recentShelf = remember(shelves) {
        shelves.firstOrNull { it.title.equals("Recents", ignoreCase = true) } ?: shelves.firstOrNull()
    }
    val pinItems = remember(shelves) {
        shelves.asSequence()
            .flatMap { shelf -> shelf.items.asSequence().map { it to shelf.title } }
            .distinctBy { (item, _) -> item.browseId ?: item.videoId ?: item.title }
            .take(5)
            .toList()
    }
    val historyItems = remember(recentShelf, shelves) {
        val source = recentShelf ?: shelves.getOrNull(1)
        source?.items?.take(6).orEmpty().map { it to (source?.title ?: "Recents") }
    }

    val hasMosaic = pinItems.isNotEmpty() || historyItems.isNotEmpty()
    val pageCount = if (hasMosaic) 2 else 1
    val pagerState = rememberPagerState(pageCount = { pageCount })
    HorizontalPager(
        state = pagerState,
        pageSize = if (hasMosaic) hubPageSize else PageSize.Fill,
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp),
        pageSpacing = 14.dp,
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 6.dp, bottom = 22.dp),
    ) { page ->
        if (page == 0) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                if (currentSong != null) {
                    ZuneMenuRow(
                        label = "now playing",
                        subtitle = "${currentSong.title} — ${currentSong.artist}",
                        active = true,
                        isPlaying = isPlaying,
                        index = 0,
                        onClick = onOpenNowPlaying,
                    )
                }
                ZuneMenuRow(
                    label = "explore",
                    index = 1,
                    onClick = onOpenExplore,
                )
                ZuneMenuRow(
                    label = "library",
                    index = 2,
                    onClick = onOpenLibrary,
                )
                ZuneMenuRow(
                    label = "search",
                    index = 3,
                    onClick = onOpenSearch,
                )
                ZuneMenuRow(
                    label = "history",
                    index = 4,
                    onClick = onOpenHistory,
                )
                ZuneMenuRow(
                    label = "replay",
                    index = 5,
                    onClick = onOpenReplay,
                )
                ZuneMenuRow(
                    label = "settings",
                    index = 6,
                    onClick = onOpenSettings,
                )
            }
        } else {
            Column(Modifier.fillMaxWidth()) {
                if (pinItems.isNotEmpty()) {
                    Text(
                        text = "pins",
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Light,
                            letterSpacing = (-0.5).sp,
                        ),
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.padding(bottom = 8.dp),
                    )
                    // Asymmetric 2-column Zune tile layout
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            pinItems.getOrNull(0)?.let { (item, shelfTitle) ->
                                ZunePinTile(
                                    item = item,
                                    onClick = { onItemClick(item, shelfTitle) },
                                    onLongPress = onItemLongPress?.let { { it(item) } },
                                    modifier = Modifier.fillMaxWidth().aspectRatio(1.15f),
                                )
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                pinItems.getOrNull(1)?.let { (item, shelfTitle) ->
                                    ZunePinTile(
                                        item = item,
                                        onClick = { onItemClick(item, shelfTitle) },
                                        onLongPress = onItemLongPress?.let { { it(item) } },
                                        modifier = Modifier.weight(1f).aspectRatio(1f),
                                    )
                                }
                                pinItems.getOrNull(2)?.let { (item, shelfTitle) ->
                                    ZunePinTile(
                                        item = item,
                                        onClick = { onItemClick(item, shelfTitle) },
                                        onLongPress = onItemLongPress?.let { { it(item) } },
                                        modifier = Modifier.weight(1f).aspectRatio(1f),
                                    )
                                }
                            }
                        }
                        Column(
                            modifier = Modifier.weight(0.9f),
                            verticalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            pinItems.getOrNull(3)?.let { (item, shelfTitle) ->
                                ZunePinTile(
                                    item = item,
                                    onClick = { onItemClick(item, shelfTitle) },
                                    onLongPress = onItemLongPress?.let { { it(item) } },
                                    modifier = Modifier.fillMaxWidth().aspectRatio(1.55f),
                                )
                            }
                            pinItems.getOrNull(4)?.let { (item, shelfTitle) ->
                                ZunePinTile(
                                    item = item,
                                    onClick = { onItemClick(item, shelfTitle) },
                                    onLongPress = onItemLongPress?.let { { it(item) } },
                                    modifier = Modifier.fillMaxWidth().aspectRatio(1f),
                                )
                            }
                        }
                    }
                }

                if (historyItems.isNotEmpty()) {
                    Spacer(Modifier.height(14.dp))
                    Text(
                        text = "recents",
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Light,
                            letterSpacing = (-0.5).sp,
                        ),
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.padding(bottom = 8.dp),
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        historyItems.take(3).forEach { (item, shelfTitle) ->
                            ZunePinTile(
                                item = item,
                                onClick = { onItemClick(item, shelfTitle) },
                                onLongPress = onItemLongPress?.let { { it(item) } },
                                showLabel = false,
                                modifier = Modifier.weight(1f).aspectRatio(1f),
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ZuneMenuRow(
    label: String,
    index: Int,
    onClick: () -> Unit,
    subtitle: String? = null,
    active: Boolean = false,
    isPlaying: Boolean = false,
) {
    val onBg = MaterialTheme.colorScheme.onBackground
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .metroTurnstileEnter(index = index, triggerKey = "zune_menu")
            .metroTilt(maxAngle = 3.5f)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick,
            )
            .padding(vertical = 3.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (active) {
            Box(
                modifier = Modifier
                    .size(26.dp)
                    .border(1.5.dp, ZunePink, CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = if (isPlaying) Icons.Rounded.GraphicEq else Icons.Rounded.PlayArrow,
                    contentDescription = null,
                    tint = ZunePink,
                    modifier = Modifier.size(14.dp),
                )
            }
            Spacer(Modifier.width(10.dp))
        }
        Column(Modifier.weight(1f)) {
            Text(
                text = label,
                style = MaterialTheme.typography.displaySmall.copy(
                    fontSize = 31.sp,
                    fontWeight = FontWeight.Light,
                    letterSpacing = (-0.8).sp,
                ),
                color = if (active) ZunePink else onBg.copy(alpha = 0.92f),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            if (!subtitle.isNullOrBlank()) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Light,
                    ),
                    color = onBg.copy(alpha = 0.58f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun ZunePinTile(
    item: ShelfItem,
    onClick: () -> Unit,
    onLongPress: (() -> Unit)?,
    modifier: Modifier = Modifier,
    showLabel: Boolean = true,
) {
    Box(
        modifier = modifier
            .metroTilt(maxAngle = 5f)
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .longPressMenuClickable(onClick = onClick, onLongClick = onLongPress)
            .contextClick(onLongPress),
    ) {
        AsyncImage(
            model = item.thumbnailUrl.artworkAt(CARD_ART_PX),
            contentDescription = item.title,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
        )
        if (showLabel) {
            Box(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            listOf(Color.Transparent, Color.Black.copy(alpha = 0.78f)),
                        ),
                    )
                    .padding(horizontal = 6.dp, vertical = 4.dp),
            ) {
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.labelMedium.copy(
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                    ),
                    color = Color.White,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}
