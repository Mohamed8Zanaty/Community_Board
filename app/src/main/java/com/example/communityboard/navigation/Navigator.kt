package com.example.communityboard.navigation

import androidx.navigation3.runtime.NavKey

class Navigator(val state: NavigationState) {
    fun navigate(route: NavKey) {
        if(route in state.backStacks.keys) {
            if (route == state.topLevelRoute) {
                val backStack = state.backStacks[route]
                backStack?.let {
                    while (it.size > 1) {
                        it.removeLastOrNull()
                    }
                }
            } else {
                state.topLevelRoute = route
            }
        } else {
            state.backStacks[state.topLevelRoute]?.add(route)
        }
    }
    fun goBack() {
        val currentBackStack = state.backStacks[state.topLevelRoute]
            ?: error("Back Stack for ${state.topLevelRoute} does not exist")
        val currentRoute = currentBackStack.last()
        if(currentRoute == state.topLevelRoute) {
            state.topLevelRoute = state.startRoute
        } else {
            currentBackStack.removeLastOrNull()
        }
    }
}