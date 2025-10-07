package me.rohinee.mvvm.di.component

import android.content.Context
import dagger.Component
import me.rohinee.mvvm.MVVMApplication
import me.rohinee.mvvm.data.api.NetworkService
import me.rohinee.mvvm.data.repository.TopHeadlineRepository
import me.rohinee.mvvm.di.ApplicationContext
import me.rohinee.mvvm.di.module.ApplicationModule
import javax.inject.Singleton

@Singleton
@Component(modules = [ApplicationModule::class])
interface ApplicationComponent {

    fun inject(application : MVVMApplication)

    @ApplicationContext
    fun getContext(): Context

    fun getNetworkService(): NetworkService

    fun getTopHeadlineRepository(): TopHeadlineRepository


}