package com.music.bitchord.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.halilibo.richtext.markdown.Markdown
import com.halilibo.richtext.ui.RichTextStyle
import com.halilibo.richtext.ui.material3.RichText
import com.music.bitchord.R
import com.music.bitchord.data.AppUpdateChecker
import com.music.bitchord.ui.theme.ZunePink
import com.music.bitchord.ui.theme.metroTilt
import dev.chrisbanes.haze.HazeState
import java.util.Locale

/** Shared Metro dialog metrics: sharp 0dp corners, clean dark scrim, uniform action height. */
internal val ALERT_WIDTH = 312.dp
internal val ALERT_CORNER = 0.dp
internal val ACTION_HEIGHT = 44.dp

internal val SCRIM_COLOR = Color.Black.copy(alpha = 0.72f)

private val DOWNLOAD_ROW_HEIGHT = 4.dp
private val NOTES_MAX_HEIGHT = 220.dp

/**
 * Metro-styled OTA Software Update dialog with sharp corners, Zune accent strip,
 * light Windows Phone typography, release notes, and rectangular Metro action buttons.
 */
@Composable
fun UpdateAvailableDialog(
    version: String,
    notes: String?,
    hazeState: HazeState,
    onDismiss: () -> Unit,
    onDownload: () -> Unit,
    onCancelDownload: () -> Unit,
    onInstall: () -> Unit,
    onOpenReleasePage: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val state by AppUpdateChecker.download.collectAsStateWithLifecycle()

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(SCRIM_COLOR)
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() },
                onClick = onDismiss,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            modifier = Modifier
                .width(ALERT_WIDTH)
                .clip(RectangleShape)
                .background(MaterialTheme.colorScheme.surface)
                .border(1.5.dp, MaterialTheme.colorScheme.outline, RectangleShape)
                .clickable(
                    indication = null,
                    interactionSource = remember { MutableInteractionSource() },
                    onClick = {},
                ),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(3.dp)
                    .background(ZunePink),
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 18.dp),
            ) {
                Text(
                    text = "OTA UPDATE · V$version".uppercase(Locale.ROOT),
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.SemiBold,
                        letterSpacing = 1.1.sp,
                    ),
                    color = ZunePink,
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = stringResource(R.string.software_update).lowercase(Locale.ROOT),
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Light,
                        letterSpacing = (-0.6).sp,
                    ),
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = when (state) {
                        is AppUpdateChecker.DownloadState.Downloading ->
                            stringResource(R.string.update_downloading_body, version)
                        is AppUpdateChecker.DownloadState.Ready ->
                            stringResource(R.string.update_ready_body, version)
                        is AppUpdateChecker.DownloadState.Failed ->
                            stringResource(R.string.update_failed_body, version)
                        else ->
                            stringResource(R.string.update_available_body, version)
                    },
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontSize = 14.sp,
                        lineHeight = 19.sp,
                    ),
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.86f),
                )

                val downloading = state as? AppUpdateChecker.DownloadState.Downloading
                if (downloading != null || state is AppUpdateChecker.DownloadState.Failed) {
                    Box(
                        Modifier
                            .padding(top = 14.dp)
                            .fillMaxWidth()
                            .height(DOWNLOAD_ROW_HEIGHT)
                            .background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.16f)),
                    ) {
                        if (downloading != null && downloading.fraction > 0f) {
                            Box(
                                Modifier
                                    .fillMaxWidth(downloading.fraction)
                                    .height(DOWNLOAD_ROW_HEIGHT)
                                    .background(ZunePink),
                            )
                        }
                    }
                }
                if (state is AppUpdateChecker.DownloadState.Failed) {
                    Text(
                        text = (state as AppUpdateChecker.DownloadState.Failed).message,
                        modifier = Modifier.padding(top = 6.dp),
                        style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp),
                        color = MaterialTheme.colorScheme.error,
                    )
                }

                if (!notes.isNullOrBlank()) {
                    Spacer(Modifier.height(14.dp))
                    AlertRule()
                    Text(
                        text = stringResource(R.string.whats_new).lowercase(Locale.ROOT),
                        modifier = Modifier.padding(top = 10.dp),
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontWeight = FontWeight.SemiBold,
                            letterSpacing = 0.4.sp,
                        ),
                        color = ZunePink,
                    )
                    Box(
                        modifier = Modifier
                            .padding(top = 6.dp)
                            .heightIn(max = NOTES_MAX_HEIGHT)
                            .verticalScroll(rememberScrollState()),
                    ) {
                        CompositionLocalProvider(LocalContentColor provides MaterialTheme.colorScheme.onSurface) {
                            RichText(style = RichTextStyle.Default) {
                                Markdown(notes)
                            }
                        }
                    }
                }

                Spacer(Modifier.height(18.dp))
                when (state) {
                    is AppUpdateChecker.DownloadState.Downloading -> {
                        MetroDialogButton(
                            label = stringResource(R.string.cancel),
                            primary = false,
                            onClick = onCancelDownload,
                            modifier = Modifier.fillMaxWidth(),
                        )
                    }
                    is AppUpdateChecker.DownloadState.Ready -> {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            MetroDialogButton(
                                label = stringResource(R.string.later),
                                primary = false,
                                onClick = onDismiss,
                                modifier = Modifier.weight(1f),
                            )
                            MetroDialogButton(
                                label = stringResource(R.string.install_now),
                                primary = true,
                                onClick = onInstall,
                                modifier = Modifier.weight(1f),
                            )
                        }
                    }
                    is AppUpdateChecker.DownloadState.Failed -> {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            MetroDialogButton(
                                label = stringResource(R.string.try_again),
                                primary = true,
                                onClick = onDownload,
                                modifier = Modifier.fillMaxWidth(),
                            )
                            MetroDialogButton(
                                label = stringResource(R.string.open_releases_page),
                                primary = false,
                                onClick = onOpenReleasePage,
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }
                    }
                    else -> {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            MetroDialogButton(
                                label = stringResource(R.string.later),
                                primary = false,
                                onClick = onDismiss,
                                modifier = Modifier.weight(1f),
                            )
                            MetroDialogButton(
                                label = stringResource(R.string.download_now),
                                primary = true,
                                onClick = onDownload,
                                modifier = Modifier.weight(1f),
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * Reusable Windows Phone / Metro UI dialog replacement for stock Material [AlertDialog].
 */
@Composable
fun MetroDialog(
    onDismissRequest: () -> Unit,
    title: String,
    eyebrow: String? = null,
    confirmLabel: String? = null,
    onConfirm: (() -> Unit)? = null,
    confirmEnabled: Boolean = true,
    confirmDestructive: Boolean = false,
    dismissLabel: String? = null,
    onDismissButton: (() -> Unit)? = null,
    dismissEnabled: Boolean = true,
    body: @Composable () -> Unit,
) {
    Dialog(
        onDismissRequest = onDismissRequest,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth(0.88f)
                .width(ALERT_WIDTH)
                .clip(RectangleShape)
                .background(MaterialTheme.colorScheme.surface)
                .border(1.5.dp, MaterialTheme.colorScheme.outline, RectangleShape),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(3.dp)
                    .background(ZunePink),
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 18.dp),
            ) {
                if (eyebrow != null) {
                    Text(
                        text = eyebrow.uppercase(Locale.ROOT),
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.SemiBold,
                            letterSpacing = 1.1.sp,
                        ),
                        color = ZunePink,
                    )
                    Spacer(Modifier.height(4.dp))
                }
                Text(
                    text = title.lowercase(Locale.ROOT),
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Light,
                        letterSpacing = (-0.5).sp,
                    ),
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Spacer(Modifier.height(12.dp))
                body()
                if (confirmLabel != null || dismissLabel != null) {
                    Spacer(Modifier.height(18.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        if (dismissLabel != null && onDismissButton != null) {
                            MetroDialogButton(
                                label = dismissLabel,
                                primary = false,
                                enabled = dismissEnabled,
                                onClick = onDismissButton,
                                modifier = Modifier.weight(1f),
                            )
                        }
                        if (confirmLabel != null && onConfirm != null) {
                            MetroDialogButton(
                                label = confirmLabel,
                                primary = !confirmDestructive,
                                destructive = confirmDestructive,
                                enabled = confirmEnabled,
                                onClick = onConfirm,
                                modifier = Modifier.weight(1f),
                            )
                        }
                    }
                }
            }
        }
    }
}

