# Android TV / Google TV Remote

Two apps that turn your phone or browser into a remote control for Chromecast with Google TV, Google TV, and Android TV devices.

**Layout reference:** Both UIs follow the same remote mockup (device selector at top, central D-pad, volume/channel, pinned favorite apps at bottom).

## Apps

### 1. Android App (native)
Located in the root of this repo.
- Jetpack Compose UI
- Direct protocol implementation (planned)
- Open in Android Studio and run on a device on the same Wi-Fi as your TV

### 2. Web App (browser)
Located in the `web/` folder.
- Runs a local Node.js server that speaks the Android TV Remote v2 protocol
- Open any browser on the same network and use the remote UI
- No install required on the controlling device (phone, laptop, tablet)

## Features (both)
- Device connection (IP entry; auto-discovery planned)
- One-time pairing with on-screen 6-digit PIN
- Volume, channel, power, D-pad, media controls
- Launch favorite apps (Netflix, YouTube, Prime Video, etc.)
- Dropdown / selector for saved devices (planned)

## Technical Approach
Uses the **Android TV Remote protocol v2** (same as the official Google TV app):
- Pairing: TLS on port 6467 + certificate exchange + 6-digit code
- Control: mTLS on port 6466 with protobuf messages
- App launching: deep links or `market://launch?id=<package>`

Browsers cannot speak this protocol directly (raw TCP + client certificates), so the web version uses a small local Node.js backend.

### Protocol references
- [theharisshah/androidremote](https://github.com/theharisshah/androidremote) — best Kotlin reference for the Android app
- [louis49/androidtv-remote](https://github.com/louis49/androidtv-remote) — Node.js library used by the web server
- [tronikos/androidtvremote2](https://github.com/tronikos/androidtvremote2) — Python reference

## Running the Web App
```bash
cd web
npm install
npm start
```
Then open http://localhost:3000 (or http://<your-computer-ip>:3000 from another device on the LAN).

Enter the IP of your Google TV / Chromecast with Google TV when prompted. The TV will show a pairing code the first time.

## Running the Android App
Open the project root in Android Studio, sync Gradle, and run on a phone on the same network.

## License
MIT
