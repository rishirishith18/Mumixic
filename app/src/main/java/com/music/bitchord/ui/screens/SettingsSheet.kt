package com.music.bitchord.ui.screens

import com.music.bitchord.wear.WatchInstaller
import android.content.Context
import android.content.Intent
import android.media.AudioFormat
import android.media.audiofx.AudioEffect
import android.net.Uri
import android.provider.Settings
import android.widget.Toast
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import com.music.bitchord.ui.components.MetroPageContent
import androidx.compose.foundation.background
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.ScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Notes
import androidx.compose.material.icons.automirrored.rounded.VolumeOff
import androidx.compose.material.icons.rounded.Animation
import androidx.compose.material.icons.rounded.Apps
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.BlurOff
import androidx.compose.material.icons.rounded.BlurOn
import androidx.compose.material.icons.rounded.Brightness4
import androidx.compose.material.icons.rounded.Cached
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Cloud
import androidx.compose.material.icons.rounded.DeleteSweep
import androidx.compose.material.icons.rounded.Dns
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.FileDownload
import androidx.compose.material.icons.rounded.FileUpload
import androidx.compose.material.icons.rounded.FilterAlt
import androidx.compose.material.icons.rounded.Folder
import androidx.compose.material.icons.rounded.Fullscreen
import androidx.compose.material.icons.rounded.Gradient
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Image
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material.icons.rounded.LibraryMusic
import androidx.compose.material.icons.rounded.LocalOffer
import androidx.compose.material.icons.rounded.MusicOff
import androidx.compose.material.icons.rounded.MotionPhotosOff
import androidx.compose.material.icons.rounded.Extension
import androidx.compose.material.icons.rounded.Draw
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.PlaylistPlay
import androidx.compose.material.icons.rounded.SignalCellularAlt
import androidx.compose.material.icons.rounded.SmartDisplay
import androidx.compose.material.icons.rounded.Storage
import androidx.compose.material.icons.rounded.SurroundSound
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material.icons.rounded.VolumeOff
import androidx.compose.material.icons.rounded.WebAssetOff
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.activity.compose.BackHandler
import androidx.compose.material3.IconButton
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Waves
import androidx.compose.material.icons.rounded.Wifi
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatDelegate
import com.music.bitchord.data.lyrics.translationLanguageName
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.scale
import androidx.compose.foundation.border
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.Layout
import kotlin.math.abs
import kotlin.math.floor
import com.music.bitchord.ui.components.MetroDialog
import com.music.bitchord.ui.components.MetroDialogButton
import com.music.bitchord.ui.theme.MetroExpoIn
import com.music.bitchord.ui.theme.MetroExpoOut
import com.music.bitchord.ui.theme.ZunePink
import com.music.bitchord.ui.theme.metroTilt
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.viewinterop.AndroidView
import com.music.bitchord.AppIcon
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withLink
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.SingletonImageLoader
import coil3.compose.AsyncImage
import com.music.bitchord.playback.AudioCache
import com.music.bitchord.ui.components.isGlassSupported
import com.music.bitchord.ui.components.languageDisplayNameRes
import com.music.bitchord.ui.components.MessageState
import com.music.bitchord.ui.components.SearchField
import com.music.bitchord.ui.components.thumbnailBorder
import com.music.bitchord.ui.icons.BitChordIcons
import com.music.bitchord.ui.performance.resolvePerformanceRefreshRate
import com.music.bitchord.ui.performance.supportedPerformanceRefreshRates
import com.music.bitchord.data.model.Account
import com.music.bitchord.data.LocalMediaRepository
import com.music.bitchord.data.NerdStats
import com.music.bitchord.data.scrobbling.LastFM
import com.music.bitchord.data.listentogether.ListenTogether
import com.music.bitchord.data.settings.AppSettings
import com.music.bitchord.data.settings.MetroAnimationSpeed
import com.music.bitchord.data.settings.OutputPcmMode
import com.music.bitchord.data.settings.NowPlayingMode
import com.music.bitchord.playback.AudioOutputStatus
import com.music.bitchord.data.settings.AutomixPerformanceMode
import com.music.bitchord.R
import com.music.bitchord.data.sources.DeviceCodecs
import com.music.bitchord.data.settings.AudioQuality
import com.music.bitchord.data.settings.DownloadQuality
import com.music.bitchord.data.settings.ThemeMode
import com.music.bitchord.data.stats.Backup
import com.music.bitchord.data.settings.AppFont
import com.music.bitchord.ui.theme.appFontFamily
import com.music.bitchord.ui.player.fullBleedArtworkAvailable
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlin.math.roundToInt
import java.util.Locale

