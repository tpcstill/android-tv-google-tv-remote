# Web Remote

Browser-based remote for Android TV / Google TV.

## Requirements
- Node.js 18+
- Computer on the same Wi-Fi network as your Google TV / Chromecast with Google TV

## Run
```bash
npm install
npm start
```

Open http://localhost:3000

From another device on the network: http://<server-ip>:3000

## How it works
The Node.js server (using the `androidtv-remote` library) handles discovery/pairing/control of the TV. The browser only talks to the local server over WebSocket.

First connection triggers the standard 6-digit PIN pairing shown on the TV screen.

## Notes
- Certificates are generated on first pair and can be persisted (future improvement).
- For production use, consider binding to a specific interface and adding basic auth if exposing beyond the LAN.
