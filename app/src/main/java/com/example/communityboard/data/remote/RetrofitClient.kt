package com.example.communityboard.data.remote

import com.example.communityboard.data.remote.service.ApiService
import com.google.gson.Gson
import okhttp3.ConnectionSpec
import okhttp3.Dns
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.net.Inet4Address
import java.net.InetAddress

object RetrofitClient {
    private const val BASE_URL = "https://dummyjson.com/"
    val apiService: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(
                GsonConverterFactory.create()
            )
            .build()
            .create(ApiService::class.java)
    }
}