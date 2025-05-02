package com.kroger.android.interview.hackernews.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kroger.android.interview.hackernews.data.model.HackerNewsResponse
import com.kroger.android.interview.hackernews.data.repository.HackerNewsRepository
import com.kroger.android.interview.hackernews.model.Item
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for [com.kroger.android.interview.hackernews.MainActivity]
 */

@HiltViewModel
class MainViewModel @Inject constructor(
    private val hackerNewsRepository: HackerNewsRepository
) : ViewModel() {

    private val _hackerNews = MutableStateFlow<HackerNewsState>(HackerNewsState.Loading)
    val hackerNews: StateFlow<HackerNewsState> = _hackerNews.asStateFlow()

    fun fillData() = viewModelScope.launch {
        when (val response = hackerNewsRepository.getNews()) {
            HackerNewsResponse.Error -> _hackerNews.value = HackerNewsState.Failure
            is HackerNewsResponse.Success -> _hackerNews.value = HackerNewsState.Success(response.news)
        }
    }


    sealed class HackerNewsState {
        data class Success(val hackerNews: List<Item>): HackerNewsState()
        data object Failure: HackerNewsState()
        data object Loading: HackerNewsState()
    }
}
