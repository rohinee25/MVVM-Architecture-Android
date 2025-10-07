package me.rohinee.mvvm.data.api

import me.rohinee.mvvm.data.model.TopHeadlinesResponse
import me.rohinee.mvvm.utils.AppConstants.API_KEY
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.Query

interface NetworkService {
    @Headers("X-Api-Key: $API_KEY", "User-Agent: NewsApp")
    @GET("top-headlines")
    suspend fun getTopHeadlines(@Query("country") country: String): TopHeadlinesResponse
}