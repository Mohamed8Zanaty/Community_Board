package com.example.communityboard.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.room.Entity
import com.example.communityboard.data.local.model.PostEntity
import com.example.communityboard.data.remote.model.NetworkPost
import com.example.communityboard.ui.screens.components.PostItem
import com.example.communityboard.ui.state.FeedUiState
import com.example.communityboard.ui.state.SavedUiState

@Composable
fun SavedScreen(
    modifier: Modifier = Modifier,
    state: SavedUiState,
    onItemClick: (PostEntity) -> Unit

) {
    when(state) {
        is SavedUiState.Loading -> {
            Box(
                modifier = modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    color = Color.Blue,
                    strokeWidth = 6.dp
                )
            }
        }
        is SavedUiState.Success -> {
            LazyColumn(
                modifier = modifier
                    .fillMaxSize()
                    .padding(20.dp)
            ) {
                items(state.savedPosts) {
                    PostItem(
                        title = it.title,
                        onItemClick = { onItemClick(it) }
                    )
                }
            }
        }
        is SavedUiState.Error -> {
            Box(
                modifier = modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column {
                    Text("Error: ${state.message}")
                    Button(onClick = state.onRetry) {
                        Text("Retry")
                    }
                }
            }
        }
    }
}