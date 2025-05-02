package com.kroger.android.interview.hackernews.data.model

import com.kroger.android.interview.hackernews.model.Item

sealed class HackerNewsResponse {
    data class Success(val news: List<Item>): HackerNewsResponse()
    data object Error: HackerNewsResponse()
}