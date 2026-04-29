package com.example.communityboard.data.remote.model

import com.example.communityboard.data.local.model.PostEntity
import com.google.gson.annotations.SerializedName

data class NetworkPost(
    val id: Int,
    val title: String,
    val body: String
)

fun NetworkPost.toEntity() = PostEntity(
    id = id,
    title = title,
    body = body
)
data class PostResponse(
    @SerializedName("posts")
    val networkPosts: List<NetworkPost>
)