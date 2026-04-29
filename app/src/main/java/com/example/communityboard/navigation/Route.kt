package com.example.communityboard.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface Route : NavKey {

    @Serializable
    data object Feed : Route, NavKey

    @Serializable
    data object Saved : Route, NavKey

    @Serializable
    data class PostDetails(
        val id: Int,
        val title: String,
        val body: String
    ) : Route, NavKey
}