import express from 'express';
import { createServer } from 'http';
import { Server } from 'socket.io';
import path from 'path';
import { fileURLToPath } from 'url';
import { AndroidRemote, RemoteKeyCode } from 'androidtv-remote';

const __filename = fileURLToPath(import.meta.url);
const __dirname = path.dirname(__filename);

const app = express();
const httpServer = createServer(app);
const io = new Server(httpServer);

app.use(express.static(path.join(__dirname, 'public')));
app.use(express.json());

let currentRemote = null;
let currentHost = null;

io.on('connection', (socket) => {
  console.log('Browser client connected');

  socket.on('connect-device', async ({ host }) => {
    if (!host) return socket.emit('error', 'IP address required');

    currentHost = host;
    const options = {
      pairing_port: 6467,
      remote_port: 6466,
      name: 'Web TV Remote',
    };

    currentRemote = new AndroidRemote(host, options);

    currentRemote.on('secret', () => {
      socket.emit('pairing-required');
    });

    currentRemote.on('ready', () => {
      socket.emit('connected', { host });
      console.log(`Connected to ${host}`);
    });

    currentRemote.on('powered', (powered) => socket.emit('state', { powered }));
    currentRemote.on('volume', (vol) => socket.emit('state', { volume: vol }));
    currentRemote.on('current_app', (app) => socket.emit('state', { currentApp: app }));

    currentRemote.on('error', (err) => socket.emit('error', err.message || String(err)));

    try {
      await currentRemote.start();
    } catch (e) {
      socket.emit('error', e.message);
    }
  });

  socket.on('pairing-code', (code) => {
    if (currentRemote) currentRemote.sendCode(code);
  });

  socket.on('key', (keyName) => {
    if (!currentRemote) return;
    const code = RemoteKeyCode[keyName] || RemoteKeyCode.KEYCODE_UNKNOWN;
    currentRemote.sendKey(code);
  });

  socket.on('launch-app', (uri) => {
    if (currentRemote) currentRemote.sendAppLink(uri);
  });

  socket.on('disconnect', () => {
    console.log('Browser client disconnected');
  });
});

const PORT = process.env.PORT || 3000;
httpServer.listen(PORT, '0.0.0.0', () => {
  console.log(`Web remote running at http://localhost:${PORT}`);
  console.log('Open this in a browser on the same network as your Google TV / Chromecast.');
});
