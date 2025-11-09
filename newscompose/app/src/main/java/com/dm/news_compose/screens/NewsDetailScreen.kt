package com.dm.news_compose.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import androidx.compose.ui.platform.LocalUriHandler
import androidx.navigation.NavController
import com.dm.news_compose.ui.theme.*

@Composable
fun NewsDetailScreen(title: String?, link: String?, image: String?, navController: NavController) {
    val uriHandler = LocalUriHandler.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AzulClaro)
            .padding(16.dp)
    ) {
        Text(
            text = title ?: "Notícia",
            color = AzulRoyal,
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(12.dp))
        AsyncImage(model = image, contentDescription = null, modifier = Modifier.fillMaxWidth())

        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = { uriHandler.openUri(link ?: "") },
            colors = ButtonDefaults.buttonColors(containerColor = Berinjela)
        ) {
            Text("Ler notícia completa", color = AzulClaro)
        }

        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { navController.popBackStack() }) {
            Text("Voltar")
        }
    }
}