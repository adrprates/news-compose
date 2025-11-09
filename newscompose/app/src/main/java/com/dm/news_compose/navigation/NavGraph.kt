package com.dm.news_compose.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.dm.news_compose.screens.NewsDetailScreen
import com.dm.news_compose.screens.NewsListScreen
import com.dm.news_compose.viewmodel.NewsViewModel

@Composable
fun NavGraph(navController: NavHostController, viewModel: NewsViewModel, apiKey: String) {
    NavHost(navController, startDestination = "list") {
        composable("list") { NewsListScreen(navController, viewModel, apiKey) }
        composable("details/{title}/{link}/{image}") { backStack ->
            val title = backStack.arguments?.getString("title")
            val link = backStack.arguments?.getString("link")
            val image = backStack.arguments?.getString("image")
            NewsDetailScreen(title, link, image, navController)
        }
    }
}