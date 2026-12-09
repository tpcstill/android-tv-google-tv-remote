package com.tpcstill.androidtvremote

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    background = Color(0xFF121212),
                    surface = Color(0xFF1E1E1E),
                    primary = Color(0xFFBB86FC)
                )
            ) {
                RemoteScreen()
            }
        }
    }
}

@Composable
fun RemoteScreen() {
    var selectedDevice by remember { mutableStateOf("[TV] Living room") }
    var showDeviceMenu by remember { mutableStateOf(false) }

    // TODO: Replace with real discovery + saved devices from DataStore
    val devices = listOf("[TV] Living room", "[Chromecast] Bedroom", "Add new device...")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF121212))
            .padding(16.dp)
    ) {
        // Top device selector
        Box {
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = Color(0xFF1E1E1E),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                        .clickable { showDeviceMenu = true },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .background(Color.Green, CircleShape)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = selectedDevice,
                        color = Color.White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.weight(1f)
                    )
                    Icon(Icons.Default.KeyboardArrowDown, contentDescription = null, tint = Color.White)
                    Spacer(Modifier.width(8.dp))
                    Icon(Icons.Default.Settings, contentDescription = "Settings", tint = Color.White)
                }
            }
            DropdownMenu(
                expanded = showDeviceMenu,
                onDismissRequest = { showDeviceMenu = false }
            ) {
                devices.forEach { device ->
                    DropdownMenuItem(
                        text = { Text(device) },
                        onClick = {
                            selectedDevice = device
                            showDeviceMenu = false
                            // TODO: Connect to selected device or start pairing
                        }
                    )
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        // Power / Home / Mute row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            RemoteButton(icon = Icons.Default.PowerSettingsNew, label = "Power") { /* send POWER */ }
            RemoteButton(icon = Icons.Default.Home, label = "Home") { /* send HOME */ }
            RemoteButton(icon = Icons.Default.VolumeOff, label = "Mute") { /* send MUTE */ }
        }

        Spacer(Modifier.height(24.dp))

        // D-pad area (simplified circular)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp),
            contentAlignment = Alignment.Center
        ) {
            Surface(
                shape = CircleShape,
                color = Color(0xFF2A2A2A),
                modifier = Modifier.size(200.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    // Center OK
                    Surface(
                        shape = CircleShape,
                        color = Color(0xFF3A3A3A),
                        modifier = Modifier.size(80.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text("OK", color = Color.White, fontWeight = FontWeight.Bold)
                        }
                    }
                    // Directional hints (full clickable areas later)
                    Icon(Icons.Default.KeyboardArrowUp, null, Modifier.align(Alignment.TopCenter).padding(top = 12.dp), tint = Color.White)
                    Icon(Icons.Default.KeyboardArrowDown, null, Modifier.align(Alignment.BottomCenter).padding(bottom = 12.dp), tint = Color.White)
                    Icon(Icons.Default.KeyboardArrowLeft, null, Modifier.align(Alignment.CenterStart).padding(start = 12.dp), tint = Color.White)
                    Icon(Icons.Default.KeyboardArrowRight, null, Modifier.align(Alignment.CenterEnd).padding(end = 12.dp), tint = Color.White)
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        // Back / Exit
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            RemoteButton(icon = Icons.Default.ArrowBack, label = "Back") { /* BACK */ }
            RemoteButton(text = "EXIT") { /* EXIT / MENU */ }
        }

        Spacer(Modifier.height(16.dp))

        // Media controls
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            RemoteButton(icon = Icons.Default.SkipPrevious, label = "Prev") {}
            RemoteButton(icon = Icons.Default.PlayArrow, label = "Play") {}
            RemoteButton(icon = Icons.Default.SkipNext, label = "Next") {}
        }

        Spacer(Modifier.height(24.dp))

        // Volume / Channel / extras
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                RemoteButton(icon = Icons.Default.Add, label = "+") {}
                Text("VOL", color = Color.Gray, fontSize = 12.sp)
                RemoteButton(icon = Icons.Default.Remove, label = "-") {}
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                RemoteButton(text = "CH LIST") {}
                Spacer(Modifier.height(8.dp))
                RemoteButton(text = "GUIDE") {}
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                RemoteButton(icon = Icons.Default.KeyboardArrowUp, label = "CH+") {}
                Text("CH", color = Color.Gray, fontSize = 12.sp)
                RemoteButton(icon = Icons.Default.KeyboardArrowDown, label = "CH-") {}
            }
        }

        Spacer(Modifier.height(24.dp))

        // Pinned favorite apps (Netflix, YouTube, Prime Video from reference)
        Text("Favorite Apps", color = Color.White, fontSize = 14.sp, modifier = Modifier.padding(bottom = 8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            AppShortcut("Netflix", Color(0xFFE50914)) { /* launch market://launch?id=com.netflix.ninja or deep link */ }
            AppShortcut("YouTube", Color(0xFFFF0000)) { /* https://www.youtube.com or vnd.youtube:// */ }
            AppShortcut("Prime", Color(0xFF00A8E1)) { /* https://app.primevideo.com */ }
            // TODO: Allow user to pin more apps
        }

        Spacer(Modifier.weight(1f))

        // Bottom nav placeholder
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = Color(0xFF1E1E1E),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Icon(Icons.Default.SettingsRemote, contentDescription = "Remote", tint = Color.White)
                Icon(Icons.Default.PhoneAndroid, contentDescription = null, tint = Color.Gray)
                Icon(Icons.Default.Apps, contentDescription = null, tint = Color.Gray)
                Icon(Icons.Default.Cast, contentDescription = null, tint = Color.Gray)
            }
        }
    }
}

@Composable
fun RemoteButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector? = null,
    text: String? = null,
    label: String = "",
    onClick: () -> Unit
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Button(
            onClick = onClick,
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2A2A2A)),
            contentPadding = PaddingValues(12.dp)
        ) {
            if (icon != null) {
                Icon(icon, contentDescription = label, tint = Color.White)
            } else if (text != null) {
                Text(text, color = Color.White, fontSize = 12.sp)
            }
        }
        if (label.isNotEmpty() && text == null) {
            Text(label, color = Color.Gray, fontSize = 10.sp)
        }
    }
}

@Composable
fun AppShortcut(name: String, color: Color, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2A2A2A)),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Text(name, color = color, fontWeight = FontWeight.Bold)
    }
}

// Extension for clickable on Surface
@Composable
fun Modifier.clickable(onClick: () -> Unit) = this.then(
    Modifier.clickable(onClick = onClick)
)
