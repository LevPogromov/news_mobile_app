package com.example.newsapp.data.repository

import com.example.newsapp.data.api.RetrofitInstance
import com.example.newsapp.data.model.Article

class NewsRepository {

    suspend fun getNews(apiKey: String): List<Article> {

        return RetrofitInstance.api
            .getTopHeadlines(apiKey = apiKey)
            .articles
    }
}