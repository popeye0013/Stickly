<p align="center">
  <img src="app/src/main/res/drawable-nodpi/app_icon.png" alt="Stickly app icon" width="96" />
</p>

<h1 align="center">Stickly</h1>

<p align="center">
  Import Telegram sticker packs and export them to WhatsApp.
</p>

<p align="center">
  <a href="https://github.com/popeye0013/Stickly/releases/latest">
    <img src="https://img.shields.io/github/v/release/popeye0013/Stickly?style=for-the-badge&label=latest" alt="Latest release" />
     </a>
    <a href="https://github.com/popeye0013/Stickly/releases">
    <img src="https://img.shields.io/github/downloads/popeye0013/Stickly/total?style=for-the-badge&color=FF4D67&labelColor=2A2A32" alt="Total downloads" />
       <a href="https://github.com/popeye0013/Stickly/stargazers">
    <img src="https://img.shields.io/github/stars/popeye0013/Stickly?style=for-the-badge&color=7C3AED&labelColor=2A2A32" alt="Stars" />
  </a>
  <img src="https://img.shields.io/badge/Android-8.0%2B-3DDC84?style=for-the-badge" alt="Android 8.0+" />
</a>
  <a href="https://github.com/popeye0013/Stickly/releases/download/v1.0/Stickly-v1.0.apk">
    <img src="https://img.shields.io/badge/Download-APK-6750A4?style=for-the-badge" alt="Download APK" />
  </a>

## About

Stickly is a native Android app built with Kotlin, Jetpack Compose and Material 3 Expressive. It reads a sticker pack from a `t.me/addstickers/...` link using a Telegram bot token you provide, converts the stickers locally, and sends them to WhatsApp as a proper sticker pack.

The token stays on your device and is only sent to `api.telegram.org`.

---

## Screenshots

<p align="center">
  <sub>Tap a screenshot to open it full screen, then swipe or use ← → to slide through all three.</sub>
</p>

<table>
  <tr>
    <td align="center"><sub>01</sub></td>
    <td align="center"><sub>02</sub></td>
    <td align="center"><sub>03</sub></td>
  </tr>
  <tr>
    <td><img src="https://raw.githubusercontent.com/popeye0013/Dotfiles/main/Stickly/Screenshots/img1.png" width="260" alt="Stickly screenshot 1" /></td>
    <td><img src="https://raw.githubusercontent.com/popeye0013/Dotfiles/main/Stickly/Screenshots/img2.png" width="260" alt="Stickly screenshot 2" /></td>
    <td><img src="https://raw.githubusercontent.com/popeye0013/Dotfiles/main/Stickly/Screenshots/img3.png" width="260" alt="Stickly screenshot 3" /></td>
  </tr>
</table>

---

## Features

- **Fast parallel imports** with automatic retries and smart pass-through reuse for already-valid static WebP stickers.
- **Reliable sticker conversion** for PNG/WebP, gzipped `TGS`, and WebM sources into WhatsApp-ready WebP without losing stickers to unnecessary emoji fallbacks.
- Keeps static packs under **100 KB** per sticker and animated packs under **500 KB** per sticker.
- **Auto-splits** large sets into balanced WhatsApp-ready packs of 3–30 stickers.
- **Animated Get Started experience** powered by Material 3 Expressive motion.
- Shows an **Added to WhatsApp** badge after a pack is added.
- Tap any sticker to preview it full screen, or long-press up to **25 stickers** to build a custom pack.
- Export any pack as a **ZIP** archive directly from the pack screen.
- Supports **System, Light, and Dark** themes with optional **Material You** dynamic colors.
- Includes a step-by-step **Guide** in Settings for creating a Telegram bot token via [@BotFather](https://t.me/BotFather).
- Persistent in-app hints instead of transient toasts or snackbars.
- **Support options** including UPI and [Buy me a chai](https://buymeachaii.pages.dev).

## How it works

1. Open **Settings → Telegram** and save your bot token. Tap **Guide** for step-by-step instructions using [@BotFather](https://t.me/BotFather).
2. On **Home**, paste a pack link such as `t.me/addstickers/DonutTheDog` and tap **Import pack**.
3. Enter a pack name. WhatsApp always shows **Stickly** as the publisher.
4. Open the imported pack and tap **Add to WhatsApp**, then confirm the preview in WhatsApp.

## Build

Requirements: JDK 17 and Android SDK 36.

```bash
git clone https://github.com/popeye0013/Stickly.git
cd Stickly
./gradlew assembleRelease
```

The output APK is written to:

```text
app/build/outputs/apk/release/app-release.apk
```

## Support

Stickly is free, open source, and has no ads or tracking. If you enjoy using it, you can support development via:

- [Buy me a chai](https://buymeachaii.pages.dev)
- UPI: `paytmqr9whlurzpmu@paytm`

## FAQ

<details>
<summary><strong>Do I need a bot token?</strong></summary>

Yes. Telegram's Bot API needs a token to read sticker sets. Create one with [@BotFather](https://t.me/BotFather), then save it in Stickly Settings. The token stays on your device and is only sent to `api.telegram.org`.

</details>

<details>
<summary><strong>Why is one Telegram pack split into several WhatsApp packs?</strong></summary>

WhatsApp allows only 3–30 stickers per pack. Stickly splits larger sets evenly and names them `Name (1/4)`, `Name (2/4)`, and so on.

</details>

<details>
<summary><strong>Can static and animated stickers be mixed?</strong></summary>

No. WhatsApp rejects mixed packs. If any sticker animates, Stickly converts the whole pack to animated WebP.

</details>

<details>
<summary><strong>Is anything uploaded from my device?</strong></summary>

No analytics or tracking SDKs are included. Only the Telegram Bot API requests needed to read a pack and download its stickers leave your device.

</details>

<details>
<summary><strong>Is Stickly affiliated with Telegram or WhatsApp?</strong></summary>

No. Stickly is an independent, unofficial project. Trademarks and sticker content belong to their respective owners.

</details>

## License

MIT License. See [LICENSE](LICENSE).

Stickly is an unofficial project and is not affiliated with Telegram or WhatsApp.
