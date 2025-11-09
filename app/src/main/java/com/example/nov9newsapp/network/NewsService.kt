package com.example.nov9newsapp.network

import com.example.nov9newsapp.Utils
import com.example.nov9newsapp.model.News
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class NewsService {

    fun getNewsApi(): NewsApi {
        val api = Retrofit.Builder()
            .addConverterFactory(GsonConverterFactory.create())
            .baseUrl(Utils.BASE_URL)
            .build()
            .create(NewsApi::class.java)
        return api
    }
}