package com.dm.news_compose.model

data class NewsResponse(
    val status: String?,
    val totalResults: Int?,
    val results: List<Article>?
)

data class Article(
    val article_id: String?,
    val title: String?,
    val description: String?,
    val link: String?,
    val image_url: String?,
    val source_id: String?,
    val source_name: String?
)
