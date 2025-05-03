package com.kroger.android.interview.hackernews.data.repository

import android.util.Log
import com.kroger.android.interview.hackernews.data.HackerNewsApi
import com.kroger.android.interview.hackernews.data.model.HackerNewsResponse
import com.kroger.android.interview.hackernews.model.Item
import retrofit2.adapter.rxjava2.Result.response
import javax.inject.Inject

/**
 *  Repository for fetching hacker news data
 */
interface HackerNewsRepository {
    suspend fun getNews() : HackerNewsResponse
}

class HackerNewsRepositoryReal @Inject constructor(
    private val hackerNewsApi: HackerNewsApi
): HackerNewsRepository {

    override suspend fun getNews(): HackerNewsResponse {
        val topStories = hackerNewsApi.getTopStories()

        return if (topStories.isSuccessful) {
            val result = buildList<Item> {
                val response: List<String>? = topStories.body()?.take(20)

                response?.forEach { story ->
                    val newsDetail = hackerNewsApi.getNewsDetails(story)
                    Log.i("TAG", newsDetail.title + "NewsDetail")
                    add(newsDetail)
                }
            }

            HackerNewsResponse.Success(result)
        } else {
            HackerNewsResponse.Error
        }


    }
}
