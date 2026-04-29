package com.example.communityboard.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.communityboard.data.local.model.PostEntity
import com.example.communityboard.data.remote.model.NetworkPost
import com.example.communityboard.data.repository.PostRepository
import com.example.communityboard.ui.state.PostDetailsOperation
import com.example.communityboard.ui.state.PostDetailsState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PostDetailsViewModel(
    private val repo: PostRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow<PostDetailsState>(PostDetailsState.Idle)
    val uiState : StateFlow<PostDetailsState> = _uiState

    fun checkIfSaved(id: Int) {
        viewModelScope.launch {
            try {
                val isSaved = repo.isPostSaved(id)
                _uiState.value = if (isSaved)
                    PostDetailsState.Success(PostDetailsOperation.UNSAVE)
                else
                    PostDetailsState.Idle
            } catch (e: Exception) {
                _uiState.value = PostDetailsState.Idle
            }
        }
    }
    fun savePost(post: NetworkPost) {
        viewModelScope.launch {
            _uiState.value = PostDetailsState.Loading(PostDetailsOperation.SAVE)
            try {
                repo.savePost(post)
                _uiState.value = PostDetailsState.Success(PostDetailsOperation.UNSAVE)
            } catch (e: Exception) {
                _uiState.value = PostDetailsState.Error(e.message)
            }
        }
    }
    fun unsavePost(id: Int) {
        viewModelScope.launch {
            _uiState.value = PostDetailsState.Loading(PostDetailsOperation.UNSAVE)
            try {
                repo.unsavePost(id)
                _uiState.value = PostDetailsState.Success(PostDetailsOperation.SAVE)
            } catch (e: Exception) {
                _uiState.value = PostDetailsState.Error(e.message)
            }
        }
    }
    fun toggleSave(post: NetworkPost) {
        viewModelScope.launch {
            if (repo.isPostSaved(post.id)) repo.unsavePost(post.id)
            else repo.savePost(post)
        }
    }
}