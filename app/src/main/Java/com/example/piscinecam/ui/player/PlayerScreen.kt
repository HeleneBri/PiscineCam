package com.example.piscinecam.ui.player

import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material.icons.filled.VolumeOff

@Composable
fun PlayerScreen(
    navController: NavController,
    cameraUrl: String
) {
    println(">>> PlayerScreen AFFICHÉ avec URL = $cameraUrl")

    val context = LocalContext.current

    // 🎧 État du son ON/OFF
    var isAudioEnabled by remember { mutableStateOf(true) }

    // 🎥 Création du player
    val player = remember {
        ExoPlayer.Builder(context).build().apply {
            val mediaItem = MediaItem.fromUri(Uri.parse(cameraUrl))
            setMediaItem(mediaItem)
            prepare()
            playWhenReady = true
            volume = 1f   // Son activé par défaut
        }
    }

    // 🧹 Nettoyage du player quand on quitte l'écran
    DisposableEffect(Unit) {
        onDispose {
            player.release()
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {

        // 🎬 PlayerView (ExoPlayer)
        AndroidView(
            modifier = Modifier.fillMaxSize(),
            factory = {
                PlayerView(context).apply {
                    this.player = player
                    useController = false   // Pas de contrôles RTSP
                }
            }
        )

        // 🔊 Bouton SON ON/OFF — remonté de 80dp
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(end = 20.dp, bottom = 80.dp),   // <-- bouton plus haut
            contentAlignment = Alignment.BottomEnd
        ) {
            Surface(
                color = Color.Black.copy(alpha = 0.4f),
                shape = MaterialTheme.shapes.small
            ) {
                IconButton(
                    onClick = {
                        isAudioEnabled = !isAudioEnabled
                        player.volume = if (isAudioEnabled) 1f else 0f
                    }
                ) {
                    Icon(
                        imageVector = if (isAudioEnabled) Icons.Filled.VolumeUp else Icons.Filled.VolumeOff,
                        contentDescription = "Audio Toggle",
                        tint = Color.White
                    )
                }
            }
        }
    }
}