/**
 * Grouped settings, in the shape phones have taught people to expect: inset
 * cards of rows, a leading glyph per row, the current value on the right, and a
 * plain-language footer under any group whose effect isn't obvious from its
 * title. Anything with more than two choices opens a sheet rather than pushing
 * a row of chips into the layout.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    /** The window's width, for the gates that depend on it. */
    windowWidth: Dp,
    signedIn: Boolean,
    account: Account?,
    onSignIn: () -> Unit,
    onSignOut: () -> Unit,
    onAccountScrobbling: () -> Unit,
    onEqualizer: () -> Unit,
    onOpenReplay: () -> Unit,
    onLyricsSources: () -> Unit,
    onTranslationLanguage: () -> Unit,
    onSources: () -> Unit,
    onListenTogether: () -> Unit,
    onWearOs: () -> Unit,
    onSpotifyCanvasAuth: () -> Unit,
    onAppLanguage: () -> Unit,
    onEditSignatureApi: () -> Unit,
    onCheckForUpdates: (() -> Unit)? = null,
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current

    val wifiQuality by AppSettings.audioQualityWifi.collectAsStateWithLifecycle()
    val cellularQuality by AppSettings.audioQualityCellular.collectAsStateWithLifecycle()
    val metered by AppSettings.meteredConnection.collectAsStateWithLifecycle()
    val crossfade by AppSettings.crossfadeSeconds.collectAsStateWithLifecycle()
    val smartFade by AppSettings.smartFadeEnabled.collectAsStateWithLifecycle()
    val headphonePreviousSkipsTrack by AppSettings.headphonePreviousSkipsTrack.collectAsStateWithLifecycle()
    val automixPerformance by AppSettings.automixPerformanceMode.collectAsStateWithLifecycle()
    val skipSilence by AppSettings.skipSilence.collectAsStateWithLifecycle()
    val dolbyAtmos by AppSettings.dolbyAtmos.collectAsStateWithLifecycle()
    // A property of the hardware, so it is read once rather than remembered
    // against a key that can never change — see [DeviceCodecs.playsDolbyAtmos],
    // which caches the codec-list walk for the life of the process.
    val dolbyAtmosSupported = DeviceCodecs.playsDolbyAtmos
    val spatialAudio by AppSettings.spatialAudio.collectAsStateWithLifecycle()
    val nerdStats by AppSettings.showNerdStats.collectAsStateWithLifecycle()
    val reduceAnimation by AppSettings.reduceAnimation.collectAsStateWithLifecycle()
    val metroAnimationSpeed by AppSettings.metroAnimationSpeed.collectAsStateWithLifecycle()
    val reduceDynamicBlur by AppSettings.reduceDynamicBlur.collectAsStateWithLifecycle()
    val showNavBarDock by AppSettings.showNavBarDock.collectAsStateWithLifecycle()
    val lyricsBlur by AppSettings.lyricsBlur.collectAsStateWithLifecycle()
    val animatedCanvas by AppSettings.animatedCanvas.collectAsStateWithLifecycle()
    val canvasOverCellular by AppSettings.canvasOverCellular.collectAsStateWithLifecycle()
    val signatureApiEnabled by AppSettings.signatureApiEnabled.collectAsStateWithLifecycle()
    val signatureApiUrl by AppSettings.signatureApiUrl.collectAsStateWithLifecycle()
    val fullBleedArtwork by AppSettings.fullBleedArtwork.collectAsStateWithLifecycle()
    val legacyMeshGradient by AppSettings.legacyMeshGradient.collectAsStateWithLifecycle()
    val syncedLyrics by AppSettings.syncedLyrics.collectAsStateWithLifecycle()
    val showSeekTrackLyrics by AppSettings.showSeekTrackLyrics.collectAsStateWithLifecycle()
    val showUpNextOnNowPlaying by AppSettings.showUpNextOnNowPlaying.collectAsStateWithLifecycle()
    val lyricsSources by AppSettings.lyricsSources.collectAsStateWithLifecycle()
    val translationLanguage by AppSettings.translationLanguage.collectAsStateWithLifecycle()
    val theme by AppSettings.themeMode.collectAsStateWithLifecycle()
    val customBackgroundUri by AppSettings.customBackgroundUri.collectAsStateWithLifecycle()
    val customBackgroundBrightness by AppSettings.customBackgroundBrightness.collectAsStateWithLifecycle()
    val appFont by AppSettings.appFont.collectAsStateWithLifecycle()
    val boldTypography by AppSettings.boldTypography.collectAsStateWithLifecycle()
    val metroAccentArgb by AppSettings.metroAccentArgb.collectAsStateWithLifecycle()
    var showFontDialog by remember { mutableStateOf(false) }
    val sessionId by AppSettings.audioSessionId.collectAsStateWithLifecycle()
    val outputPcmMode by AppSettings.outputPcmMode.collectAsStateWithLifecycle()
    val preferUsbDac by AppSettings.preferUsbDac.collectAsStateWithLifecycle()
    val loudnessNormalization by AppSettings.loudnessNormalization.collectAsStateWithLifecycle()
    val loudnessOffOnSpeaker by AppSettings.loudnessOffOnSpeaker.collectAsStateWithLifecycle()
    val outputStatus by AudioOutputStatus.current.collectAsStateWithLifecycle()
    val playingFormat by NerdStats.current.collectAsStateWithLifecycle()
    val playingDolbyAtmos = playingFormat?.isDolbyAtmos == true
    val cacheLimitBytes by AppSettings.audioCacheLimitBytes.collectAsStateWithLifecycle()
    val showCacheFolder by AppSettings.showCacheFolder.collectAsStateWithLifecycle()
    val downloadQuality by AppSettings.downloadQuality.collectAsStateWithLifecycle()
    val wifiOnlyDownloads by AppSettings.wifiOnlyDownloads.collectAsStateWithLifecycle()
    val exportDownloads by AppSettings.exportDownloads.collectAsStateWithLifecycle()
    val stopOnTaskRemoved by AppSettings.stopOnTaskRemoved.collectAsStateWithLifecycle()
    val hideVolumeBar by AppSettings.hideVolumeBar.collectAsStateWithLifecycle()
    val hideStatusBarInPlayer by AppSettings.hideStatusBarInPlayer.collectAsStateWithLifecycle()
    val hideSongStatus by AppSettings.hideSongStatus.collectAsStateWithLifecycle()
    val showQueueHistory by AppSettings.showQueueHistory.collectAsStateWithLifecycle()
    val swipeToPlayNext by AppSettings.swipeToPlayNext.collectAsStateWithLifecycle()
    val dontRepeatSuggestions by AppSettings.dontRepeatSuggestions.collectAsStateWithLifecycle()
    val preferMusicOnly by AppSettings.preferMusicOnly.collectAsStateWithLifecycle()
    val smartVersionAlignment by AppSettings.smartVersionAlignment.collectAsStateWithLifecycle()
    val filterNonMusicAudio by AppSettings.filterNonMusicAudio.collectAsStateWithLifecycle()
    val localMusicFolderUri by AppSettings.localMusicFolderUri.collectAsStateWithLifecycle()
    val highPerformanceMode by AppSettings.highPerformanceMode.collectAsStateWithLifecycle()
    val performanceRefreshRate by AppSettings.performanceRefreshRate.collectAsStateWithLifecycle()
    val currentDisplay = LocalView.current.display
    val supportedRefreshRates = remember(currentDisplay) {
        currentDisplay.supportedPerformanceRefreshRates()
    }
    val selectedPerformanceRefreshRate = remember(currentDisplay, performanceRefreshRate) {
        currentDisplay.resolvePerformanceRefreshRate(performanceRefreshRate)
    }

    LaunchedEffect(selectedPerformanceRefreshRate, performanceRefreshRate) {
        if (selectedPerformanceRefreshRate != performanceRefreshRate) {
            AppSettings.setPerformanceRefreshRate(selectedPerformanceRefreshRate)
        }
    }

    // Scrobbling states
    val lastfmEnabled by AppSettings.lastfmEnabled.collectAsStateWithLifecycle()
    val lastfmUsername by AppSettings.lastfmUsername.collectAsStateWithLifecycle()
    val lastfmSessionKey by AppSettings.lastfmSessionKey.collectAsStateWithLifecycle()
    val lastfmScrobbleEnabled by AppSettings.lastfmScrobbleEnabled.collectAsStateWithLifecycle()
    val lastfmNowPlayingEnabled by AppSettings.lastfmNowPlaying.collectAsStateWithLifecycle()
    val scrobbleMinDuration by AppSettings.scrobbleMinDuration.collectAsStateWithLifecycle()
    val scrobbleDelayPercent by AppSettings.scrobbleDelayPercent.collectAsStateWithLifecycle()
    val scrobbleDelaySeconds by AppSettings.scrobbleDelaySeconds.collectAsStateWithLifecycle()
    val listenBrainzEnabled by AppSettings.listenBrainzEnabled.collectAsStateWithLifecycle()
    val listenBrainzToken by AppSettings.listenBrainzToken.collectAsStateWithLifecycle()

    val replayGenres by AppSettings.replayGenres.collectAsStateWithLifecycle()

    // Read here so the row can say "In a party · ABC123" rather than making
    // somebody open the screen to find out whether they are still in one.
    val party by ListenTogether.state.collectAsStateWithLifecycle()

    // Filters the rows below — see [SettingsSearch]. Blank shows everything,
    // exactly as if the field weren't there.
    var searchQuery by remember { mutableStateOf("") }
    var picking by remember { mutableStateOf<QualityTarget?>(null) }
    var pickingDownloadQuality by remember { mutableStateOf(false) }
    var pickingAutomixPerformance by remember { mutableStateOf(false) }
    // What the last export or import did, shown on the row that did it rather
    // than as a toast: a backup is the one action here whose outcome nobody can
    // check by looking at the app afterwards. Held per direction, or an import's
    // result reports itself under the word "Export".
    var exportStatus by remember { mutableStateOf<String?>(null) }
    var importStatus by remember { mutableStateOf<String?>(null) }
    var confirmImport by remember { mutableStateOf(false) }
    var confirmClearSongCache by remember { mutableStateOf(false) }
    var showPerformanceWarning by remember { mutableStateOf(false) }
    var showPerformanceConfirmation by remember { mutableStateOf(false) }
    val backupScope = rememberCoroutineScope()

    val batterySettingsLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult(),
    ) {
        showPerformanceConfirmation = true
    }
    val localMusicFolderPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocumentTree(),
    ) { folder ->
        if (folder == null) return@rememberLauncherForActivityResult
        runCatching {
            context.contentResolver.takePersistableUriPermission(
                folder,
                Intent.FLAG_GRANT_READ_URI_PERMISSION,
            )
        }
        AppSettings.setLocalMusicFolderUri(folder.toString())
    }
    val customBackgroundPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent(),
    ) { imageUri ->
        if (imageUri != null) {
            backupScope.launch(Dispatchers.IO) {
                runCatching {
                    // Clean up any previously saved custom background files
                    val oldFiles = context.filesDir.listFiles { f ->
                        f.name.startsWith("custom_bg_") || f.name == "custom_background.jpg"
                    }
                    oldFiles?.forEach { it.delete() }

                    val timestamp = System.currentTimeMillis()
                    val destFile = java.io.File(context.filesDir, "custom_bg_$timestamp.jpg")
                    context.contentResolver.openInputStream(imageUri)?.use { input ->
                        destFile.outputStream().use { output ->
                            input.copyTo(output)
                        }
                    }
                    AppSettings.setCustomBackgroundUri(android.net.Uri.fromFile(destFile).toString())
                }
            }
        }
    }

    /**
     * Both halves go through the system document picker rather than a path of
     * this app's own choosing. That is what puts the file somewhere the user can
     * actually find it — Drive, Files, a folder they already back up — and it
     * means neither direction needs a storage permission, since the grant
     * arrives with the document they picked.
     */
    val exportPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("application/json"),
    ) { target ->
        if (target == null) return@rememberLauncherForActivityResult
        backupScope.launch {
            exportStatus = Backup.exportTo(context, target).fold(
                onSuccess = { months ->
                    context.getString(R.string.export_succeeded, context.countOfMonths(months))
                },
                onFailure = {
                    context.getString(R.string.export_failed, it.message ?: context.getString(R.string.unknown_error))
                },
            )
        }
    }
    val importPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument(),
    ) { source ->
        if (source == null) return@rememberLauncherForActivityResult
        backupScope.launch {
            importStatus = Backup.importFrom(context, source).fold(
                onSuccess = {
                    context.getString(R.string.import_succeeded, context.countOfMonths(it.months), it.from)
                },
                onFailure = {
                    context.getString(R.string.import_failed, it.message ?: context.getString(R.string.unknown_error))
                },
            )
        }
    }
    var showListenBrainzTokenDialog by remember { mutableStateOf(false) }
    var showLastfmLoginDialog by remember { mutableStateOf(false) }
    val scrobbleScope = rememberCoroutineScope()

    val version = remember(context) {
        runCatching {
            context.packageManager.getPackageInfo(context.packageName, 0).versionName
        }.getOrNull() ?: "1.0"
    }

    // Made fresh on every pass rather than remembered: it tallies the rows
    // that answered to the query, and that tally has to start from zero each
    // time the query changes.
    val search = SettingsSearch(searchQuery)

    // What is left after a keystroke is a different list, and the offset the
    // last one was scrolled to means nothing in it.
    val scrollState = rememberSaveable(saver = ScrollState.Saver) { ScrollState(0) }
    var isFirstSearchComposition by remember { mutableStateOf(true) }
    LaunchedEffect(searchQuery) {
        if (isFirstSearchComposition && searchQuery.isEmpty()) {
            // Skip the initial composition during Activity recreation:
            // rememberSaveable already restored the scroll position.
            isFirstSearchComposition = false
        } else {
            isFirstSearchComposition = false
            scrollState.scrollTo(0)
        }
    }

    var selectedHubGroup by rememberSaveable { mutableStateOf<SettingsCategory?>(null) }
    val pivotTabs = remember { listOf(SettingsPivot.SYSTEM, SettingsPivot.ALL, SettingsPivot.ADVANCED) }
    val pagerState = rememberPagerState(initialPage = 0) { pivotTabs.size }
    val pageScrolls = List(pivotTabs.size) { rememberSaveable(it, saver = ScrollState.Saver) { ScrollState(0) } }
    val currentAccentName = com.music.bitchord.ui.theme.MetroAccentPalette
        .firstOrNull { it.argb == metroAccentArgb }?.name ?: "custom"

    LaunchedEffect(selectedHubGroup) {
        if (searchQuery.isEmpty()) {
            scrollState.scrollTo(0)
        }
    }

    BackHandler(enabled = selectedHubGroup != null) {
        selectedHubGroup = null
    }

    val isSearching = searchQuery.isNotBlank()

    @Composable
    fun RenderSettingsGroups(
        targetCategory: SettingsCategory,
        includeAdvanced: Boolean,
        pageScroll: ScrollState,
    ) {
        val showAccountGroup = isSearching || targetCategory == SettingsCategory.ALL || targetCategory == SettingsCategory.ACCOUNT
        val showAudioGroup = isSearching || targetCategory == SettingsCategory.ALL || targetCategory == SettingsCategory.AUDIO
        val showPlaybackGroup = isSearching || targetCategory == SettingsCategory.ALL || targetCategory == SettingsCategory.PLAYBACK
        val showAppearanceGroup = isSearching || targetCategory == SettingsCategory.ALL || targetCategory == SettingsCategory.APPEARANCE
        val showDownloadsStorageGroup = isSearching || targetCategory == SettingsCategory.ALL || targetCategory == SettingsCategory.DOWNLOADS_STORAGE
        val showLibraryGroup = isSearching || targetCategory == SettingsCategory.ALL || targetCategory == SettingsCategory.LIBRARY
        val showAdvanced = isSearching || includeAdvanced || targetCategory == SettingsCategory.ALL || targetCategory == SettingsCategory.ADVANCED
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(pageScroll)
                .padding(bottom = contentPadding.calculateBottomPadding() + 16.dp),
        ) {
        if (showAccountGroup) {
            SearchableSettingsGroup(search, header = "account & social") {
                val accountTitle = stringResource(R.string.account_integrations)
                row(accountTitle, "scrobbling", "last.fm", "listenbrainz") {
                    SettingsRow(
                        icon = Icons.Rounded.Person,
                        title = accountTitle,
                        subtitle = account?.email?.takeIf { it.isNotBlank() }
                            ?: stringResource(if (signedIn) R.string.signed_in else R.string.not_signed_in),
                        onClick = onAccountScrobbling,
                    )
                }
                val listenTogetherTitle = stringResource(R.string.listen_together)
                row(listenTogetherTitle, "jam", "party", "sync", "friends") {
                    SettingsRow(
                        icon = Icons.Rounded.Groups,
                        title = listenTogetherTitle,
                        subtitle = party.code?.let {
                            stringResource(R.string.listen_together_in_party, it)
                        } ?: stringResource(R.string.listen_together_subtitle),
                        badge = party.members.size.takeIf { party.inParty && it > 1 }?.toString(),
                        onClick = onListenTogether,
                    )
                }
            }
        }

        if (showAudioGroup) {
            SearchableSettingsGroup(search, header = stringResource(R.string.audio_quality)) {
                val onWifiTitle = stringResource(R.string.on_wifi)
                row(onWifiTitle, "wi-fi", "streaming quality") {
                    SettingsRow(
                        icon = Icons.Rounded.Wifi,
                        title = onWifiTitle,
                        badge = stringResource(R.string.in_use).takeIf { metered == false },
                        value = wifiQuality.localizedLabel(),
                        onClick = { picking = QualityTarget.WIFI },
                    )
                }
                val onMobileDataTitle = stringResource(R.string.on_mobile_data)
                row(onMobileDataTitle, "cellular", "streaming quality") {
                    SettingsRow(
                        icon = Icons.Rounded.SignalCellularAlt,
                        title = onMobileDataTitle,
                        badge = stringResource(R.string.in_use).takeIf { metered == true },
                        value = cellularQuality.localizedLabel(),
                        onClick = { picking = QualityTarget.CELLULAR },
                    )
                }
                val dolbyAtmosTitle = stringResource(R.string.dolby_atmos)
                row(dolbyAtmosTitle, "surround", "e-ac-3") {
                    SettingsRow(
                        iconPainter = painterResource(R.drawable.ic_dolby_atmos),
                        title = dolbyAtmosTitle,
                        subtitle = stringResource(
                            if (dolbyAtmosSupported) {
                                R.string.dolby_atmos_subtitle
                            } else {
                                R.string.dolby_atmos_unavailable
                            },
                        ),
                        enabled = dolbyAtmosSupported,
                        trailing = {
                            com.music.bitchord.ui.components.IosSwitch(
                                checked = dolbyAtmos && dolbyAtmosSupported,
                                onCheckedChange = AppSettings::setDolbyAtmos,
                                enabled = dolbyAtmosSupported,
                            )
                        },
                        onClick = { AppSettings.setDolbyAtmos(!dolbyAtmos) },
                    )
                }
            }
        }

        if (showDownloadsStorageGroup) {
            SearchableSettingsGroup(search, header = stringResource(R.string.downloads)) {
                val downloadQualityTitle = stringResource(R.string.download_quality)
                row(downloadQualityTitle, "offline", "lossless") {
                    SettingsRow(
                        icon = Icons.Rounded.Download,
                        title = downloadQualityTitle,
                        subtitle = stringResource(R.string.download_quality_subtitle, downloadQuality.perTrack),
                        value = downloadQuality.localizedLabel(),
                        onClick = { pickingDownloadQuality = true },
                    )
                }
                val downloadWifiOnlyTitle = stringResource(R.string.download_wifi_only)
                row(downloadWifiOnlyTitle, "wi-fi", "cellular", divided = false) {
                    SettingsSubRow(
                        title = downloadWifiOnlyTitle,
                        checked = wifiOnlyDownloads,
                        onCheckedChange = AppSettings::setWifiOnlyDownloads,
                        badge = stringResource(R.string.blocking).takeIf { wifiOnlyDownloads && metered == true },
                    )
                }
            }
        }

        if (showPlaybackGroup) {
            SearchableSettingsGroup(search, header = stringResource(R.string.playback)) {
                val equalizerTitle = stringResource(R.string.equalizer)
                row(equalizerTitle, "eq", "bass", "treble") {
                    SettingsRow(
                        icon = Icons.Rounded.Tune,
                        title = equalizerTitle,
                        subtitle = stringResource(R.string.equalizer_subtitle),
                        onClick = onEqualizer,
                    )
                }
                val preferMusicOnlyTitle = stringResource(R.string.prefer_music_only)
                row(preferMusicOnlyTitle, "video", "audio", "music video") {
                    SettingsRow(
                        icon = Icons.Rounded.SmartDisplay,
                        title = preferMusicOnlyTitle,
                        subtitle = stringResource(R.string.prefer_music_only_subtitle),
                        trailing = {
                            com.music.bitchord.ui.components.IosSwitch(
                                checked = preferMusicOnly,
                                onCheckedChange = AppSettings::setPreferMusicOnly,
                            )
                        },
                        onClick = { AppSettings.setPreferMusicOnly(!preferMusicOnly) },
                    )
                }
                val loudnessTitle = stringResource(R.string.loudness_normalization)
                row(loudnessTitle, "loudness", "volume", "normalize", "replaygain", "lufs") {
                    SettingsRow(
                        icon = Icons.Rounded.VolumeUp,
                        title = loudnessTitle,
                        subtitle = stringResource(R.string.loudness_normalization_subtitle),
                        trailing = {
                            com.music.bitchord.ui.components.IosSwitch(
                                checked = loudnessNormalization,
                                onCheckedChange = AppSettings::setLoudnessNormalization,
                            )
                        },
                        onClick = { AppSettings.setLoudnessNormalization(!loudnessNormalization) },
                    )
                }
                if (!smartFade) {
                    val crossfadeTitle = stringResource(R.string.crossfade)
                    row(crossfadeTitle, "fade", "gapless") {
                        SliderRow(
                            icon = Icons.Rounded.Waves,
                            title = crossfadeTitle,
                            subtitle = stringResource(R.string.crossfade_subtitle),
                            value = if (crossfade == 0) stringResource(R.string.off) else "${crossfade}s",
                            sliderValue = crossfade.toFloat(),
                            onSliderValue = { AppSettings.setCrossfadeSeconds(it.roundToInt()) },
                            valueRange = 0f..12f,
                            steps = 11,
                        )
                    }
                }
                val automixTitle = stringResource(R.string.automix)
                row(automixTitle, "crossfade", "smart fade", "mix") {
                    SettingsRow(
                        icon = Icons.Rounded.AutoAwesome,
                        title = automixTitle,
                        subtitle = if (smartFade) {
                            stringResource(R.string.automix_enabled_subtitle)
                        } else {
                            stringResource(R.string.automix_disabled_subtitle)
                        },
                        trailing = {
                            com.music.bitchord.ui.components.IosSwitch(
                                checked = smartFade,
                                onCheckedChange = AppSettings::setSmartFadeEnabled,
                            )
                        },
                        onClick = { AppSettings.setSmartFadeEnabled(!smartFade) },
                    )
                }
                val headphonePrevTitle = stringResource(R.string.headphone_previous_skips_track)
                row(headphonePrevTitle, "headphone", "earphone", "bluetooth", "previous", "triple tap", "button", "skip", "track", "back") {
                    SettingsRow(
                        icon = ImageVector.vectorResource(R.drawable.ic_widget_previous),
                        title = headphonePrevTitle,
                        subtitle = stringResource(R.string.headphone_previous_skips_track_subtitle),
                        trailing = {
                            com.music.bitchord.ui.components.IosSwitch(
                                checked = headphonePreviousSkipsTrack,
                                onCheckedChange = AppSettings::setHeadphonePreviousSkipsTrack,
                            )
                        },
                        onClick = { AppSettings.setHeadphonePreviousSkipsTrack(!headphonePreviousSkipsTrack) },
                    )
                }
            }
        }

        if (showAppearanceGroup) {
            SearchableSettingsGroup(search, header = stringResource(R.string.appearance)) {
                val themeTitle = stringResource(R.string.theme)
                row(themeTitle, "dark mode", "light mode") {
                    SettingsRow(icon = Icons.Rounded.Brightness4, title = themeTitle)
                    SegmentedControl(
                        options = ThemeMode.entries.map { it.localizedLabel() },
                        selectedIndex = ThemeMode.entries.indexOf(theme),
                        onSelect = { AppSettings.setThemeMode(ThemeMode.entries[it]) },
                        modifier = Modifier.padding(start = ROW_INSET, end = ROW_INSET, bottom = 14.dp),
                    )
                }
                val accentColorTitle = "Accent colour"
                row(accentColorTitle, "accent", "colour", "color", "theme", "zune", "metro", "tiles") {
                    val currentAccentName = com.music.bitchord.ui.theme.MetroAccentPalette
                        .firstOrNull { it.argb == metroAccentArgb }?.name ?: "custom"
                    SettingsRow(
                        icon = Icons.Rounded.Gradient,
                        title = accentColorTitle,
                        subtitle = currentAccentName,
                    )
                    com.music.bitchord.ui.theme.MetroAccentGrid(
                        selectedArgb = metroAccentArgb,
                        onSelect = AppSettings::setMetroAccentArgb,
                        modifier = Modifier.padding(start = ROW_INSET, end = ROW_INSET, bottom = 14.dp),
                    )
                }
                val appFontTitle = "Typography & font"
                row(appFontTitle, "font", "typography", "text", "style") {
                    SettingsRow(
                        icon = Icons.Rounded.Draw,
                        title = appFontTitle,
                        subtitle = appFont.label,
                        onClick = { showFontDialog = true },
                    )
                }
                val boldTypographyTitle = "Bold typography"
                row(boldTypographyTitle, "bold", "font", "weight", "text", "typography") {
                    SettingsRow(
                        icon = Icons.Rounded.Draw,
                        title = boldTypographyTitle,
                        subtitle = "Use bold font weights across the app",
                        trailing = {
                            com.music.bitchord.ui.components.IosSwitch(
                                checked = boldTypography,
                                onCheckedChange = AppSettings::setBoldTypography,
                            )
                        },
                        onClick = { AppSettings.setBoldTypography(!boldTypography) },
                    )
                }
                val showNavBarDockTitle = "Show navbar dock"
                row(showNavBarDockTitle, "dock", "navbar", "navigation", "bar") {
                    SettingsRow(
                        icon = Icons.Rounded.SmartDisplay,
                        title = showNavBarDockTitle,
                        subtitle = "Display the floating bottom navigation bar and miniplayer dock",
                        trailing = {
                            com.music.bitchord.ui.components.IosSwitch(
                                checked = showNavBarDock,
                                onCheckedChange = AppSettings::setShowNavBarDock,
                            )
                        },
                        onClick = { AppSettings.setShowNavBarDock(!showNavBarDock) },
                    )
                }
                val syncedLyricsTitle = stringResource(R.string.synced_lyrics)
                row(syncedLyricsTitle, "lyrics", "translation", "lrclib", "musixmatch") {
                    SettingsRow(
                        icon = Icons.AutoMirrored.Rounded.Notes,
                        title = syncedLyricsTitle,
                        subtitle = stringResource(R.string.synced_lyrics_subtitle),
                        trailing = {
                            com.music.bitchord.ui.components.IosSwitch(
                                checked = syncedLyrics,
                                onCheckedChange = AppSettings::setSyncedLyrics,
                            )
                        },
                        onClick = { AppSettings.setSyncedLyrics(!syncedLyrics) },
                    )
                }
                val seekTrackLyricsTitle = "Lyrics on seek bar"
                row(seekTrackLyricsTitle, "lyrics", "seek", "track", "scrubber", "now playing") {
                    SettingsRow(
                        icon = Icons.AutoMirrored.Rounded.Notes,
                        title = seekTrackLyricsTitle,
                        subtitle = "Show current lyric preview above the progress bar",
                        trailing = {
                            com.music.bitchord.ui.components.IosSwitch(
                                checked = showSeekTrackLyrics,
                                onCheckedChange = AppSettings::setShowSeekTrackLyrics,
                            )
                        },
                        onClick = { AppSettings.setShowSeekTrackLyrics(!showSeekTrackLyrics) },
                    )
                }
                val showUpNextTitle = "Show Up Next on Now Playing"
                row(showUpNextTitle, "up next", "queue", "now playing", "banner", "player") {
                    SettingsRow(
                        icon = Icons.Rounded.PlaylistPlay,
                        title = showUpNextTitle,
                        subtitle = "Show the next track strip below the seek bar",
                        trailing = {
                            com.music.bitchord.ui.components.IosSwitch(
                                checked = showUpNextOnNowPlaying,
                                onCheckedChange = AppSettings::setShowUpNextOnNowPlaying,
                            )
                        },
                        onClick = { AppSettings.setShowUpNextOnNowPlaying(!showUpNextOnNowPlaying) },
                    )
                }
                val customBackgroundTitle = stringResource(R.string.custom_background)
                row(customBackgroundTitle, "wallpaper", "photo", "image") {
                    SettingsRow(
                        icon = Icons.Rounded.Image,
                        title = customBackgroundTitle,
                        subtitle = stringResource(
                            if (customBackgroundUri == null) R.string.custom_background_hint
                            else R.string.custom_background_active,
                        ),
                    )
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = ROW_INSET, end = ROW_INSET, bottom = 12.dp),
                    ) {
                        TextButton(onClick = { customBackgroundPicker.launch("image/*") }) {
                            Text(stringResource(R.string.choose_background))
                        }
                        if (customBackgroundUri != null) {
                            TextButton(onClick = {
                                backupScope.launch(Dispatchers.IO) {
                                    val files = context.filesDir.listFiles { f ->
                                        f.name.startsWith("custom_bg_") || f.name == "custom_background.jpg"
                                    }
                                    files?.forEach { it.delete() }
                                    AppSettings.setCustomBackgroundUri(null)
                                }
                            }) {
                                Text(stringResource(R.string.clear_background))
                            }
                        }
                    }
                    if (customBackgroundUri != null) {
                        SliderRow(
                            icon = Icons.Rounded.Brightness4,
                            title = "Background visibility",
                            value = "${(customBackgroundBrightness * 100).toInt()}%",
                            sliderValue = customBackgroundBrightness,
                            onSliderValue = AppSettings::setCustomBackgroundBrightness,
                            valueRange = 0.1f..1.0f,
                            steps = 18,
                            subtitle = "Adjust custom background brightness",
                        )
                    }
                }
            }
        }

        if (showLibraryGroup) {
            SearchableSettingsGroup(search, header = "library & system") {
                val localMusicFolderTitle = stringResource(R.string.local_music_folder)
                row(localMusicFolderTitle, "folder", "offline", "files", "local music") {
                    SettingsRow(
                        icon = Icons.Rounded.Folder,
                        title = localMusicFolderTitle,
                        subtitle = LocalMediaRepository.selectedFolderLabel(localMusicFolderUri)
                            ?: stringResource(R.string.all_audio_folders),
                        onClick = { localMusicFolderPicker.launch(null) },
                    )
                }
                val appLanguageTitle = stringResource(R.string.app_language)
                row(appLanguageTitle, "locale", "translate", "language") {
                    val selectedLanguage = AppCompatDelegate.getApplicationLocales().get(0)?.toLanguageTag()
                        ?: Locale.getDefault().toLanguageTag()
                    SettingsRow(
                        icon = Icons.Rounded.Language,
                        title = appLanguageTitle,
                        subtitle = stringResource(languageDisplayNameRes(selectedLanguage)),
                        onClick = onAppLanguage,
                    )
                }
                val checkUpdateTitle = "Check for updates"
                row(checkUpdateTitle, "update", "ota", "version", "github", "download") {
                    SettingsRow(
                        icon = Icons.Rounded.Download,
                        title = checkUpdateTitle,
                        subtitle = "Current version: v$version",
                        trailing = { Chevron() },
                        onClick = { onCheckForUpdates?.invoke() },
                    )
                }
            }
        }

        if (showAdvanced || showAudioGroup) {
            SearchableSettingsGroup(search, header = "Audio engine & output") {
                val outputPrecisionTitle = stringResource(R.string.output_precision)
                row(outputPrecisionTitle, "pcm", "bit depth", "sample rate", "dac") {
                    SettingsRow(
                        icon = Icons.Rounded.GraphicEq,
                        title = outputPrecisionTitle,
                        subtitle = buildString {
                            append(outputStatus.sink)
                            append(" · ")
                            append(outputStatus.deviceName)
                            (outputStatus.actualSampleRateHz ?: outputStatus.sampleRatesHz.firstOrNull())
                                ?.let { append(" · ${it / 1000.0} kHz") }
                            append(" · ")
                            append(AudioOutputStatus.encodingLabel(outputStatus))
                        },
                    )
                    SegmentedControl(
                        options = OutputPcmMode.entries.map(OutputPcmMode::label),
                        selectedIndex = OutputPcmMode.entries.indexOf(outputPcmMode),
                        onSelect = { AppSettings.setOutputPcmMode(OutputPcmMode.entries[it]) },
                        modifier = Modifier.padding(start = TEXT_INSET, end = ROW_INSET, bottom = 14.dp),
                    )
                }
                val preferUsbDacTitle = stringResource(R.string.prefer_usb_dac)
                row(preferUsbDacTitle, "headphone", "output") {
                    SettingsSubRow(
                        title = preferUsbDacTitle,
                        checked = preferUsbDac,
                        onCheckedChange = AppSettings::setPreferUsbDac,
                        badge = stringResource(R.string.connected).takeIf { outputStatus.isUsb },
                    )
                }
                val loudnessSpeakerTitle = stringResource(R.string.loudness_off_on_speaker)
                row(loudnessSpeakerTitle, "loudness", "speaker", "normalize") {
                    SettingsSubRow(
                        title = loudnessSpeakerTitle,
                        checked = loudnessOffOnSpeaker,
                        onCheckedChange = AppSettings::setLoudnessOffOnSpeaker,
                    )
                }
                val automixPerformanceTitle = stringResource(R.string.automix_performance)
                row(automixPerformanceTitle, "cpu", "battery") {
                    SettingsRow(
                        icon = Icons.Rounded.Tune,
                        title = automixPerformanceTitle,
                        subtitle = stringResource(R.string.automix_performance_subtitle),
                        value = automixPerformance.localizedLabel(),
                        onClick = { pickingAutomixPerformance = true },
                    )
                }
                val skipSilenceTitle = stringResource(R.string.skip_silence)
                row(skipSilenceTitle, "silence") {
                    SettingsRow(
                        icon = Icons.AutoMirrored.Rounded.VolumeOff,
                        title = skipSilenceTitle,
                        subtitle = if (outputStatus.actualEncoding == AudioFormat.ENCODING_PCM_FLOAT) {
                            stringResource(R.string.skip_silence_float_subtitle)
                        } else {
                            stringResource(R.string.skip_silence_subtitle)
                        },
                        trailing = {
                            com.music.bitchord.ui.components.IosSwitch(
                                checked = skipSilence,
                                onCheckedChange = AppSettings::setSkipSilence,
                            )
                        },
                        onClick = { AppSettings.setSkipSilence(!skipSilence) },
                    )
                }
                val spatialAudioTitle = stringResource(R.string.spatial_audio)
                row(spatialAudioTitle, "surround", "3d") {
                    SettingsRow(
                        icon = Icons.Rounded.SurroundSound,
                        title = spatialAudioTitle,
                        subtitle = if (playingDolbyAtmos) {
                            stringResource(R.string.spatial_audio_atmos_subtitle)
                        } else {
                            stringResource(R.string.spatial_audio_subtitle)
                        },
                        trailing = {
                            com.music.bitchord.ui.components.IosSwitch(
                                checked = spatialAudio,
                                onCheckedChange = AppSettings::setSpatialAudio,
                            )
                        },
                        onClick = { AppSettings.setSpatialAudio(!spatialAudio) },
                    )
                }
            }
        }

        if (showAdvanced || showAppearanceGroup) {
            SearchableSettingsGroup(search, header = "Interface & animations") {
                val animSpeedTitle = "Metro animation speed"
                row(animSpeedTitle, "animation", "speed", "motion", "metro", "slow", "normal", "fast") {
                    SettingsRow(
                        icon = Icons.Rounded.Tune,
                        title = animSpeedTitle,
                        subtitle = "${metroAnimationSpeed.label.lowercase(Locale.ROOT)} · page turns, tabs & tiles",
                    )
                    SegmentedControl(
                        options = MetroAnimationSpeed.entries.map { it.label.lowercase(Locale.ROOT) },
                        selectedIndex = MetroAnimationSpeed.entries.indexOf(metroAnimationSpeed),
                        onSelect = { AppSettings.setMetroAnimationSpeed(MetroAnimationSpeed.entries[it]) },
                        modifier = Modifier.padding(start = ROW_INSET, end = ROW_INSET, bottom = 14.dp),
                    )
                }
                val reduceAnimationTitle = stringResource(R.string.reduce_animation)
                row(reduceAnimationTitle, "motion") {
                    SettingsRow(
                        icon = Icons.Rounded.MotionPhotosOff,
                        title = reduceAnimationTitle,
                        subtitle = stringResource(R.string.reduce_animation_subtitle),
                        trailing = {
                            com.music.bitchord.ui.components.IosSwitch(
                                checked = reduceAnimation,
                                onCheckedChange = AppSettings::setReduceAnimation,
                            )
                        },
                        onClick = { AppSettings.setReduceAnimation(!reduceAnimation) },
                    )
                }
                val reduceDynamicBlurTitle = stringResource(R.string.reduce_dynamic_blur)
                row(reduceDynamicBlurTitle, "blur", "performance") {
                    SettingsRow(
                        icon = Icons.Rounded.BlurOff,
                        title = reduceDynamicBlurTitle,
                        subtitle = stringResource(R.string.reduce_dynamic_blur_subtitle),
                        trailing = {
                            com.music.bitchord.ui.components.IosSwitch(
                                checked = reduceDynamicBlur,
                                onCheckedChange = AppSettings::setReduceDynamicBlur,
                            )
                        },
                        onClick = { AppSettings.setReduceDynamicBlur(!reduceDynamicBlur) },
                    )
                }
                if (fullBleedArtworkAvailable(windowWidth)) {
                    val fullScreenCoverArtTitle = stringResource(R.string.full_screen_cover_art)
                    row(fullScreenCoverArtTitle, "artwork", "player") {
                        SettingsRow(
                            icon = Icons.Rounded.Fullscreen,
                            title = fullScreenCoverArtTitle,
                            subtitle = stringResource(R.string.full_screen_cover_art_subtitle),
                            trailing = {
                                com.music.bitchord.ui.components.IosSwitch(
                                    checked = fullBleedArtwork,
                                    onCheckedChange = AppSettings::setFullBleedArtwork,
                                )
                            },
                            onClick = { AppSettings.setFullBleedArtwork(!fullBleedArtwork) },
                        )
                    }
                }
                val legacyMeshGradientTitle = stringResource(R.string.legacy_mesh_gradient)
                row(legacyMeshGradientTitle, "background", "player") {
                    SettingsRow(
                        icon = Icons.Rounded.Gradient,
                        title = legacyMeshGradientTitle,
                        subtitle = stringResource(R.string.legacy_mesh_gradient_subtitle),
                        trailing = {
                            com.music.bitchord.ui.components.IosSwitch(
                                checked = legacyMeshGradient,
                                onCheckedChange = AppSettings::setLegacyMeshGradient,
                            )
                        },
                        onClick = { AppSettings.setLegacyMeshGradient(!legacyMeshGradient) },
                    )
                }
                val animatedCoverArtTitle = stringResource(R.string.animated_cover_art)
                row(animatedCoverArtTitle, "canvas", "video", "spotify") {
                    SettingsRow(
                        icon = Icons.Rounded.Animation,
                        title = animatedCoverArtTitle,
                        subtitle = stringResource(R.string.animated_cover_art_subtitle),
                        trailing = {
                            com.music.bitchord.ui.components.IosSwitch(
                                checked = animatedCanvas,
                                onCheckedChange = AppSettings::setAnimatedCanvas,
                            )
                        },
                        onClick = { AppSettings.setAnimatedCanvas(!animatedCanvas) },
                    )
                }
                if (animatedCanvas) {
                    val coverCellularTitle = stringResource(R.string.animated_cover_cellular)
                    row(coverCellularTitle, "canvas", "cellular", divided = false) {
                        SettingsSubRow(
                            title = coverCellularTitle,
                            checked = canvasOverCellular,
                            onCheckedChange = AppSettings::setCanvasOverCellular,
                        )
                    }
                    val spotifyCanvasTitle = stringResource(R.string.integrate_spotify_canvas)
                    row(spotifyCanvasTitle, "spotify", "canvas", divided = false) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(onClick = onSpotifyCanvasAuth)
                                .padding(start = ROW_INSET, end = ROW_INSET, top = 4.dp, bottom = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = spotifyCanvasTitle,
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onBackground,
                                modifier = Modifier.weight(1f),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                            Chevron()
                        }
                    }
                }
                val lyricsBlurTitle = stringResource(R.string.blur_unfocused_lyrics)
                row(lyricsBlurTitle, "lyrics", "blur") {
                    SettingsRow(
                        icon = Icons.Rounded.BlurOn,
                        title = lyricsBlurTitle,
                        subtitle = stringResource(R.string.blur_unfocused_lyrics_subtitle),
                        trailing = {
                            com.music.bitchord.ui.components.IosSwitch(
                                checked = lyricsBlur,
                                onCheckedChange = AppSettings::setLyricsBlur,
                            )
                        },
                        onClick = { AppSettings.setLyricsBlur(!lyricsBlur) },
                    )
                }
                val lyricsSourcesTitle = stringResource(R.string.lyrics_sources)
                row(lyricsSourcesTitle, "lyrics", "lrclib", "musixmatch") {
                    SettingsRow(
                        icon = Icons.Rounded.Language,
                        title = lyricsSourcesTitle,
                        subtitle = lyricsSources
                            .sortedBy { it.ordinal }
                            .joinToString(", ") { it.label }
                            .ifEmpty { stringResource(R.string.no_lyrics_sources_enabled) },
                        trailing = { Chevron() },
                        onClick = onLyricsSources,
                    )
                }
                val translationLanguageTitle = stringResource(R.string.translation_language)
                row(translationLanguageTitle, "lyrics", "translate") {
                    SettingsRow(
                        icon = Icons.Rounded.Translate,
                        title = translationLanguageTitle,
                        subtitle = if (translationLanguage.isBlank()) {
                            stringResource(R.string.translation_language_subtitle)
                        } else {
                            translationLanguageName(
                                translationLanguage,
                                AppCompatDelegate.getApplicationLocales().get(0) ?: Locale.getDefault(),
                            )
                        },
                        trailing = { Chevron() },
                        onClick = onTranslationLanguage,
                    )
                }
            }
        }

        if (showAdvanced) {
            SearchableSettingsGroup(search, header = stringResource(R.string.performance)) {
                val highPerformanceModeTitle = stringResource(R.string.high_performance_mode)
                row(highPerformanceModeTitle, "frame rate", "refresh rate", "hz", "battery", "smooth") {
                    SettingsRow(
                        icon = BitChordIcons.Performance,
                        title = highPerformanceModeTitle,
                        subtitle = if (highPerformanceMode) {
                            stringResource(R.string.high_performance_active, selectedPerformanceRefreshRate)
                        } else {
                            stringResource(R.string.high_performance_subtitle)
                        },
                        trailing = {
                            com.music.bitchord.ui.components.IosSwitch(
                                checked = highPerformanceMode,
                                onCheckedChange = { enabled ->
                                    if (enabled) {
                                        showPerformanceWarning = true
                                    } else {
                                        AppSettings.setHighPerformanceMode(false)
                                    }
                                },
                            )
                        },
                        onClick = {
                            if (highPerformanceMode) {
                                AppSettings.setHighPerformanceMode(false)
                            } else {
                                showPerformanceWarning = true
                            }
                        },
                    )
                }
                if (highPerformanceMode) {
                    val refreshRateTitle = stringResource(R.string.refresh_rate)
                    row(refreshRateTitle, "hz", "frame rate") {
                        SettingsRow(
                            icon = BitChordIcons.FrameRate,
                            title = refreshRateTitle,
                        )
                        SegmentedControl(
                            options = supportedRefreshRates.map { "$it Hz" },
                            selectedIndex = supportedRefreshRates.indexOf(selectedPerformanceRefreshRate),
                            onSelect = { index ->
                                AppSettings.setPerformanceRefreshRate(supportedRefreshRates[index])
                            },
                            modifier = Modifier.padding(
                                start = TEXT_INSET,
                                end = ROW_INSET,
                                bottom = 14.dp,
                            ),
                        )
                    }
                }
            }
        }

        if (showAdvanced || showPlaybackGroup) {
            SearchableSettingsGroup(search, header = stringResource(R.string.miscellaneous)) {
                val playNextOnSwipeTitle = stringResource(R.string.play_next_on_swipe)
                row(playNextOnSwipeTitle, "swipe", "queue") {
                    SettingsRow(
                        icon = Icons.Rounded.PlaylistPlay,
                        title = playNextOnSwipeTitle,
                        subtitle = if (swipeToPlayNext) {
                            stringResource(R.string.swipe_plays_next)
                        } else {
                            stringResource(R.string.swipe_adds_to_queue)
                        },
                        trailing = {
                            com.music.bitchord.ui.components.IosSwitch(
                                checked = swipeToPlayNext,
                                onCheckedChange = AppSettings::setSwipeToPlayNext,
                            )
                        },
                        onClick = { AppSettings.setSwipeToPlayNext(!swipeToPlayNext) },
                    )
                }
                val dontRepeatSongsTitle = stringResource(R.string.dont_repeat_songs)
                row(dontRepeatSongsTitle, "radio", "suggestions") {
                    SettingsRow(
                        icon = Icons.Rounded.History,
                        title = dontRepeatSongsTitle,
                        subtitle = stringResource(R.string.dont_repeat_songs_subtitle),
                        trailing = {
                            com.music.bitchord.ui.components.IosSwitch(
                                checked = dontRepeatSuggestions,
                                onCheckedChange = AppSettings::setDontRepeatSuggestions,
                            )
                        },
                        onClick = { AppSettings.setDontRepeatSuggestions(!dontRepeatSuggestions) },
                    )
                }
                val stopMusicOnCloseTitle = stringResource(R.string.stop_music_on_close)
                row(stopMusicOnCloseTitle, "notification", "background") {
                    SettingsRow(
                        icon = Icons.Rounded.MusicOff,
                        title = stopMusicOnCloseTitle,
                        subtitle = stringResource(R.string.stop_music_on_close_subtitle),
                        trailing = {
                            com.music.bitchord.ui.components.IosSwitch(
                                checked = stopOnTaskRemoved,
                                onCheckedChange = AppSettings::setStopOnTaskRemoved,
                            )
                        },
                        onClick = { AppSettings.setStopOnTaskRemoved(!stopOnTaskRemoved) },
                    )
                }
                val hideVolumeBarTitle = stringResource(R.string.hide_volume_bar)
                row(hideVolumeBarTitle, "volume", "player") {
                    SettingsRow(
                        icon = Icons.Rounded.VolumeOff,
                        title = hideVolumeBarTitle,
                        subtitle = stringResource(R.string.hide_volume_bar_subtitle),
                        trailing = {
                            com.music.bitchord.ui.components.IosSwitch(
                                checked = hideVolumeBar,
                                onCheckedChange = AppSettings::setHideVolumeBar,
                            )
                        },
                        onClick = { AppSettings.setHideVolumeBar(!hideVolumeBar) },
                    )
                }
                val hideStatusBarTitle = stringResource(R.string.hide_status_bar_in_player)
                row(hideStatusBarTitle, "status bar", "immersive", "fullscreen", "player") {
                    SettingsRow(
                        icon = Icons.Rounded.WebAssetOff,
                        title = hideStatusBarTitle,
                        subtitle = stringResource(R.string.hide_status_bar_in_player_subtitle),
                        trailing = {
                            com.music.bitchord.ui.components.IosSwitch(
                                checked = hideStatusBarInPlayer,
                                onCheckedChange = AppSettings::setHideStatusBarInPlayer,
                            )
                        },
                        onClick = { AppSettings.setHideStatusBarInPlayer(!hideStatusBarInPlayer) },
                    )
                }
                val showQueueHistoryTitle = stringResource(R.string.show_queue_history)
                row(showQueueHistoryTitle, "player", "queue", "history", "previously played") {
                    SettingsRow(
                        icon = Icons.Rounded.History,
                        title = showQueueHistoryTitle,
                        subtitle = stringResource(R.string.show_queue_history_subtitle),
                        trailing = {
                            com.music.bitchord.ui.components.IosSwitch(
                                checked = showQueueHistory,
                                onCheckedChange = AppSettings::setShowQueueHistory,
                            )
                        },
                        onClick = { AppSettings.setShowQueueHistory(!showQueueHistory) },
                    )
                }
                val hideSongStatusTitle = stringResource(R.string.hide_song_status)
                row(hideSongStatusTitle, "player", "playing from", "played by") {
                    SettingsRow(
                        icon = Icons.Rounded.VisibilityOff,
                        title = hideSongStatusTitle,
                        subtitle = stringResource(R.string.hide_song_status_subtitle),
                        trailing = {
                            com.music.bitchord.ui.components.IosSwitch(
                                checked = hideSongStatus,
                                onCheckedChange = AppSettings::setHideSongStatus,
                            )
                        },
                        onClick = { AppSettings.setHideSongStatus(!hideSongStatus) },
                    )
                }
                val exportDownloadsTitle = stringResource(R.string.export_compatible_downloads)
                row(exportDownloadsTitle, "music folder", divided = false) {
                    SettingsSubRow(
                        title = exportDownloadsTitle,
                        checked = exportDownloads,
                        onCheckedChange = AppSettings::setExportDownloads,
                        subtitle = "Music/Mumixic".takeIf { exportDownloads },
                    )
                }
                val filterNonMusicAudioTitle = stringResource(R.string.filter_non_music_audio)
                row(filterNonMusicAudioTitle, "podcast", "recording") {
                    SettingsRow(
                        icon = Icons.Rounded.FilterAlt,
                        title = filterNonMusicAudioTitle,
                        subtitle = stringResource(R.string.filter_non_music_audio_subtitle),
                        trailing = {
                            com.music.bitchord.ui.components.IosSwitch(
                                checked = filterNonMusicAudio,
                                onCheckedChange = AppSettings::setFilterNonMusicAudio,
                            )
                        },
                        onClick = { AppSettings.setFilterNonMusicAudio(!filterNonMusicAudio) },
                    )
                }
                if (localMusicFolderUri.isNotBlank()) {
                    val useAllAudioFoldersTitle = stringResource(R.string.use_all_audio_folders)
                    row(useAllAudioFoldersTitle, "folder") {
                        SettingsRow(
                            icon = Icons.Rounded.LibraryMusic,
                            title = useAllAudioFoldersTitle,
                            subtitle = stringResource(R.string.use_all_audio_folders_subtitle),
                            onClick = { AppSettings.setLocalMusicFolderUri("") },
                        )
                    }
                }
            }
        }

        if (showAdvanced || showDownloadsStorageGroup) {
            val cacheUnlimited = cacheLimitBytes == AppSettings.UNLIMITED_CACHE_LIMIT_BYTES
            val cacheLimitMb = if (cacheUnlimited) CACHE_UNLIMITED_STOP_MB else (cacheLimitBytes / (1024 * 1024)).toInt()
            val unlimitedLabel = stringResource(R.string.song_cache_unlimited)
            val cacheLimitLabel = if (cacheUnlimited) unlimitedLabel else formatCacheSize(cacheLimitMb)
            SearchableSettingsGroup(search, header = stringResource(R.string.storage)) {
                val showCacheFolderTitle = stringResource(R.string.show_cache_folder)
                row(showCacheFolderTitle, "cache", "cached songs", "library", "folder") {
                    SettingsRow(
                        icon = Icons.Rounded.Cached,
                        title = showCacheFolderTitle,
                        subtitle = stringResource(R.string.show_cache_folder_subtitle),
                        trailing = {
                            com.music.bitchord.ui.components.IosSwitch(
                                checked = showCacheFolder,
                                onCheckedChange = AppSettings::setShowCacheFolder,
                            )
                        },
                        onClick = { AppSettings.setShowCacheFolder(!showCacheFolder) },
                    )
                }
                val songCacheLimitTitle = stringResource(R.string.song_cache_limit)
                row(songCacheLimitTitle, "cache", "space", "unlimited") {
                    SliderRow(
                        icon = Icons.Rounded.Storage,
                        title = songCacheLimitTitle,
                        subtitle = when {
                            cacheUnlimited -> stringResource(R.string.song_cache_unlimited_subtitle)
                            cacheLimitMb > CACHE_WARNING_MB ->
                                stringResource(R.string.song_cache_large_subtitle, cacheLimitLabel)
                            else -> stringResource(R.string.song_cache_limit_subtitle)
                        },
                        value = cacheLimitLabel,
                        sliderValue = cacheLimitMb.toFloat(),
                        onSliderValue = {
                            AppSettings.setAudioCacheLimitBytes(it.roundToInt().toLong() * 1024 * 1024)
                        },
                        valueRange = (AppSettings.DEFAULT_CACHE_LIMIT_BYTES / (1024 * 1024)).toFloat()..
                            CACHE_UNLIMITED_STOP_MB.toFloat(),
                        steps = 19,
                    )
                }
                val clearSongCacheTitle = stringResource(R.string.clear_song_cache)
                row(clearSongCacheTitle, "cache", "free space") {
                    SettingsRow(
                        icon = Icons.Rounded.DeleteSweep,
                        title = clearSongCacheTitle,
                        subtitle = stringResource(R.string.clear_song_cache_subtitle),
                        onClick = { confirmClearSongCache = true },
                    )
                }
                val clearImageCacheTitle = stringResource(R.string.clear_image_cache)
                row(clearImageCacheTitle, "cache", "artwork", "free space") {
                    SettingsRow(
                        icon = Icons.Rounded.DeleteSweep,
                        title = clearImageCacheTitle,
                        subtitle = stringResource(R.string.clear_image_cache_subtitle),
                        onClick = {
                            val loader = SingletonImageLoader.get(context)
                            loader.memoryCache?.clear()
                            loader.diskCache?.clear()
                            Toast.makeText(context, context.getString(R.string.image_cache_cleared), Toast.LENGTH_SHORT).show()
                        },
                    )
                }
            }

            SearchableSettingsGroup(search, header = stringResource(R.string.your_data)) {
                val replayTitle = stringResource(R.string.replay)
                row(replayTitle, "stats", "history", "wrapped") {
                    SettingsRow(
                        icon = Icons.Rounded.BarChart,
                        title = replayTitle,
                        subtitle = stringResource(R.string.replay_subtitle),
                        onClick = onOpenReplay,
                    )
                }
                val workOutGenresTitle = stringResource(R.string.work_out_genres)
                row(workOutGenresTitle, "genre", "replay") {
                    SettingsRow(
                        icon = Icons.Rounded.LocalOffer,
                        title = workOutGenresTitle,
                        subtitle = if (replayGenres) {
                            stringResource(R.string.replay_genres_enabled_subtitle)
                        } else {
                            stringResource(R.string.replay_genres_disabled_subtitle)
                        },
                        trailing = {
                            com.music.bitchord.ui.components.IosSwitch(
                                checked = replayGenres,
                                onCheckedChange = AppSettings::setReplayGenres,
                            )
                        },
                        onClick = { AppSettings.setReplayGenres(!replayGenres) },
                    )
                }
                val exportDataTitle = stringResource(R.string.export_data)
                row(exportDataTitle, "backup") {
                    SettingsRow(
                        icon = Icons.Rounded.FileUpload,
                        title = exportDataTitle,
                        subtitle = exportStatus ?: stringResource(R.string.export_data_subtitle),
                        onClick = { exportPicker.launch(Backup.suggestedName()) },
                    )
                }
                val importDataTitle = stringResource(R.string.import_data)
                row(importDataTitle, "backup", "restore") {
                    SettingsRow(
                        icon = Icons.Rounded.FileDownload,
                        title = importDataTitle,
                        subtitle = importStatus ?: stringResource(R.string.import_data_subtitle),
                        onClick = { confirmImport = true },
                    )
                }
            }
        }

        if (showAdvanced || showLibraryGroup) {
            if (remember { WatchInstaller.available(context) }) {
                SearchableSettingsGroup(search) {
                    row(stringResource(R.string.wear_os_section), "watch", "wear os", "galaxy watch", "pixel watch", "install") {
                        WearOsSettingsRow(onClick = onWearOs)
                    }
                }
            }
        }

        if (showAdvanced || showPlaybackGroup) {
            SearchableSettingsGroup(search, header = stringResource(R.string.advanced_options)) {
                val smartAlignmentTitle = stringResource(R.string.smart_version_alignment)
                row(smartAlignmentTitle, "alignment", "sync", "waveform", "video", "audio", "skit", "intro") {
                    SettingsRow(
                        icon = Icons.Rounded.GraphicEq,
                        title = smartAlignmentTitle,
                        subtitle = stringResource(R.string.smart_version_alignment_subtitle),
                        trailing = {
                            com.music.bitchord.ui.components.IosSwitch(
                                checked = smartVersionAlignment,
                                onCheckedChange = AppSettings::setSmartVersionAlignment,
                            )
                        },
                        onClick = { AppSettings.setSmartVersionAlignment(!smartVersionAlignment) },
                    )
                }
                val appIconTitle = stringResource(R.string.app_icon)
                row(appIconTitle, "icon", "launcher", "logo") {
                    var selectedIcon by remember { mutableStateOf(AppIcon.current(context)) }
                    SettingsRow(icon = Icons.Rounded.Apps, title = appIconTitle)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState())
                            .padding(start = ROW_INSET, end = ROW_INSET, bottom = 14.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        AppIcon.entries.forEach { option ->
                            val selected = option == selectedIcon
                            Column(
                                modifier = Modifier
                                    .width(84.dp)
                                    .clip(RectangleShape)
                                    .clickable {
                                        selectedIcon = option
                                        AppIcon.apply(context, option)
                                    }
                                    .padding(vertical = 6.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                            ) {
                                AndroidView(
                                    factory = { ctx ->
                                        android.widget.ImageView(ctx).apply { setImageResource(option.iconRes) }
                                    },
                                    modifier = Modifier
                                        .size(68.dp)
                                        .clip(RectangleShape),
                                )
                                Text(
                                    text = stringResource(option.labelRes),
                                    textAlign = TextAlign.Center,
                                    maxLines = 2,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (selected) MaterialTheme.colorScheme.primary
                                    else MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
                                    modifier = Modifier.padding(top = 6.dp),
                                )
                            }
                        }
                    }
                }
            }
        }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(top = contentPadding.calculateTopPadding()),
    ) {
        if (selectedHubGroup != null && !isSearching) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { selectedHubGroup = null }
                    .padding(start = 10.dp, end = 20.dp, top = 4.dp, bottom = 6.dp),
            ) {
                IconButton(onClick = { selectedHubGroup = null }) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = stringResource(R.string.back),
                        tint = MaterialTheme.colorScheme.onBackground,
                    )
                }
                Column {
                    Text(
                        text = stringResource(R.string.settings).uppercase(Locale.ROOT),
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.SemiBold,
                            letterSpacing = 1.sp,
                        ),
                        color = ZunePink,
                    )
                    Text(
                        text = selectedHubGroup!!.label,
                        style = MaterialTheme.typography.displaySmall.copy(
                            fontSize = 30.sp,
                            fontWeight = FontWeight.Light,
                            letterSpacing = (-0.8).sp,
                        ),
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                }
            }
        } else {
            Text(
                text = stringResource(R.string.settings).uppercase(Locale.ROOT),
                style = MaterialTheme.typography.labelMedium.copy(
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 1.1.sp,
                ),
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.88f),
                modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 4.dp, bottom = 0.dp),
            )
            if (!isSearching) {
                SettingsSlidingPivotHeader(
                    tabs = pivotTabs,
                    scrollPosition = { pagerState.currentPage + pagerState.currentPageOffsetFraction },
                    onSelectTab = { idx ->
                        selectedHubGroup = null
                        scrobbleScope.launch { pagerState.animateScrollToPage(idx) }
                    },
                )
            }
        }
        SearchField(
            query = searchQuery,
            onQueryChange = { searchQuery = it },
            onSubmit = {},
            placeholder = stringResource(R.string.settings_search_hint),
            modifier = Modifier.padding(start = 20.dp, end = 20.dp, bottom = 8.dp),
        )

        MetroPageContent(
            targetState = selectedHubGroup to isSearching,
            depth = if (isSearching) 2 else if (selectedHubGroup != null) 1 else 0,
            label = "settingsSubpageTurnstile",
            modifier = Modifier.weight(1f).fillMaxWidth(),
        ) { (group, searchingNow), layer ->
            Box(layer) {
            if (searchingNow) {
                Column(Modifier.fillMaxSize()) {
                    Box(Modifier.weight(1f).fillMaxWidth()) {
                        RenderSettingsGroups(
                            targetCategory = SettingsCategory.ALL,
                            includeAdvanced = true,
                            pageScroll = scrollState,
                        )
                    }
                    if (!search.anyMatch) {
                        MessageState(stringResource(R.string.settings_search_empty, searchQuery))
                    }
                }
            } else if (group != null) {
                RenderSettingsGroups(
                    targetCategory = group,
                    includeAdvanced = group == SettingsCategory.ADVANCED,
                    pageScroll = scrollState,
                )
            } else {
                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier.fillMaxSize(),
                ) { page ->
                    when (pivotTabs[page]) {
                        SettingsPivot.SYSTEM -> {
                            val hubEntries = listOf(
                                Triple(
                                    SettingsCategory.ACCOUNT,
                                    Icons.Rounded.Person,
                                    (account?.email?.takeIf { it.isNotBlank() }
                                        ?: stringResource(if (signedIn) R.string.signed_in else R.string.not_signed_in)) +
                                        " · scrobbling & party",
                                ),
                                Triple(
                                    SettingsCategory.AUDIO,
                                    Icons.Rounded.GraphicEq,
                                    "${wifiQuality.localizedLabel().lowercase(Locale.ROOT)} wi-fi · ${
                                        if (dolbyAtmos && dolbyAtmosSupported) "dolby atmos" else AudioOutputStatus.encodingLabel(outputStatus).lowercase(Locale.ROOT)
                                    }",
                                ),
                                Triple(
                                    SettingsCategory.PLAYBACK,
                                    Icons.Rounded.PlayArrow,
                                    "${if (crossfade > 0) "crossfade ${crossfade}s" else if (smartFade) "automix" else "standard"} · ${
                                        if (syncedLyrics) "synced lyrics" else "lyrics off"
                                    }",
                                ),
                                Triple(
                                    SettingsCategory.APPEARANCE,
                                    Icons.Rounded.Brightness4,
                                    "${theme.localizedLabel().lowercase(Locale.ROOT)} · $currentAccentName · ${appFont.label.lowercase(Locale.ROOT)}",
                                ),
                                Triple(
                                    SettingsCategory.DOWNLOADS_STORAGE,
                                    Icons.Rounded.Download,
                                    "${downloadQuality.localizedLabel().lowercase(Locale.ROOT)} · cache ${
                                        if (cacheLimitBytes == AppSettings.UNLIMITED_CACHE_LIMIT_BYTES) "unlimited" else formatCacheSize((cacheLimitBytes / (1024 * 1024)).toInt())
                                    }",
                                ),
                                Triple(
                                    SettingsCategory.LIBRARY,
                                    Icons.Rounded.Folder,
                                    (LocalMediaRepository.selectedFolderLabel(localMusicFolderUri)
                                        ?: stringResource(R.string.all_audio_folders)).lowercase(Locale.ROOT) +
                                        " · sources & updates",
                                ),
                                Triple(
                                    SettingsCategory.ADVANCED,
                                    Icons.Rounded.Tune,
                                    if (highPerformanceMode) "high performance · ${selectedPerformanceRefreshRate}Hz" else "output precision, gestures & data",
                                ),
                            )
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .verticalScroll(pageScrolls[0])
                                    .padding(top = 4.dp, bottom = contentPadding.calculateBottomPadding() + 16.dp),
                            ) {
                                hubEntries.forEach { (cat, icon, summary) ->
                                    MetroHubGroupRow(
                                        icon = icon,
                                        title = cat.label,
                                        subtitle = summary,
                                        onClick = { selectedHubGroup = cat },
                                    )
                                }
                                TextButton(
                                    onClick = { onCheckForUpdates?.invoke() },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(top = 12.dp, bottom = 4.dp),
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Download,
                                        contentDescription = null,
                                        tint = ZunePink,
                                        modifier = Modifier.size(16.dp),
                                    )
                                    Spacer(Modifier.width(6.dp))
                                    Text(
                                        text = "check for updates (v$version)",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = ZunePink,
                                    )
                                }
                                Text(
                                    text = buildAnnotatedString {
                                        append("mumixic $version  ")
                                        val linkStyles = TextLinkStyles(
                                            style = SpanStyle(
                                                color = ZunePink,
                                                textDecoration = TextDecoration.Underline,
                                            ),
                                        )
                                        withLink(LinkAnnotation.Url("https://github.com/rishirishith18/Mumixic", linkStyles)) {
                                            append("GitHub")
                                        }
                                        append("  ")
                                        withLink(LinkAnnotation.Url("https://github.com/rishirishith18", linkStyles)) {
                                            append("Developer")
                                        }
                                        append("\n~YouTube Music & Listen Together Backend")
                                    },
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(top = 6.dp, bottom = 8.dp),
                                )
                            }
                        }
                        SettingsPivot.ALL -> RenderSettingsGroups(
                            targetCategory = SettingsCategory.ALL,
                            includeAdvanced = true,
                            pageScroll = pageScrolls[1],
                        )
                        SettingsPivot.ADVANCED -> RenderSettingsGroups(
                            targetCategory = SettingsCategory.ADVANCED,
                            includeAdvanced = true,
                            pageScroll = pageScrolls[2],
                        )
                    }
                }
            }
            }
        }
    }

    if (showFontDialog) {
        MetroDialog(
            onDismissRequest = { showFontDialog = false },
            eyebrow = "appearance",
            title = "choose app font",
            dismissLabel = stringResource(R.string.close),
            onDismissButton = { showFontDialog = false },
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                AppFont.entries.forEach { fontOption ->
                    val selected = fontOption == appFont
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .metroTilt(maxAngle = 3f)
                            .clip(RectangleShape)
                            .background(if (selected) ZunePink.copy(alpha = 0.16f) else Color.Transparent)
                            .clickable {
                                AppSettings.setAppFont(fontOption)
                                showFontDialog = false
                            }
                            .padding(horizontal = 12.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Text(
                            text = fontOption.label.lowercase(Locale.ROOT),
                            style = MaterialTheme.typography.bodyLarge.copy(
                                fontFamily = appFontFamily(fontOption),
                                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Light,
                            ),
                            color = if (selected) ZunePink else MaterialTheme.colorScheme.onSurface,
                        )
                        if (selected) {
                            Icon(
                                Icons.Rounded.Check,
                                contentDescription = null,
                                tint = ZunePink,
                                modifier = Modifier.size(20.dp),
                            )
                        }
                    }
                }
            }
        }
    }

    picking?.let { target ->
        ModalBottomSheet(
            onDismissRequest = { picking = null },
            containerColor = MaterialTheme.colorScheme.background,
        ) {
            QualitySheet(
                target = target,
                selected = when (target) {
                    QualityTarget.WIFI -> wifiQuality
                    QualityTarget.CELLULAR -> cellularQuality
                },
                // Writes the one ceiling that was being edited and nothing
                // else. There used to be a `SourceRegistry.applyQualityPreset`
                // call here that flipped the module and JioSaavn switches to
                // match — which meant budgeting *mobile data* switched those
                // sources off while sitting on Wi-Fi, and coming back to Wi-Fi
                // never switched them on again. Which sources a rung consults
                // is now read per stream off the connection in force; see
                // [AudioQuality.permits].
                onSelect = { quality ->
                    when (target) {
                        QualityTarget.WIFI -> AppSettings.setAudioQualityWifi(quality)
                        QualityTarget.CELLULAR -> AppSettings.setAudioQualityCellular(quality)
                    }
                    picking = null
                },
            )
        }
    }

    if (pickingDownloadQuality) {
        ModalBottomSheet(
            onDismissRequest = { pickingDownloadQuality = false },
            containerColor = MaterialTheme.colorScheme.background,
        ) {
            DownloadQualitySheet(
                selected = downloadQuality,
                onSelect = { quality ->
                    AppSettings.setDownloadQuality(quality)
                    pickingDownloadQuality = false
                },
            )
        }
    }

    if (pickingAutomixPerformance) {
        ModalBottomSheet(
            onDismissRequest = { pickingAutomixPerformance = false },
            containerColor = MaterialTheme.colorScheme.background,
        ) {
            AutomixPerformanceSheet(
                selected = automixPerformance,
                onSelect = { mode ->
                    AppSettings.setAutomixPerformanceMode(mode)
                    pickingAutomixPerformance = false
                },
            )
        }
    }

    // Everything in the Cached songs folder goes with it, so say so first.
    if (confirmClearSongCache) {
        MetroDialog(
            onDismissRequest = { confirmClearSongCache = false },
            eyebrow = "storage",
            title = stringResource(R.string.clear_song_cache_title),
            confirmLabel = stringResource(R.string.clear),
            confirmDestructive = true,
            onConfirm = {
                confirmClearSongCache = false
                AudioCache.clear {
                    Toast.makeText(context, context.getString(R.string.song_cache_cleared), Toast.LENGTH_SHORT).show()
                }
            },
            dismissLabel = stringResource(R.string.cancel),
            onDismissButton = { confirmClearSongCache = false },
        ) {
            Text(
                text = stringResource(R.string.clear_song_cache_warning),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f),
            )
        }
    }

    // Asked before the picker opens rather than after a file is chosen: the
    // thing being confirmed is that this device's own history is about to be
    // thrown away, and that is true whichever file gets picked.
    if (confirmImport) {
        MetroDialog(
            onDismissRequest = { confirmImport = false },
            eyebrow = "your data",
            title = stringResource(R.string.import_backup_title),
            confirmLabel = stringResource(R.string.choose_file),
            onConfirm = {
                confirmImport = false
                importPicker.launch(arrayOf("application/json", "text/plain", "*/*"))
            },
            dismissLabel = stringResource(R.string.cancel),
            onDismissButton = { confirmImport = false },
        ) {
            Text(
                text = stringResource(R.string.import_backup_warning),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f),
            )
        }
    }

    if (showPerformanceWarning) {
        MetroDialog(
            onDismissRequest = { showPerformanceWarning = false },
            eyebrow = "performance",
            title = stringResource(R.string.high_performance_before_enabling),
            confirmLabel = stringResource(R.string.open_battery_settings),
            onConfirm = {
                showPerformanceWarning = false
                val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                    data = Uri.fromParts("package", context.packageName, null)
                }
                val settingsIntent = intent.takeIf {
                    it.resolveActivity(context.packageManager) != null
                } ?: Intent(Settings.ACTION_SETTINGS)
                batterySettingsLauncher.launch(settingsIntent)
            },
            dismissLabel = stringResource(R.string.cancel),
            onDismissButton = { showPerformanceWarning = false },
        ) {
            Text(
                text = stringResource(R.string.high_performance_battery_warning),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f),
            )
        }
    }

    if (showPerformanceConfirmation) {
        MetroDialog(
            onDismissRequest = { showPerformanceConfirmation = false },
            eyebrow = "performance",
            title = stringResource(R.string.enable_high_performance_title),
            confirmLabel = stringResource(R.string.enable),
            onConfirm = {
                showPerformanceConfirmation = false
                AppSettings.setHighPerformanceMode(true)
            },
            dismissLabel = stringResource(R.string.not_yet),
            onDismissButton = { showPerformanceConfirmation = false },
        ) {
            Text(
                text = stringResource(R.string.enable_high_performance_confirmation),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f),
            )
        }
    }

    if (showListenBrainzTokenDialog) {
        var tokenInput by remember { mutableStateOf(listenBrainzToken) }
        MetroDialog(
            onDismissRequest = { showListenBrainzTokenDialog = false },
            eyebrow = "scrobbling",
            title = stringResource(R.string.listenbrainz_token),
            confirmLabel = stringResource(R.string.save),
            onConfirm = {
                AppSettings.setListenBrainzToken(tokenInput.trim())
                showListenBrainzTokenDialog = false
            },
            dismissLabel = stringResource(R.string.cancel),
            onDismissButton = { showListenBrainzTokenDialog = false },
        ) {
            OutlinedTextField(
                value = tokenInput,
                onValueChange = { tokenInput = it },
                label = { Text(stringResource(R.string.api_token)) },
                singleLine = true,
                shape = RectangleShape,
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }

    if (showLastfmLoginDialog) {
        var usernameInput by remember { mutableStateOf("") }
        var passwordInput by remember { mutableStateOf("") }
        var lastfmError by remember { mutableStateOf<String?>(null) }
        var lastfmLoading by remember { mutableStateOf(false) }
        MetroDialog(
            onDismissRequest = { if (!lastfmLoading) showLastfmLoginDialog = false },
            eyebrow = "scrobbling",
            title = stringResource(R.string.lastfm_login),
            confirmLabel = stringResource(if (lastfmLoading) R.string.signing_in else R.string.sign_in),
            confirmEnabled = !lastfmLoading && usernameInput.isNotBlank() && passwordInput.isNotBlank(),
            onConfirm = {
                lastfmLoading = true
                lastfmError = null
                scrobbleScope.launch {
                    try {
                        // Use the credentials supplied for this build.
                        LastFM.initialize(
                            apiKey = AppSettings.lastfmApiKey.value,
                            secret = AppSettings.lastfmSecret.value,
                        )
                        LastFM.getMobileSession(usernameInput.trim(), passwordInput)
                            .onSuccess { auth ->
                                AppSettings.setLastfmSessionKey(auth.session.key)
                                AppSettings.setLastfmUsername(auth.session.name)
                                AppSettings.setLastfmEnabled(true)
                                showLastfmLoginDialog = false
                            }
                            .onFailure { e ->
                                lastfmError = e.message ?: context.getString(R.string.login_failed)
                            }
                    } catch (e: Exception) {
                        lastfmError = e.message ?: context.getString(R.string.login_failed)
                    } finally {
                        lastfmLoading = false
                    }
                }
            },
            dismissLabel = stringResource(R.string.cancel),
            dismissEnabled = !lastfmLoading,
            onDismissButton = { showLastfmLoginDialog = false },
        ) {
            Column {
                if (lastfmError != null) {
                    Text(
                        text = lastfmError!!,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(bottom = 8.dp),
                    )
                }
                OutlinedTextField(
                    value = usernameInput,
                    onValueChange = { usernameInput = it },
                    label = { Text(stringResource(R.string.username)) },
                    singleLine = true,
                    shape = RectangleShape,
                    modifier = Modifier.fillMaxWidth(),
                )
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = passwordInput,
                    onValueChange = { passwordInput = it },
                    label = { Text(stringResource(R.string.password)) },
                    singleLine = true,
                    shape = RectangleShape,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }
    }

}

/** "3 months of listening" — the unit a backup is actually measured in. */
private fun Context.countOfMonths(months: Int): String = if (months == 0) {
    getString(R.string.no_listening_history)
} else {
    resources.getQuantityString(R.plurals.listening_month_count, months, months)
}

/** Which ceiling the open picker is editing. */
private enum class QualityTarget(val icon: ImageVector) {
    WIFI(Icons.Rounded.Wifi),
    CELLULAR(Icons.Rounded.SignalCellularAlt),
}

@Composable
private fun QualityTarget.localizedTitle(): String = stringResource(
    if (this == QualityTarget.WIFI) R.string.wifi else R.string.mobile_data,
)

@Composable
private fun AudioQuality.localizedLabel(): String = stringResource(
    when (this) {
        AudioQuality.LOW -> R.string.low
        AudioQuality.MEDIUM -> R.string.medium
        AudioQuality.HIGH -> R.string.high
        AudioQuality.LOSSLESS -> R.string.lossless
    },
)

@Composable
private fun DownloadQuality.localizedLabel(): String = stringResource(
    when (this) {
        DownloadQuality.STANDARD -> R.string.standard
        DownloadQuality.HIGH -> R.string.high
        DownloadQuality.LOSSLESS -> R.string.lossless
    },
)

@Composable
private fun ThemeMode.localizedLabel(): String = stringResource(
    when (this) {
        ThemeMode.SYSTEM -> R.string.system
        ThemeMode.LIGHT -> R.string.light
        ThemeMode.DARK -> R.string.dark
    },
)

@Composable
private fun AutomixPerformanceMode.localizedLabel(): String = stringResource(
    when (this) {
        AutomixPerformanceMode.EFFICIENT -> R.string.automix_mode_efficient
        AutomixPerformanceMode.BALANCED -> R.string.automix_mode_balanced
        AutomixPerformanceMode.PERFORMANCE -> R.string.automix_mode_performance
    },
)

/**
 * Hands the device's own effect panel this app's audio session.
 *
 * Shared with [EqualizerScreen], which offers the same escape hatch a second
 * time next to the equaliser it might be an alternative to.
 */
internal fun openEqualizer(context: Context, sessionId: Int) {
    val intent = Intent(AudioEffect.ACTION_DISPLAY_AUDIO_EFFECT_CONTROL_PANEL).apply {
        putExtra(AudioEffect.EXTRA_AUDIO_SESSION, sessionId)
        putExtra(AudioEffect.EXTRA_PACKAGE_NAME, context.packageName)
        putExtra(AudioEffect.EXTRA_CONTENT_TYPE, AudioEffect.CONTENT_TYPE_MUSIC)
    }
    runCatching { context.startActivity(intent) }.onFailure {
        Toast.makeText(context, context.getString(R.string.no_equalizer), Toast.LENGTH_SHORT).show()
    }
}

/** Above this, the cache limit slider's subtitle warns rather than reassures. */
private const val CACHE_WARNING_MB = 2048

/**
 * Where the cache limit slider's "Unlimited" stop sits: one 512MB step past
 * [AppSettings.MAX_CACHE_LIMIT_BYTES], so the fixed sizes keep their positions.
 */
private const val CACHE_UNLIMITED_STOP_MB = 10 * 1024 + 512

/** "512 MB", "2 GB", "2.5 GB" — whichever reads more naturally at that size. */
private fun formatCacheSize(mb: Int): String {
    if (mb < 1024) return "$mb MB"
    val gb = mb / 1024f
    return if (gb == gb.toInt().toFloat()) "${gb.toInt()} GB" else "%.1f GB".format(Locale.ROOT, gb)
}

/** Who you're signed in as, straight from YouTube Music's account menu. */
@Composable
internal fun AccountCard(
    signedIn: Boolean,
    account: Account?,
    onSignIn: () -> Unit,
    onClick: (() -> Unit)? = null,
    /** Sits inside a [SettingsGroup] that already supplies the card, so draws none of its own. */
    grouped: Boolean = false,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .then(
                if (grouped) {
                    Modifier
                } else {
                    Modifier
                        .padding(horizontal = GROUP_INSET)
                        .clip(GroupShape)
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                },
            )
            .then(
                when {
                    signedIn && onClick != null -> Modifier.clickable(onClick = onClick)
                    !signedIn -> Modifier.clickable(onClick = onSignIn)
                    else -> Modifier
                },
            )
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (account?.thumbnailUrl != null) {
            AsyncImage(
                model = account.thumbnailUrl,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(52.dp).clip(CircleShape).thumbnailBorder(CircleShape),
            )
        } else {
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.outline),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    Icons.Rounded.Person,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        Spacer(Modifier.width(14.dp))
        Column(Modifier.weight(1f)) {
            Text(
                text = account?.name
                    ?: stringResource(if (signedIn) R.string.signed_in else R.string.not_signed_in),
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = account?.email?.takeIf { it.isNotBlank() }
                    ?: stringResource(
                        if (signedIn) R.string.youtube_music_account else R.string.tap_to_sign_in_google,
                    ),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
        if (!signedIn) {
            Spacer(Modifier.width(8.dp))
            Chevron()
        }
    }
}

/** The quality options for one connection, with what each costs in data. */
@Composable
private fun QualitySheet(
    target: QualityTarget,
    selected: AudioQuality,
    onSelect: (AudioQuality) -> Unit,
) {
    val haptics = LocalHapticFeedback.current
    Column(Modifier.fillMaxWidth().padding(bottom = 24.dp)) {
        Row(
            modifier = Modifier.padding(start = 22.dp, end = 22.dp, bottom = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = target.icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.size(22.dp),
            )
            Spacer(Modifier.width(14.dp))
            Column {
                Text(
                    text = stringResource(R.string.audio_quality),
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                Text(
                    text = stringResource(
                        R.string.audio_quality_connection,
                        target.localizedTitle().lowercase(Locale.getDefault()),
                    ),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        HorizontalDivider(thickness = 0.5.dp, color = MaterialTheme.colorScheme.outline)

        // Best first — the option most people want shouldn't be last.
        AudioQuality.entries.reversed().forEach { quality ->
            val chosen = quality == selected
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onSelect(quality)
                    }
                    .padding(horizontal = 22.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(Modifier.weight(1f)) {
                    Text(
                        text = quality.localizedLabel(),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                    Text(
                        text = stringResource(R.string.quality_hourly, quality.detail, quality.hourly),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                if (chosen) {
                    Spacer(Modifier.width(12.dp))
                    Icon(
                        Icons.Rounded.Check,
                        contentDescription = stringResource(R.string.selected),
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(22.dp),
                    )
                }
            }
        }
    }
}

/** CPU budget picker for the background models that prepare Automix. */
@Composable
private fun AutomixPerformanceSheet(
    selected: AutomixPerformanceMode,
    onSelect: (AutomixPerformanceMode) -> Unit,
) {
    val haptics = LocalHapticFeedback.current
    Column(Modifier.fillMaxWidth().padding(bottom = 24.dp)) {
        Row(
            modifier = Modifier.padding(start = 22.dp, end = 22.dp, bottom = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = Icons.Rounded.Tune,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.size(22.dp),
            )
            Spacer(Modifier.width(14.dp))
            Column {
                Text(
                    text = stringResource(R.string.automix_performance),
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                Text(
                    text = stringResource(R.string.automix_performance_warning),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        HorizontalDivider(thickness = 0.5.dp, color = MaterialTheme.colorScheme.outline)
        AutomixPerformanceMode.entries.forEach { mode ->
            val chosen = mode == selected
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onSelect(mode)
                    }
                    .padding(horizontal = 22.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(Modifier.weight(1f)) {
                    Text(
                        text = mode.localizedLabel(),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                    Text(
                        text = stringResource(
                            when (mode) {
                                AutomixPerformanceMode.EFFICIENT -> R.string.automix_mode_efficient_subtitle
                                AutomixPerformanceMode.BALANCED -> R.string.automix_mode_balanced_subtitle
                                AutomixPerformanceMode.PERFORMANCE -> R.string.automix_mode_performance_subtitle
                            },
                        ),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                if (chosen) {
                    Spacer(Modifier.width(12.dp))
                    Icon(
                        Icons.Rounded.Check,
                        contentDescription = stringResource(R.string.selected),
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(22.dp),
                    )
                }
            }
        }
    }
}

/**
 * What to keep when a track is saved, with what each rung costs on disk.
 *
 * Priced per track rather than per hour, the way [QualitySheet] is. That sheet
 * is answering "what will listening cost me this hour", because a stream is
 * spent again on every replay; this one is answering "what will keeping this
 * cost me", and the answer is charged once. Same widget, different question, so
 * the numbers beside the options are in different units on purpose.
 */
@Composable
private fun DownloadQualitySheet(
    selected: DownloadQuality,
    onSelect: (DownloadQuality) -> Unit,
) {
    val haptics = LocalHapticFeedback.current
    Column(Modifier.fillMaxWidth().padding(bottom = 24.dp)) {
        Row(
            modifier = Modifier.padding(start = 22.dp, end = 22.dp, bottom = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = Icons.Rounded.Download,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.size(22.dp),
            )
            Spacer(Modifier.width(14.dp))
            Column {
                Text(
                    text = stringResource(R.string.download_quality),
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                Text(
                    text = stringResource(R.string.download_quality_dialog_subtitle),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        HorizontalDivider(thickness = 0.5.dp, color = MaterialTheme.colorScheme.outline)

        // Best first, matching [QualitySheet] — and here the best rung is also
        // the default, so the checkmark starts where the eye does.
        DownloadQuality.entries.reversed().forEach { quality ->
            val chosen = quality == selected
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onSelect(quality)
                    }
                    .padding(horizontal = 22.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(Modifier.weight(1f)) {
                    Text(
                        text = quality.localizedLabel(),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                    Text(
                        text = stringResource(R.string.quality_per_track, quality.detail, quality.perTrack),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                if (chosen) {
                    Spacer(Modifier.width(12.dp))
                    Icon(
                        Icons.Rounded.Check,
                        contentDescription = stringResource(R.string.selected),
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(22.dp),
                    )
                }
            }
        }
    }
}

// ---- Building blocks --------------------------------------------------------

internal val GroupShape = RectangleShape
internal val GROUP_INSET = 16.dp
internal val ROW_INSET = 16.dp
internal val ICON_SIZE = 22.dp
internal val ICON_GAP = 14.dp

/** Where a row's text starts — dividers are inset to match, as on iOS. */
internal val TEXT_INSET = ROW_INSET + ICON_SIZE + ICON_GAP

/**
 * What is typed into the field under the Settings title, and whether anything
 * on the screen has answered to it.
 *
 * A blank query matches everything, so the screen with the field untouched is
 * the screen as it was before there was a field. Rows ask [matches] as they
 * are composed; the empty state at the foot of the list reads [anyMatch] after
 * every group has had its turn, which is why this is made fresh on each pass
 * rather than remembered.
 */
private class SettingsSearch(query: String) {
    // Trimmed, because a trailing space is a typo rather than a search for
    // something ending in one — and on a phone keyboard it is one keystroke
    // away from every word typed.
    private val needle = query.trim()

    var anyMatch = false
        private set

    fun matches(vararg keywords: String?): Boolean {
        val hit = needle.isEmpty() ||
            keywords.any { it?.contains(needle, ignoreCase = true) == true }
        if (hit) anyMatch = true
        return hit
    }
}

/** Collects the rows of one group that survived the search. */
private class SettingsGroupScope(
    private val search: SettingsSearch,
    private val header: String?,
) {
    class Entry(val divided: Boolean, val content: @Composable () -> Unit)

    val entries = mutableListOf<Entry>()

    /**
     * One searchable setting. [keywords] is everything somebody might type
     * looking for it: its title at least, plus whatever its subtitle or the
     * controls under it say that the title doesn't — "Spotify", say, for the
     * canvas link that lives under Animated cover art.
     *
     * [divided] is false for the rows drawn as part of the row above them
     * rather than as settings in their own right, so they keep hugging their
     * parent when both survive the filter.
     */
    fun row(
        vararg keywords: String?,
        divided: Boolean = true,
        content: @Composable () -> Unit,
    ) {
        // The header counts for every row beneath it: searching "playback"
        // should turn up the playback group entire, not nothing at all.
        if (search.matches(header, *keywords)) entries += Entry(divided, content)
    }
}

/**
 * A [SettingsGroup] whose rows are filtered by the search field, and which
 * takes itself off the screen when none of them are left. Dividers fall
 * between the rows that survived rather than around the gaps left by the ones
 * that didn't, so a filtered card is indistinguishable from a hand-written one.
 */
@Composable
private fun SearchableSettingsGroup(
    search: SettingsSearch,
    header: String? = null,
    footer: String? = null,
    topSpacing: Dp = 26.dp,
    content: @Composable SettingsGroupScope.() -> Unit,
) {
    val scope = SettingsGroupScope(search, header)
    scope.content()
    if (scope.entries.isEmpty()) return
    SettingsGroup(header = header, footer = footer, topSpacing = topSpacing) {
        scope.entries.forEachIndexed { index, entry ->
            when {
                index > 0 && entry.divided -> RowDivider()
                // An undivided row is drawn tight to the top because something
                // it belongs to is usually above it. Filtered down to itself it
                // has nothing to sit under, so it is given that room back.
                index == 0 && !entry.divided -> Spacer(Modifier.height(10.dp))
            }
            entry.content()
        }
    }
}

/**
 * One inset card of rows, with an uppercase header above and an optional
 * plain-language [footer] below. Rows are separated by [RowDivider].
 */
@Composable
internal fun SettingsGroup(
    header: String? = null,
    footer: String? = null,
    /** Room above the card, where there is no [header] to provide it. */
    topSpacing: Dp = 26.dp,
    content: @Composable () -> Unit,
) {
    if (header != null) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(
                start = GROUP_INSET,
                end = GROUP_INSET,
                top = 24.dp,
                bottom = 8.dp,
            ),
        ) {
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(16.dp)
                    .background(ZunePink),
            )
            Spacer(Modifier.width(10.dp))
            Text(
                text = header.lowercase(Locale.ROOT),
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Light,
                    letterSpacing = (-0.5).sp,
                ),
                color = MaterialTheme.colorScheme.onBackground,
            )
        }
    } else {
        Spacer(Modifier.height(topSpacing))
    }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp),
    ) {
        content()
    }
    if (footer != null) {
        Text(
            text = footer,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(
                start = GROUP_INSET + 4.dp,
                end = GROUP_INSET + 4.dp,
                top = 8.dp,
            ),
        )
    }
}

/**
 * Windows Phone 8 / Metro settings hub row: crisp icon beside ultra-light title + muted subtitle,
 * with interactive press tilt.
 */
@Composable
private fun MetroHubGroupRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .metroTilt(maxAngle = 2.5f, pressScale = 0.985f)
            .clickable(onClick = onClick)
            .padding(horizontal = 20.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = title,
            tint = ZunePink,
            modifier = Modifier.size(26.dp),
        )
        Spacer(Modifier.width(18.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title.lowercase(Locale.ROOT),
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Light,
                    letterSpacing = (-0.5).sp,
                ),
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontSize = 13.5.sp,
                    fontWeight = FontWeight.Light,
                ),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

private enum class SettingsPivot(val label: String) {
    SYSTEM("system"),
    ALL("all"),
    ADVANCED("advanced"),
}

/** Sliding Windows Phone Pivot header for Settings (`system` · `all` · `advanced`). */
@Composable
private fun SettingsSlidingPivotHeader(
    tabs: List<SettingsPivot>,
    scrollPosition: () -> Float,
    onSelectTab: (Int) -> Unit,
) {
    val startPadPx = with(androidx.compose.ui.platform.LocalDensity.current) { 20.dp.roundToPx() }
    val gapPx = with(androidx.compose.ui.platform.LocalDensity.current) { 28.dp.roundToPx() }
    Layout(
        content = {
            tabs.forEachIndexed { idx, tab ->
                Text(
                    text = tab.label,
                    style = MaterialTheme.typography.displayLarge.copy(
                        fontSize = 46.sp,
                        fontWeight = FontWeight.Light,
                        letterSpacing = (-1.4).sp,
                    ),
                    color = MaterialTheme.colorScheme.onBackground,
                    maxLines = 1,
                    softWrap = false,
                    modifier = Modifier
                        .metroTilt(maxAngle = 3f)
                        .graphicsLayer {
                            val dist = abs(scrollPosition() - idx).coerceIn(0f, 1f)
                            alpha = 1f - dist * 0.72f
                        }
                        .clickable(
                            interactionSource = remember { androidx.compose.foundation.interaction.MutableInteractionSource() },
                            indication = null,
                        ) { onSelectTab(idx) }
                        .padding(bottom = 6.dp),
                )
            }
        },
        modifier = Modifier
            .fillMaxWidth()
            .clipToBounds(),
    ) { measurables, constraints ->
        val placeables = measurables.map { it.measure(constraints.copy(minWidth = 0, minHeight = 0)) }
        val xPos = IntArray(placeables.size)
        var curX = 0
        for (i in placeables.indices) {
            xPos[i] = curX
            curX += placeables[i].width + gapPx
        }
        val pos = scrollPosition().coerceIn(0f, (placeables.size - 1).coerceAtLeast(0).toFloat())
        val base = floor(pos).toInt().coerceIn(0, placeables.lastIndex)
        val next = (base + 1).coerceIn(0, placeables.lastIndex)
        val frac = pos - base
        val activeX = xPos[base] + (xPos[next] - xPos[base]) * frac
        val offset = (startPadPx - activeX).roundToInt()
        val height = (placeables.maxOfOrNull { it.height } ?: 52.dp.roundToPx()).coerceAtLeast(48.dp.roundToPx())
        layout(constraints.maxWidth, height) {
            for (i in placeables.indices) {
                val x = offset + xPos[i]
                if (x + placeables[i].width > -40 && x < constraints.maxWidth + 40) {
                    placeables[i].placeRelative(x, 0)
                }
            }
        }
    }
}

private enum class SettingsCategory(val label: String) {
    ALL("all"),
    ACCOUNT("account & social"),
    AUDIO("audio & quality"),
    PLAYBACK("playback & player"),
    APPEARANCE("theme & accent"),
    DOWNLOADS_STORAGE("downloads & storage"),
    LIBRARY("library & system"),
    ADVANCED("advanced options"),
}

@Composable
internal fun RowDivider() {
    HorizontalDivider(
        modifier = Modifier.padding(start = TEXT_INSET),
        thickness = 0.5.dp,
        color = MaterialTheme.colorScheme.outline,
    )
}

/**
 * The standard row: glyph, title, optional subtitle, and on the right either
 * [trailing] (a switch, say) or the current [value] followed by a chevron.
 *
 * [iconPainter] is for the handful of rows whose glyph is a drawable rather
 * than a Material icon — the Dolby double-D, which is a mark and not something
 * to approximate with the nearest speaker outline. Exactly one of it and [icon]
 * is expected; the painter wins where both are given.
 */
@Composable
internal fun SettingsRow(
    icon: ImageVector? = null,
    title: String,
    subtitle: String? = null,
    subtitleContent: (@Composable () -> Unit)? = null,
    value: String? = null,
    badge: String? = null,
    enabled: Boolean = true,
    iconPainter: Painter? = null,
    onClick: (() -> Unit)? = null,
    trailing: (@Composable () -> Unit)? = null,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .metroTilt(enabled = onClick != null && enabled, maxAngle = 2f, pressScale = 0.99f)
            .then(if (onClick != null && enabled) Modifier.clickable(onClick = onClick) else Modifier)
            .alpha(if (enabled) 1f else 0.45f)
            .heightIn(min = 52.dp)
            .padding(horizontal = ROW_INSET, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (iconPainter != null) {
            Icon(
                painter = iconPainter,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.size(ICON_SIZE),
            )
        } else if (icon != null) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.size(ICON_SIZE),
            )
        }
        Spacer(Modifier.width(ICON_GAP))
        Column(Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                if (badge != null) {
                    Spacer(Modifier.width(8.dp))
                    Badge(badge)
                }
            }
            if (subtitleContent != null) {
                subtitleContent()
            } else if (subtitle != null) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 5,
                )
            }
        }
        Spacer(Modifier.width(12.dp))
        if (trailing != null) {
            trailing()
        } else if (value != null || onClick != null) {
            if (value != null) {
                Text(
                    text = value,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                )
                Spacer(Modifier.width(4.dp))
            }
            Chevron()
        }
    }
}

/**
 * A toggle that reads as part of the option above it rather than a setting
 * of its own: no icon, no divider, and pulled up close against its parent
 * instead of getting the same breathing room a full [SettingsRow] gets.
 */
@Composable
internal fun SettingsSubRow(
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    badge: String? = null,
    subtitle: String? = null,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onCheckedChange(!checked) }
            .padding(start = ROW_INSET, end = ROW_INSET, top = 0.dp, bottom = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                if (badge != null) {
                    Spacer(Modifier.width(8.dp))
                    Badge(badge)
                }
            }
            if (subtitle != null) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 5,
                )
            }
        }
        com.music.bitchord.ui.components.IosSwitch(
            checked = checked,
            onCheckedChange = onCheckedChange,
        )
    }
}

/** Marks the connection whose ceiling is actually in force right now. */
@Composable
internal fun Badge(text: String) {
    Text(
        text = text.uppercase(Locale.ROOT),
        style = MaterialTheme.typography.labelSmall,
        color = ZunePink,
        modifier = Modifier
            .clip(RectangleShape)
            .background(ZunePink.copy(alpha = 0.16f))
            .padding(horizontal = 6.dp, vertical = 2.dp),
    )
}

@Composable
internal fun Chevron() {
    Icon(
        Icons.Rounded.ChevronRight,
        contentDescription = null,
        tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
        modifier = Modifier.size(20.dp),
    )
}

/** A continuous setting: label and current value on one line, track beneath. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun SliderRow(
    icon: ImageVector,
    title: String,
    value: String,
    sliderValue: Float,
    onSliderValue: (Float) -> Unit,
    valueRange: ClosedFloatingPointRange<Float>,
    steps: Int,
    subtitle: String? = null,
) {
    val colors = SliderDefaults.colors(
        thumbColor = MaterialTheme.colorScheme.primary,
        activeTrackColor = MaterialTheme.colorScheme.primary,
        inactiveTrackColor = MaterialTheme.colorScheme.outline,
    )
    Column(Modifier.padding(start = ROW_INSET, end = ROW_INSET, top = 12.dp, bottom = 4.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.size(ICON_SIZE),
            )
            Spacer(Modifier.width(ICON_GAP))
            Column(Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                if (subtitle != null) {
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
            Spacer(Modifier.width(12.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Slider(
            value = sliderValue,
            onValueChange = onSliderValue,
            valueRange = valueRange,
            steps = steps,
            colors = colors,
            // Bare track: the step ticks and the end-stop dot are noise when the
            // value is already spelled out on the line above.
            track = { state ->
                SliderDefaults.Track(
                    sliderState = state,
                    colors = colors,
                    drawStopIndicator = null,
                    drawTick = { _, _ -> },
                )
            },
            modifier = Modifier.padding(start = ICON_SIZE + ICON_GAP),
        )
    }
}

/** Sign out: centered, accent-coloured, no glyph — the shape of a real one. */
@Composable
internal fun DestructiveRow(
    label: String,
    enabled: Boolean = true,
    onClick: () -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(enabled = enabled, onClick = onClick)
            .padding(vertical = 15.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.primary,
        )
    }
}

/** Sliding pill selector, for the handful of settings with two or three states. */
@Composable
internal fun SegmentedControl(
    options: List<String>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    val haptics = LocalHapticFeedback.current
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RectangleShape)
            .border(1.dp, MaterialTheme.colorScheme.outline, RectangleShape)
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .padding(3.dp),
        horizontalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        options.forEachIndexed { index, label ->
            val chosen = index == selectedIndex
            val pill by animateColorAsState(
                targetValue = if (chosen) {
                    ZunePink
                } else {
                    Color.Transparent
                },
                animationSpec = tween(160),
                label = "segmentPill",
            )
            val labelColor by animateColorAsState(
                targetValue = if (chosen) {
                    Color.White
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant
                },
                animationSpec = tween(160),
                label = "segmentLabel",
            )
            Box(
                modifier = Modifier
                    .weight(1f)
                    .metroTilt(maxAngle = 3.5f)
                    .clip(RectangleShape)
                    .background(pill)
                    .clickable(enabled = enabled) {
                        if (!chosen) {
                            haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            onSelect(index)
                        }
                    }
                    .padding(vertical = 9.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = label.lowercase(),
                    style = MaterialTheme.typography.labelMedium,
                    color = labelColor,
                    maxLines = 1,
                )
            }
        }
    }
}
