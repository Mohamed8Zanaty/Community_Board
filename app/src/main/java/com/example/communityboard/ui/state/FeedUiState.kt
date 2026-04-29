package com.example.communityboard.ui.state

import com.example.communityboard.data.remote.model.NetworkPost

sealed class FeedUiState {
    object Loading : FeedUiState()
    data class Success(val networkPosts : List<NetworkPost>) : FeedUiState()
    data class Error(val message: String?) : FeedUiState()
}