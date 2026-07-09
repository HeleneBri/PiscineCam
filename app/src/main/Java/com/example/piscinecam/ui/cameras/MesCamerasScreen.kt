package com.example.piscinecam.ui.cameras

import android.net.Uri
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.piscinecam.data.AppDatabase
import com.example.piscinecam.data.Camera
import com.example.piscinecam.data.CameraViewModel
import com.example.piscinecam.data.CameraViewModelFactory
import com.example.piscinecam.ui.navigation.Screen
import androidx.navigation.NavHostController


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MesCamerasScreen(navController: NavHostController) {

    val context = LocalContext.current
    val db = AppDatabase.getDatabase(context)
    val factory = CameraViewModelFactory(db.cameraDao())
    val viewModel: CameraViewModel = viewModel(factory = factory)

    val cameras by viewModel.cameras.collectAsState()

    var cameraToDelete by remember { mutableStateOf<Camera?>(null) }

    LaunchedEffect(Unit) {
        viewModel.cleanEmptyCameras()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mes Caméras") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Retour")
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(cameras) { camera ->

                    CameraItem(
                        camera = camera,
                        onDelete = { cameraToDelete = camera },
                        onView = {

                            // 👉 ENCODAGE DE TON VRAI RTSP
                            val encoded = Uri.encode(camera.rtspUrl)

                            // 👉 NAVIGATION VERS LE PLAYER
                            navController.navigate("player/$encoded")
                        }
                    )

                    Spacer(modifier = Modifier.height(12.dp))
                }
            }

            if (cameraToDelete != null) {
                AlertDialog(
                    onDismissRequest = { cameraToDelete = null },
                    title = { Text("Supprimer la caméra") },
                    text = { Text("Voulez-vous vraiment supprimer cette caméra ?") },
                    confirmButton = {
                        TextButton(
                            onClick = {
                                viewModel.deleteCamera(cameraToDelete!!)
                                cameraToDelete = null
                            }
                        ) {
                            Text("Supprimer", color = Color.Red)
                        }
                    },
                    dismissButton = {
                        TextButton(onClick = { cameraToDelete = null }) {
                            Text("Annuler")
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun CameraItem(camera: Camera, onDelete: () -> Unit, onView: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Text(text = "Nom : ${camera.name}", style = MaterialTheme.typography.titleMedium)
            Text(text = "IP : ${camera.ip}", style = MaterialTheme.typography.bodyMedium)
            Text(text = "RTSP : ${camera.rtspUrl}", style = MaterialTheme.typography.bodyMedium)
            Text(text = "Utilisateur : ${camera.username}", style = MaterialTheme.typography.bodyMedium)
            Text(text = "Mot de passe : ${camera.password}", style = MaterialTheme.typography.bodyMedium)

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Voir la caméra",
                color = Color(0xFF1E88E5),
                modifier = Modifier
                    .clickable { onView() }
                    .padding(bottom = 8.dp)
            )

            Icon(
                imageVector = Icons.Default.Delete,
                contentDescription = "Supprimer",
                tint = Color.Red,
                modifier = Modifier
                    .size(28.dp)
                    .clickable { onDelete() }
            )
        }
    }
}
