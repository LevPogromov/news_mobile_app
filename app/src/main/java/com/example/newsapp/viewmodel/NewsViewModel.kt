package com.example.newsapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newsapp.data.model.Article
import com.example.newsapp.data.repository.NewsRepository
import kotlinx.coroutines.launch

class NewsViewModel : ViewModel() {
    private val repository = NewsRepository()
    private val _news = MutableLiveData<List<Article>>()
    val news: LiveData<List<Article>> = _news
    fun loadNews(apiKey: String) {
        viewModelScope.launch {
            try {
                _news.value = repository.getNews(apiKey)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}