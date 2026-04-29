package com.example.communityboard

import android.content.Context
import com.example.communityboard.ui.viewmodel.FeedViewModel
import com.example.communityboard.ui.viewmodel.PostDetailsViewModel
import com.example.communityboard.ui.viewmodel.SavedViewModel

object AppContainer {
    fun provideFeedViewModel(context: Context) : FeedViewModel {
        val app = context.applicationContext as MyApp
        return FeedViewModel(app.postRepo)
    }
    fun provideSavedViewModel(context: Context) : SavedViewModel {
        val app = context.applicationContext as MyApp
        return SavedViewModel(app.postRepo)
    }
    fun providePostDetailsViewModel(context: Context) : PostDetailsViewModel {
        val app = context.applicationContext as MyApp
        return PostDetailsViewModel(app.postRepo)
    }
}