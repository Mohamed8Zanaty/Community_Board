package com.example.communityboard.data.repository

import com.example.communityboard.data.local.dao.PostDao
import com.example.communityboard.data.local.model.PostEntity
import com.example.communityboard.data.remote.model.NetworkPost
import com.example.communityboard.data.remote.model.toEntity
import com.example.communityboard.data.remote.service.ApiService
import kotlinx.coroutines.flow.Flow

class PostRepositoryImpl(
    private val api: ApiService,
    private val dao: PostDao
) : PostRepository {
    override suspend fun getPosts(): List<NetworkPost> {
        return api.getPosts().networkPosts
    }

    override  fun getSavedPosts(): Flow<List<PostEntity>> {
        return dao.getAllPosts()
    }

    override suspend fun savePost(post: NetworkPost) {
        return dao.insertPost(post.toEntity())
    }

    override suspend fun unsavePost(id: Int) {
        dao.deletePost(id)
    }
    override suspend fun isPostSaved(id: Int): Boolean {
        return dao.isPostSaved(id) > 0
    }
}