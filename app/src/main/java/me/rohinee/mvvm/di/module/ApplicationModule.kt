package me.rohinee.mvvm.di.module

import android.content.Context
import dagger.Module
import dagger.Provides
import me.rohinee.mvvm.MVVMApplication
import me.rohinee.mvvm.data.api.NetworkService
import me.rohinee.mvvm.di.ApplicationContext
import me.rohinee.mvvm.di.BaseUrl
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
class ApplicationModule(private val application: MVVMApplication) {
 @ApplicationContext
 @Provides
 fun provideContext(): Context {
    return  application
 }
 @BaseUrl
 @Provides
 fun provideBaseUrl(): String = "https://newsapi.org/v2/"

    @Provides
    fun provideGsonConverterFactory(): GsonConverterFactory = GsonConverterFactory.create()

    @Provides
    @Singleton
    fun provideNetworkService(
        @BaseUrl baseUrl: String,
        gsonConverterFactory: GsonConverterFactory
    ): NetworkService {
        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .addConverterFactory(gsonConverterFactory)
            .build()
            .create(NetworkService::class.java)
    }
}

