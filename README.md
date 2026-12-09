# Android TV / Google TV Remote

Android app that turns your phone into a remote control for Chromecast with Google TV, Google TV, and Android TV devices.

**Layout reference:** The UI is designed to match the provided remote control mockup (device dropdown at top, central D-pad, volume/channel, pinned favorite apps at bottom).

## Features
- Automatic device discovery via NSD (`_androidtvremote2._tcp`)
- Select and save devices (persist with DataStore)
- Dropdown at top to switch between saved devices
- Volume, channel, power, D-pad, media controls
- Pin favorite Google TV apps at the bottom — tap to launch on the TV
- One-time pairing with on-screen PIN

## Technical Approach
Uses the **Android TV Remote protocol v2**:
- Discovery: `_androidtvremote2._tcp.local`
- Pairing: TLS port 6467 + 6-digit code
- Control: mTLS port 6466 (protobuf RemoteKeyInject, RemoteSetVolumeLevel, app links)

**App launching:** Send deep links or `market://launch?id=<package>` (e.g. `com.netflix.ninja`, `https://www.youtube.com`, `https://app.primevideo.com`).

### Strong references for the protocol implementation
- [theharisshah/androidremote](https://github.com/theharisshah/androidremote) — Modular Kotlin (protocol + Compose). Best starting point.
- [sonalder-darlene/libremote-android-tv](https://github.com/sonalder-darlene/libremote-android-tv)
- [tronikos/androidtvremote2](https://github.com/tronikos/androidtvremote2)

## Current Status
- Gradle project skeleton (Compose + Material 3)
- MainActivity with remote UI layout matching the reference image (device dropdown, power/home/mute, D-pad, media, volume/channel, pinned apps)
- DeviceDiscovery.kt stub using NsdManager
- Permissions for network discovery

## Next Steps
1. Implement full pairing + control channel (extract from theharisshah/androidremote or port the Python logic)
2. Persist saved devices + selected device with DataStore
3. Wire UI buttons to send keycodes (POWER=26, VOLUME_UP=24, CHANNEL_UP=166, etc.)
4. Allow users to pin/unpin apps and store their launch URIs
5. Live volume feedback and reconnect logic

## Build
Open in Android Studio, sync Gradle, run on a device on the same Wi-Fi as your Google TV / Chromecast with Google TV.

## License
MIT
