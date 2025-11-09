package com.example.nov9newsapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nov9newsapp.Utils
import com.example.nov9newsapp.model.News
import com.example.nov9newsapp.network.NewsService
import kotlinx.coroutines.launch

class NewsViewModel : ViewModel() {

    private val _newsList = MutableLiveData<News>()
    val newsList = _newsList as LiveData<News>

    fun getNews() {
        val api = NewsService().getNewsApi()
        viewModelScope.launch {
            _newsList.value = api.getNews(
                q = "tesla", from = "2025-10-09", sortBy = "publishedAt", apiKey = Utils.API_KEY
            ).body()
        }
    }
}