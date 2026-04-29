package com.example.communityboard.data.repository

import com.example.communityboard.data.local.model.PostEntity
import com.example.communityboard.data.remote.model.NetworkPost
import kotlinx.coroutines.flow.Flow

interface PostRepository {
    suspend fun getPosts() : List<NetworkPost>
    fun getSavedPosts() : Flow<List<PostEntity>>
    suspend fun savePost(post: NetworkPost)
    suspend fun unsavePost(id: Int)
    suspend fun isPostSaved(id: Int): Boolean

}