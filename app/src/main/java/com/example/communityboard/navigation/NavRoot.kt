package com.example.communityboard.navigation

import android.content.Context
import android.net.Network
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.example.communityboard.AppContainer
import com.example.communityboard.data.local.model.PostEntity
import com.example.communityboard.data.remote.model.NetworkPost
import com.example.communityboard.ui.screens.FeedScreen
import com.example.communityboard.ui.screens.PostDetailsScreen
import com.example.communityboard.ui.screens.SavedScreen
import com.example.communityboard.ui.state.PostDetailsOperation
import com.example.communityboard.ui.state.PostDetailsState

@Composable
fun NavRoot(
    modifier: Modifier = Modifier
) {
    val navigationState = rememberNavigationState(
        startRoute = Route.Feed,
        topLevelRoutes = TOP_LEVEL_DESTINATIONS.keys
    )
    val navigator = remember {
        Navigator(navigationState)
    }
    val context = LocalContext.current
    Scaffold(
        modifier = modifier,
        bottomBar = {
            BottomNavBar(
                selectedKey = navigationState.topLevelRoute,

            ) {
                navigator.navigate(it)
            }
        }
    ) {
        innerPadding ->
        NavDisplay(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            onBack = navigator::goBack,
            entries = navigationState.toEntries(
                entryProvider {
                    entry<Route.Feed> {
                        val viewModel = viewModel {
                            AppContainer.provideFeedViewModel(context)
                        }
                        val state by viewModel.uiState.collectAsStateWithLifecycle()
                        FeedScreen(
                            state = state,
                            onItemClick = { post ->
                                navigator.navigate(Route.PostDetails(post.id, post.title, post.body))
                            },
                            onRetry = { viewModel.fetchPosts() }
                        )
                    }
                    entry<Route.Saved> {
                        val viewModel = viewModel {
                            AppContainer.provideSavedViewModel(context)
                        }
                        val state by viewModel.uiState.collectAsStateWithLifecycle()
                        SavedScreen(
                            state = state,
                            onItemClick = { post ->
                                navigator.navigate(Route.PostDetails(post.id, post.title, post.body))
                            }
                        )
                    }
                    entry<Route.PostDetails> {(id, title, body) ->
                        val viewModel = viewModel {
                            AppContainer.providePostDetailsViewModel(context)
                        }
                        val state by viewModel.uiState.collectAsStateWithLifecycle()
                        PostDetailsScreen(
                            title = title,
                            body = body,
                            state = state,
                            onClick = {
                                val post = NetworkPost(
                                    id = id,
                                    title = title,
                                    body = body
                                )
                                when (state) {
                                    is PostDetailsState.Idle -> viewModel.savePost(post)
                                    is PostDetailsState.Success if (state as PostDetailsState.Success).op == PostDetailsOperation.SAVE -> viewModel.savePost(post)
                                    is PostDetailsState.Success if (state as PostDetailsState.Success).op == PostDetailsOperation.UNSAVE -> viewModel.unsavePost(id)
                                    else -> {}
                                }
                            },
                            checkIfSaved = {
                                viewModel.checkIfSaved(id)
                            }
                        )
                    }
                }
            )

        )
    }
}
