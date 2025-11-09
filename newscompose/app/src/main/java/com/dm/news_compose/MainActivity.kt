
package com.dm.news_compose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.navigation.compose.rememberNavController
import com.dm.news_compose.navigation.NavGraph
import com.dm.news_compose.viewmodel.NewsViewModel

import androidx.lifecycle.viewmodel.compose.viewModel
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()
            val viewModel: NewsViewModel = viewModel()

            MaterialTheme {
                NavGraph(
                    navController = navController,
                    viewModel = viewModel,
                    apiKey = "pub_5499116bb97b40c6a28abc05764cc963"
                )
            }
        }
    }
}