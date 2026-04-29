package com.example.communityboard.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.communityboard.data.remote.model.NetworkPost
import com.example.communityboard.ui.screens.components.PostItem
import com.example.communityboard.ui.state.FeedUiState
import kotlin.random.Random

@Composable
fun FeedScreen(
    modifier: Modifier = Modifier,
    state: FeedUiState,
    onItemClick: (NetworkPost) -> Unit,
    onRetry: () -> Unit = {}
) {
    when(state) {
        is FeedUiState.Loading -> {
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
        is FeedUiState.Success -> {
            LazyColumn(
                modifier = modifier
                    .fillMaxSize()
                    .padding(20.dp)
            ) {
                items(state.networkPosts) {
                    PostItem(
                        title = it.title,
                        onItemClick = { onItemClick(it) }
                    )
                }
            }
        }
        is FeedUiState.Error -> {
            Box(
                modifier = modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column {
                    Text("Error: ${state.message}")
                    Button(onClick = onRetry) {
                        Text("Retry")
                    }
                }
            }
        }
    }


}

