package com.orufy.browser

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.orufy.browser.Repository.HistoryRepository
import kotlinx.coroutines.launch


class HistoryViewModel(
    private val repo: HistoryRepository
) : ViewModel() {

    val history = repo.getHistory()

    fun addUrl(
        url: String,
        title: String = ""
    ) {
        viewModelScope.launch {
            repo.insertOrUpdate(url, title)
        }
    }

    fun clearHistory() {
        viewModelScope.launch {
            repo.clear()
        }
    }

    class Factory(
        private val repo: HistoryRepository
    ) : ViewModelProvider.Factory {

        override fun <T : ViewModel> create(
            modelClass: Class<T>
        ): T {

            if (modelClass.isAssignableFrom(HistoryViewModel::class.java)) {

                @Suppress("UNCHECKED_CAST")
                return HistoryViewModel(repo) as T
            }

            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}



