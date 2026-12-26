<p align="center">
  <img src="app/src/main/res/drawable/relefy_logo.png" width="96" alt="Relefy Logo" />
</p>

<h1 align="center">Relefy v0.10</h1>

<p align="center">
  <strong>Liquid Glass + Material Two-Tone</strong> Android status bar &amp; 5G badge customizer.<br />
  No root. No LSPosed. Powered by Shizuku.
</p>

<p align="center">
  <a href="https://github.com/rajibrdp/Relefy/releases/latest"><strong>Download Latest APK</strong></a> ·
  <a href="https://t.me/rajibhere"><strong>Telegram (@rajibhere)</strong></a> ·
  <a href="LICENSE"><strong>GPL-3.0 License</strong></a>
</p>

---

## Highlights (v0.10 Liquid Glass Edition)

- **Liquid Glass UI Overhaul:** Luminous Sapphire / Electric Indigo / Aqua ambient radial-orb backdrop with translucent frosted glass cards and diagonal specular rim highlights across every screen (Light, Dark &amp; AMOLED modes).
- **100% Google Material Two-Tone Icons:** Every icon across the entire app uses `Icons.TwoTone.*` / `Icons.AutoMirrored.TwoTone.*`.
- **Floating Liquid Glass Capsule Dock:** Real-time backdrop blur &amp; AGSL lens refraction floating capsule navigation bar on Android 12+/13+ (with clean fallback on older/low-RAM devices and a standard tabs toggle in Settings).
- **Clean Branding:** Dedicated `app.relefy.rajib` package ID (installs side-by-side cleanly) with the **R** logo and splash screen.

## Features

- **Clean `5G` badge:** Hide only the `+` in `5G+` / `5G++` while keeping signal bars, carrier aggregation, and real speeds untouched.
- **Strict 5G mode:** Display `5G` only when actively connected to an NR cell.
- **Per-SIM controls:** Configure SIM 1, SIM 2, or both simultaneously.
- **Custom carrier label:** Per-SIM carrier provider name override for lock screen &amp; Quick Settings shade.
- **Status bar toggles:** 17 real `icon_blacklist` icon toggles (VoLTE, VoWiFi, VoNR, Wi-Fi, Mobile, Clock, Battery, Bluetooth, Alarm, NFC, VPN, Auto-rotate, Hotspot, Data Saver, Headset, Cast, DND).
- **Typography &amp; indicators:** System font weight (`Normal` / `Medium` / `Bold`), font scale (`0.85×`–`1.3×`), battery percentage, and clock seconds.
- **Safe &amp; reversible:** All CarrierConfig overrides stay in memory (`persistent = false`) — restore defaults anytime or reboot.
- **Built-in diagnostics:** Read-only device checks with one-tap log sharing.
- **Honest limits:** Non-root boundaries are clearly documented in-app (no fake toggles).

## Quick Start

1. Download **`Relefy-v0.10-release.apk`** from [Releases](https://github.com/rajibrdp/Relefy/releases/latest).
2. Install and start **Shizuku** (Wireless Debugging or ADB).
3. Open **Relefy**, grant Shizuku permission, and choose your preferred mode (`5G` / Hide `+`).
4. Toggle Airplane mode off/on once if the old carrier badge lingers.

*(In-memory CarrierConfig overrides reset after a reboot — just start Shizuku and tap Apply again.)*

## Signing Certificate

Release APKs are signed with Relefy's permanent release keystore so future updates install in-place:

```text
Package:      app.relefy.rajib
Version:      0.10 (versionCode 10)
Cert SHA-256: E3:11:64:14:56:F8:42:A5:C6:4F:47:58:55:E9:22:12:27:C3:64:77:E2:AE:B0:50:99:62:F9:6A:DB:6D:DB:97
```

## Build from Source

Requirements: JDK 17 and Android SDK 35 (`build-tools 35.0.0`).

```bash
./gradlew testDebugUnitTest assembleRelease
```

## Credits &amp; Special Thanks

- **Developer:** Telegram [@rajibhere](https://t.me/rajibhere)
- **Special Thanks:** Huge thanks to **Duxtami** and [**Rapleify**](https://github.com/duxtami/Rapleify) (GPL-3.0) for the original CarrierConfig override engine, Android 16 Shizuku Shell Bridge, and UI foundation that Relefy builds upon and redesigns.
- [Shizuku API](https://github.com/RikkaApps/Shizuku-API) (Apache 2.0)
- [HiddenApiBypass](https://github.com/LSPosed/AndroidHiddenApiBypass) (Apache 2.0)
- [CarrierVanityName](https://github.com/nullbytepl/CarrierVanityName) — inspiration for custom carrier name override
- [Brik](https://github.com/Hotaro26/brik), [backdrop &amp; Capsule](https://github.com/Kyant0), and [compose-floating-tab-bar](https://github.com/elyesmansour/compose-floating-tab-bar) (Apache 2.0)
- Jetpack Compose, Material 3 &amp; DataStore (Apache 2.0)
- Google Sans Flex (SIL Open Font License 1.1)

## License

Licensed under the **GNU General Public License v3.0 or later** ([`GPL-3.0-or-later`](LICENSE)).
