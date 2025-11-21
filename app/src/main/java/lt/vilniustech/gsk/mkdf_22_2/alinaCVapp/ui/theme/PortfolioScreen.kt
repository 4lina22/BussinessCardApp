package com.example.vizitinekortele.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage

@Composable
fun PortfolioScreen(navController: NavController) {

    val projects = listOf(
        "Gimtadienio kvietimas" to "https://i.imgur.com/gzT1gwT.png",
        "Iliustracija" to "https://i.imgur.com/hc84rD5.png",
        "Kvietimas į krikštynas" to "https://i.imgur.com/0d3Xk25.png",
        "Renginio plakatas" to "https://i.imgur.com/5z7hKjx.png",
        "Pyragų reklaminis vizualas" to "https://i.imgur.com/rSPPbPs.jpeg",
        "VGTU plakatas" to "https://i.imgur.com/owtDyiT.jpeg"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp)
            .verticalScroll(rememberScrollState())
    ) {

        Spacer(Modifier.height(32.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.Filled.ArrowBack, contentDescription = "Atgal", tint = Color(0xFF4D5D53))
            }
            Text("Mano portfolio", style = MaterialTheme.typography.headlineMedium)
        }

        Spacer(Modifier.height(24.dp))

        projects.forEach { (title, imgUrl) ->

            Text(title, style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))

            AsyncImage(
                model = imgUrl,
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.FillWidth
            )

            Spacer(Modifier.height(28.dp))
        }
    }
}
