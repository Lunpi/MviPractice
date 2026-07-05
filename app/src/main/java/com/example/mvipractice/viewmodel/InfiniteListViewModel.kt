package com.example.mvipractice.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.paging.cachedIn
import com.example.mvipractice.repository.InfiniteListRepository
import com.example.mvipractice.state.InfiniteListState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class InfiniteListViewModel(
    repository: InfiniteListRepository
) : ViewModel() {
    private val _state = MutableStateFlow(InfiniteListState())
    val state = _state.asStateFlow()

    val items = repository.fetch()
    val itemFlow = items.flow.cachedIn(viewModelScope)

    companion object {
        fun Factory(repository: InfiniteListRepository): ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T {
                return InfiniteListViewModel(repository) as T
            }
        }
    }
}
