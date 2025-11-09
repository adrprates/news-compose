package com.dm.news_compose.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.dm.news_compose.model.Article
import com.dm.news_compose.ui.theme.AzulClaro
import com.dm.news_compose.ui.theme.AzulRoyal
import com.dm.news_compose.ui.theme.Berinjela
import com.dm.news_compose.viewmodel.NewsViewModel
import android.net.Uri

@Composable
fun NewsListScreen(navController: NavController, viewModel: NewsViewModel, apiKey: String) {
    val news by viewModel.newsList
    val isLoading by viewModel.isLoading
    val error by viewModel.errorMessage

    var searchText by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AzulClaro)
            .padding(12.dp)
    ) {
        Text(
            "NewsNow 🗞️",
            color = AzulRoyal,
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = searchText,
                onValueChange = { searchText = it },
                label = { Text("Buscar notícia") },
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Button(
                onClick = { viewModel.searchNews(apiKey, searchText) },
                colors = ButtonDefaults.buttonColors(AzulRoyal)
            ) {
                Text("Buscar", color = AzulClaro)
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = AzulRoyal)
            }
        } else if (error.isNotEmpty()) {
            Text(error, color = Berinjela)
        } else {
            LazyColumn {
                items(news) { article ->
                    NewsCard(article) {
                        val safeTitle = article.title ?: "Sem título"
                        val safeLink = article.link ?: ""
                        val safeImage = article.image_url ?: ""

                        navController.navigate(
                            "details/${Uri.encode(safeTitle)}/${Uri.encode(safeLink)}/${Uri.encode(safeImage)}"
                        )
                    }
                }
            }

        }
    }
}

@Composable
fun NewsCard(article: Article, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = AzulRoyal.copy(alpha = 0.1f))
    ) {
        Row(modifier = Modifier.padding(8.dp)) {
            AsyncImage(
                model = article.image_url,
                contentDescription = null,
                modifier = Modifier.size(80.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Column {
                Text(article.title ?: "Sem título", color = AzulRoyal)
                Text(
                    article.description ?: "Sem descrição",
                    color = Berinjela,
                    maxLines = 2
                )
            }
        }
    }
}