/** Crisp rectangular Metro UI action button used in dialogs. */
@Composable
internal fun MetroDialogButton(
    label: String,
    primary: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    destructive: Boolean = false,
) {
    val bgColor = when {
        destructive -> MaterialTheme.colorScheme.error
        primary -> ZunePink
        else -> Color.Transparent
    }
    val borderColor = when {
        destructive -> MaterialTheme.colorScheme.error
        primary -> ZunePink
        else -> MaterialTheme.colorScheme.onSurface.copy(alpha = if (enabled) 0.78f else 0.3f)
    }
    val textColor = when {
        destructive || primary -> Color.White
        else -> MaterialTheme.colorScheme.onSurface.copy(alpha = if (enabled) 1f else 0.4f)
    }
    Box(
        modifier = modifier
            .height(ACTION_HEIGHT)
            .metroTilt(enabled = enabled, maxAngle = 4f)
            .clip(RectangleShape)
            .background(if (enabled) bgColor else bgColor.copy(alpha = 0.4f))
            .border(1.5.dp, borderColor, RectangleShape)
            .clickable(enabled = enabled, onClick = onClick)
            .padding(horizontal = 12.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = label.lowercase(Locale.ROOT),
            style = MaterialTheme.typography.titleMedium.copy(
                fontSize = 15.sp,
                fontWeight = if (primary || destructive) FontWeight.SemiBold else FontWeight.Light,
            ),
            color = textColor,
            maxLines = 1,
        )
    }
}

