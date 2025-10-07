package me.rohinee.mvvm.di.module

import androidx.lifecycle.ViewModelProvider
import dagger.Module
import dagger.Provides
import me.rohinee.mvvm.data.repository.TopHeadlineRepository
import me.rohinee.mvvm.di.ActivityContext
import me.rohinee.mvvm.ui.base.ViewModelProviderFactory
import me.rohinee.mvvm.ui.topheadline.TopHeadlineAdapter
import me.rohinee.mvvm.ui.topheadline.TopHeadlineViewModel
import androidx.activity.ComponentActivity
import android.content.Context

@Module
class ActivityModule(private val activity: ComponentActivity) {

    @Provides
    @ActivityContext
    fun provideContext(): Context {
        return activity
    }


    @Provides
    fun provideTopHeadlineViewModel(topHeadlineRepository: TopHeadlineRepository): TopHeadlineViewModel {
        return ViewModelProvider(
            activity,
            ViewModelProviderFactory(TopHeadlineViewModel::class) {
                TopHeadlineViewModel(topHeadlineRepository)
            })[TopHeadlineViewModel::class.java]
    }

    @Provides
    fun provideTopHeadlineAdapter() = TopHeadlineAdapter(ArrayList())

}