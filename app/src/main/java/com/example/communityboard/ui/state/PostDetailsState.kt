package com.example.communityboard.ui.state

sealed class PostDetailsState {
    object Idle : PostDetailsState()
    data class Loading(val op: PostDetailsOperation) : PostDetailsState()
    data class Success(val op: PostDetailsOperation) : PostDetailsState()
    data class Error(val message: String?) : PostDetailsState()
}

enum class PostDetailsOperation {
    SAVE,
    UNSAVE
}