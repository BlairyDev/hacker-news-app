package com.kroger.android.interview.hackernews.data

import com.kroger.android.interview.hackernews.data.model.HackerNewsResponse
import com.kroger.android.interview.hackernews.model.Item
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

val BASE_URL = "https://hacker-news.firebaseio.com/"

/**
 * Retrofit service for the Hacker News API
 *
 * https://github.com/HackerNews/API
 */

// https://hacker-news.firebaseio.com/v0/topstories.json?print=pretty
// https://hacker-news.firebaseio.com/v0/item/26068032.json?print=pretty
interface HackerNewsApi {
    @GET("/v0/topstories.json?print=pretty")
    suspend fun getTopStories(): Response<List<String>>

    @GET("/v0/item/{id}.json?print=pretty")
    suspend fun getNewsDetails(@Path("id") id: String): Item
}


