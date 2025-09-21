package com.example.memestreamquatro.apiServices

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object GiphyRetrofitObject {

    val baseURL = "https://api.giphy.com/"

    fun getInstance(): Retrofit {
        return Retrofit.Builder().baseUrl(baseURL)
            .addConverterFactory((GsonConverterFactory.create()))
            .build()
    }
}