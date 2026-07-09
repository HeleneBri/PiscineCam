package com.example.piscinecam.ui.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.piscinecam.R

@Composable
fun HomeScreen(navController: NavController) {

    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        // --- BANDE BLEUE ---
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .background(Color(0xFF0A84FF)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "PiscineCam",
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // --- LOGO ---
        Image(
            painter = painterResource(id = R.drawable.logo_piscinecam),
            contentDescription = "Logo PiscineCam",
            modifier = Modifier
                .size(150.dp)
                .align(Alignment.CenterHorizontally)
        )

        Spacer(modifier = Modifier.height(40.dp))

        // --- BOUTONS ---
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // MES CAMÉRAS
            Button(
                onClick = { navController.navigate("mes_cameras") },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Mes Caméras")
            }

            Spacer(modifier = Modifier.height(20.dp))

            // AJOUTER UNE CAMÉRA
            Button(
                onClick = { navController.navigate("add_camera") },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Ajouter une caméra")
            }

            Spacer(modifier = Modifier.height(20.dp))

            // VOIR LE FLUX VIDÉO
            Button(
                onClick = {
                    // On ouvre la liste des caméras pour choisir laquelle afficher
                    navController.navigate("mes_cameras")
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Voir le flux vidéo")
            }


            Spacer(modifier = Modifier.height(20.dp))

            // PARAMÈTRES
            Button(
                onClick = { navController.navigate("settings") },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Paramètres")
            }
        }
    }
}
