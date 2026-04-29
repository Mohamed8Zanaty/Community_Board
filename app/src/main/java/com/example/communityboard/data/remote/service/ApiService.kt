package com.example.communityboard.data.remote.service

import com.example.communityboard.data.remote.model.NetworkPost
import com.example.communityboard.data.remote.model.PostResponse
import retrofit2.http.GET

interface ApiService {
    @GET("posts")
    suspend fun getPosts(): PostResponse
}

