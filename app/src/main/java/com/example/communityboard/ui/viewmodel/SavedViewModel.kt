package com.example.communityboard.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.communityboard.data.repository.PostRepository
import com.example.communityboard.ui.state.FeedUiState
import com.example.communityboard.ui.state.SavedUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class SavedViewModel(
    private val repo: PostRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow<SavedUiState>(SavedUiState.Loading)
    val uiState: StateFlow<SavedUiState> = _uiState

    init {
        fetchPosts()
    }
    private fun fetchPosts() {
        viewModelScope.launch {
            _uiState.value = SavedUiState.Loading
            try {
                repo.getSavedPosts()
                    .collect { posts ->
                        _uiState.value = SavedUiState.Success(posts)
                    }
            } catch (e: Exception) {
                _uiState.value = SavedUiState.Error(e.message, ::fetchPosts)
            }
        }
    }
}