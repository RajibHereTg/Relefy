<div align="center">
  <img src="app/src/main/res/drawable/relefy_logo.png" width="92" alt="Relefy" />
  <h1>Relefy</h1>
  <p>Clean 5G &amp; status bar control for Android — rebuilt in <b>Liquid Glass</b> &amp; <b>Material Two-Tone</b>.</p>
  <p>
    <img src="https://img.shields.io/badge/Version-0.10-2E54DB?style=flat-square" alt="Version 0.10" />
    <img src="https://img.shields.io/badge/Android-9%2B-0B6E8A?style=flat-square" alt="Android 9+" />
    <img src="https://img.shields.io/badge/Root-Not%20Required-1C8A52?style=flat-square" alt="No Root" />
    <img src="https://img.shields.io/badge/License-GPL--3.0-475B82?style=flat-square" alt="GPL-3.0" />
  </p>
  <p>
    <a href="https://github.com/RajibHereTg/Relefy/releases/latest">Download APK</a>
    &nbsp;·&nbsp;
    <a href="https://t.me/rajibhere">Telegram (@rajibhere)</a>
    &nbsp;·&nbsp;
    <a href="https://github.com/RajibHereTg/Relefy/issues">Report Issue</a>
  </p>
</div>

---

## Why Relefy?

Most status bar tweak utilities stop at functionality and ship plain black-and-white forms. **Relefy** pairs non-root Shizuku system controls with a full **Liquid Glass** interface — sapphire/indigo/aqua frosted surfaces, specular highlights, a floating glass capsule tab bar, and **100% Google Material Two-Tone icons** throughout every screen.

It runs completely **offline and independent** (no `INTERNET` permission, no remote auto-updater, no trackers, no root, no LSPosed).

---

## What You Get

| Area | Details |
| :--- | :--- |
| **Visual System** | Translucent Liquid Glass cards with specular rim borders over an ambient radial-gradient canvas (Light, Dark &amp; AMOLED modes). |
| **Icon Set** | Every icon in the app uses Google Material Two-Tone (`Icons.TwoTone.*`). |
| **Navigation** | Floating Liquid Glass capsule dock with real-time backdrop blur &amp; AGSL lens refraction (Android 12+/13+), plus a toggle for classic tabs. |
| **5G Badge Control** | Strip the extra `+` from `5G+` / `5G++` or enable Strict 5G display without touching signal bars or actual speeds. |
| **Per-SIM Setup** | Apply changes to SIM 1, SIM 2, or both slots independently, including custom carrier text. |
| **Icon Visibility** | Real `icon_blacklist` switches for VoLTE, VoWiFi, VoNR, Wi-Fi, Mobile, Clock, Battery, Bluetooth, Alarm, NFC, VPN, Rotate, Hotspot, Data Saver, Headset, Cast, and DND. |
| **Text &amp; Clock** | System font weight presets (`Normal`, `Medium`, `Bold`), scale (`0.85×`–`1.3×`), battery percentage, and clock seconds. |
| **Safety** | Overrides stay strictly in memory (`persistent = false`). One tap restores defaults, and a reboot always reverts cleanly. |
| **Privacy** | Zero `INTERNET` permission. Everything stays on your phone. |

---

## Setup in 30 Seconds

1. Grab **`Relefy-v0.10-release.apk`** from the [Releases page](https://github.com/RajibHereTg/Relefy/releases/latest) and install it.
2. Start **Shizuku** via Wireless Debugging or ADB.
3. Launch **Relefy**, approve the Shizuku prompt, and pick your status bar preferences.
4. *(Tip)* Toggle Airplane mode once if your carrier badge takes a moment to redraw.

> **Heads up:** Because overrides are intentionally non-persistent for safety, rebooting resets carrier flags — reopen Relefy with Shizuku active and tap Apply whenever you restart.

---

## App Identity &amp; Verification

Relefy uses its own package name and signing key so it stays completely independent and updates cleanly in-place:

```text
App Name     : Relefy
Package ID   : app.relefy.rajib
Version      : 0.10 (code 10)
Permissions  : READ_PHONE_STATE (optional), ACCESS_NETWORK_STATE
Cert SHA-256 : E3:11:64:14:56:F8:42:A5:C6:4F:47:58:55:E9:22:12:27:C3:64:77:E2:AE:B0:50:99:62:F9:6A:DB:6D:DB:97
```

---

## Build Locally

You'll need **JDK 17** and **Android SDK 35** (`build-tools 35.0.0`):

```bash
git clone https://github.com/RajibHereTg/Relefy.git
cd Relefy
./gradlew testDebugUnitTest assembleRelease
```

Signed release builds pick up `RELEASE_KEYSTORE_*` environment variables automatically (or fall back to the debug keystore for local testing).

---

## Special Thanks &amp; Attribution

- **Developer / Maintainer:** Rajib — Telegram [@rajibhere](https://t.me/rajibhere)
- **Special Thanks:** [**Duxtami / Rapleify**](https://github.com/duxtami/Rapleify) (GPL-3.0) — the original CarrierConfig &amp; Shizuku backend engine that Relefy credits and builds on independently.
- **Open-Source Stack:** [Shizuku API](https://github.com/RikkaApps/Shizuku-API), [HiddenApiBypass](https://github.com/LSPosed/AndroidHiddenApiBypass), [CarrierVanityName](https://github.com/nullbytepl/CarrierVanityName) (idea credit), [Brik](https://github.com/Hotaro26/brik), [Kyant0 backdrop &amp; Capsule](https://github.com/Kyant0), [compose-floating-tab-bar](https://github.com/elyesmansour/compose-floating-tab-bar), Jetpack Compose &amp; Material 3, and Google Sans Flex.

---

## License

Released under the **GNU General Public License v3.0 or later** — see [LICENSE](LICENSE).
