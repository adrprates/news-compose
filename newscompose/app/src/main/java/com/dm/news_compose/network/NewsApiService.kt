package com.dm.news_compose.api

import com.dm.news_compose.model.NewsResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApiService {
    @GET("api/1/news")
    suspend fun getNews(
        @Query("apikey") apiKey: String,
        @Query("q") query: String,
        @Query("language") language: String = "pt"
    ): NewsResponse
}
