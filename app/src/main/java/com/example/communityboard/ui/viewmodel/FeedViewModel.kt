package com.example.communityboard.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.communityboard.data.repository.PostRepository
import com.example.communityboard.ui.state.FeedUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class FeedViewModel(
    private val repo: PostRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow<FeedUiState>(FeedUiState.Loading)
    val uiState: StateFlow<FeedUiState> = _uiState

    init {
        fetchPosts()
    }
     fun fetchPosts() {
        viewModelScope.launch {
            _uiState.value = FeedUiState.Loading
            try {
                val posts = repo.getPosts()
                _uiState.value = FeedUiState.Success(posts)
            } catch (e: Exception) {
                _uiState.value = FeedUiState.Error(e.message)
            }
        }
    }
}