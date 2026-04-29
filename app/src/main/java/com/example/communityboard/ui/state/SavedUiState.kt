package com.example.communityboard.ui.state

import com.example.communityboard.data.local.model.PostEntity
import com.example.communityboard.data.remote.model.NetworkPost

sealed class SavedUiState {
    object Loading : SavedUiState()
    data class Success(val savedPosts : List<PostEntity>) : SavedUiState()
    data class Error(val message: String?, val onRetry: () -> Unit) : SavedUiState()
}