/** Metro dialog action row shared across alerts. */
@Composable
internal fun AlertAction(
    label: String,
    emphasised: Boolean,
    onClick: () -> Unit,
    enabled: Boolean = true,
    destructive: Boolean = false,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val accentBg = when {
        destructive -> MaterialTheme.colorScheme.error.copy(alpha = 0.14f)
        emphasised -> ZunePink.copy(alpha = 0.16f)
        pressed -> MaterialTheme.colorScheme.onSurface.copy(alpha = 0.09f)
        else -> Color.Transparent
    }
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(ACTION_HEIGHT)
            .metroTilt(enabled = enabled, maxAngle = 3f)
            .background(if (pressed && emphasised) ZunePink.copy(alpha = 0.28f) else accentBg)
            .clickable(
                enabled = enabled,
                indication = null,
                interactionSource = interactionSource,
                onClick = onClick,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = label.lowercase(Locale.ROOT),
            style = MaterialTheme.typography.bodyLarge.copy(
                fontSize = 16.sp,
                fontWeight = if (emphasised) FontWeight.SemiBold else FontWeight.Light,
            ),
            color = when {
                destructive -> MaterialTheme.colorScheme.error
                emphasised -> ZunePink
                else -> MaterialTheme.colorScheme.onSurface
            }.copy(alpha = if (enabled) 1f else 0.4f),
        )
    }
}

/** Hairline separator inside Metro cards. */
@Composable
internal fun AlertRule(modifier: Modifier = Modifier) {
    Box(
        modifier
            .fillMaxWidth()
            .height(0.5.dp)
            .background(MaterialTheme.colorScheme.outline),
    )
}
