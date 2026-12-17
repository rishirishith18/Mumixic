# Mumixic

**Mumixic** (`v2.5.0`) is an Android music streaming and local library player built around a sharp, typography-driven Metro interface.

---

## Features

### Streaming & Multi-Source Playback
- Stream music directly via the YouTube Music backend with smart version alignment across audio and video releases
- Configure third-party streaming add-ons, WebDAV servers, and SMB / Samba local network shares
- Browse Home mixes, Quick Picks, Explore mood & genre tiles, Trending charts, Artists, Albums, and Playlists
- Search across YouTube Music and your on-device Library from a unified search hub
- Radio queues, AutoPlay suggestions, shuffle, repeat modes, and full queue history

### High-Resolution Audio Engine
- Configurable streaming ceilings per network (`Lossless`, `High`, `Medium`, `Low`) for Wi-Fi and cellular
- 16-bit PCM and 32-bit Float audio output pipeline with USB DAC preference support
- Dynamic tone-pad Equalizer and 7-band manual Equalizer with presets and custom profiles
- Crossfade (`0–12s`), Smart Fade transitions, silence skipping, loudness normalization, and spatial audio support

### Metro UI & Customization
- Flat `0.dp` geometric tiles, thin typography, infinite Pivot tab switching (`home`, `explore`, `library`, `search`), and Panorama horizontal scrolling
- Custom accent color tile grid with full theme inheritance across dialogs, controls, buttons, and Replay cards
- Selectable typography styles (`Sans-Serif`, `SF Pro Display`, `Serif`, `Monospace`, `Cursive`, system default) and optional bold text weight
- Configurable transition speed (`Slow`, `Normal`, `Fast`), optional reduced motion, dynamic blur toggle, and high-refresh-rate (`60–120Hz`) support
- Custom app wallpaper support with brightness adjustment (while keeping album artwork backdrops dedicated inside Now Playing)
- Alphabetical Jump List overlay across artists, albums, playlists, and library lists

### Now Playing, Lyrics & Sharing
- Dedicated Metro Now Playing workspace with instant switching between Now Playing, Lyrics, and Up Next
- Synchronized word-level and line-level lyrics from multiple providers with configurable source priority, timing offset, and inline translations
- Optional animated canvas backgrounds with cellular data saver controls
- Metro-styled Lyrics Share Cards (standard crop or `9:16` story format) ready to save to gallery or share

### Library, Downloads & Offline Cache
- On-device local audio folder scanner with custom sorting and view layouts
- Offline song downloads (`Standard`, `High`, `Lossless`) with Wi-Fi-only download protection
- Configurable audio cache size limits (`128 MB` up to `1 GB+`) with one-tap cache management and Android storage efficiency

### Stats, Social & Companion Integrations
- **Reverplay**: on-device listening analytics across weekly, monthly, yearly, and all-time periods with interactive Replay stories
- Shareable `9:16` Metro Reverplay posters and per-card story exports
- **Listen Together**: host or join synchronized group listening sessions in real time
- Built-in **Last.fm** and **ListenBrainz** scrobbling, Discord Rich Presence, Wear OS companion control, and JSON backup import/export

---

## Download

Grab the latest signed APK builds (`universal`, `arm64-v8a`, `armeabi-v7a`, `x86_64`) from the [Releases](../../releases) page.

---

## Credits

- **Mumixic** is a fork of **BitChord**.

---

## License

Released under the **GNU General Public License v3.0**. See [LICENSE](LICENSE) for full details.
