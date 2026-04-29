package com.example.communityboard.navigation

import androidx.compose.ui.res.painterResource
import com.example.communityboard.R

data class BottomNavItem(
    val icon: Int,
    val label: String,
)

val TOP_LEVEL_DESTINATIONS = mapOf(
    Route.Feed to BottomNavItem(
        icon = R.drawable.feed,
        label = "Feed"
    ),
    Route.Saved to BottomNavItem(
        icon = R.drawable.saved,
        label = "Saved"
    )
)