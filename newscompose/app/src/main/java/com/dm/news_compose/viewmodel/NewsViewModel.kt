package com.dm.news_compose.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dm.news_compose.api.RetrofitInstance
import com.dm.news_compose.model.Article
import kotlinx.coroutines.launch

class NewsViewModel : ViewModel() {

    var newsList = mutableStateOf<List<Article>>(emptyList())
        private set

    var isLoading = mutableStateOf(false)
        private set

    var errorMessage = mutableStateOf("")
        private set

    fun searchNews(apiKey: String, query: String) {
        viewModelScope.launch {
            isLoading.value = true
            errorMessage.value = ""
            try {
                val response = RetrofitInstance.api.getNews(apiKey, query)
                newsList.value = response.results ?: emptyList()
            } catch (e: Exception) {
                errorMessage.value = "Erro ao buscar notícias: ${e.localizedMessage}"
            } finally {
                isLoading.value = false
            }
        }
    }
}