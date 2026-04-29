package com.example.communityboard

import android.app.Application
import com.example.communityboard.data.local.AppDatabase
import com.example.communityboard.data.remote.RetrofitClient
import com.example.communityboard.data.repository.PostRepository
import com.example.communityboard.data.repository.PostRepositoryImpl

class MyApp : Application() {
    lateinit var postRepo: PostRepository
    override fun onCreate() {
        super.onCreate()

        val api = RetrofitClient.apiService
        val database = AppDatabase.getDatabase(this)
        postRepo = PostRepositoryImpl(api, database.postDao())
    }
}