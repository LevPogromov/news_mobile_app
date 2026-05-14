package com.example.newsapp.data.model

data class Article(
    val title: String,
    val description: String?,
    val urlToImage: String?,
    val publishedAt: String,
    val url: String
)