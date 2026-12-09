# Android TV / Google TV Remote

Android app that turns your phone into a remote control for Chromecast with Google TV, Google TV, and Android TV devices.

## Features
- Device discovery (mDNS / NSD)
- One-time pairing with on-screen PIN
- Volume up/down/mute (with live level feedback)
- Channel up/down (where supported)
- Power on/off
- D-pad / navigation, Home, Back, Menu
- Media playback controls
- Optional: app launching, keyboard input, touchpad

## Technical Approach
Uses the **Android TV Remote protocol v2** (same as the official Google TV app):
- Discovery: `_androidtvremote2._tcp.local`
- Pairing: TLS on port 6467 with certificate exchange + 6-digit code
- Control: mTLS on port 6466 with protobuf messages for key injection, volume, power, etc.

### Recommended Starting Points
Instead of implementing the protocol from scratch, base the work on existing open-source Kotlin implementations:
- [theharisshah/androidremote](https://github.com/theharisshah/androidremote) — Clean modular structure (protocol module + Jetpack Compose UI). Excellent reference.
- [sonalder-darlene/libremote-android-tv](https://github.com/sonalder-darlene/libremote-android-tv) — Lightweight, pure Kotlin protocol.
- [tronikos/androidtvremote2](https://github.com/tronikos/androidtvremote2) — Mature Python reference (widely used, including Home Assistant).

## Suggested Project Structure
```
app/                  # Jetpack Compose UI (Material 3)
protocol/             # Pure Kotlin protocol implementation (pairing, control, protobuf)
  src/main/proto/     # Remote message protobufs
```

## Stack Recommendations
- Language: Kotlin
- UI: Jetpack Compose + Material 3
- Networking: OkHttp / raw sockets + TLS (or coroutines)
- Discovery: Android NSDManager
- Security: Android Keystore for client certificates
- Min SDK: 26+ (or 21 if you carefully handle TLS)
- Build: Gradle Kotlin DSL + Version Catalogs

## Getting Started
1. Clone this repo
2. Open in Android Studio
3. Study one of the reference implementations above
4. Implement discovery + pairing first, then key injection

## Notes on Volume / Power / Channels
- Volume and power work well once paired (device must have Android TV Remote Service).
- Channel control depends on the TV/app (HDMI-CEC or specific keycodes).
- Pure Chromecast (no Google TV OS) has more limited remote features; focus on Google TV / Android TV for full control.
- For media casting itself, consider Google Cast SDK separately if needed.

## License
MIT (or your preference)
