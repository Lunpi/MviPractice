package com.example.mvipractice.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import com.example.mvipractice.intent.ListIntent
import com.example.mvipractice.repository.InfiniteListRepository
import com.example.mvipractice.state.InfiniteListState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class InfiniteListViewModel(
    private val repository: InfiniteListRepository
) : ViewModel() {
    private val _state = MutableStateFlow(InfiniteListState())
    val state = _state.asStateFlow()

    fun onIntent(intent: ListIntent) {
        when (intent) {
            is ListIntent.LoadInitial -> {
                if (_state.value.items.isNotEmpty()) return
                viewModelScope.launch {
                    _state.value = InfiniteListState(
//                        items = repository.fetchPosts(offset = 0, limit = 20),
                        items = repository.fetchUsers(results = 20),
                        offset = 20,
                        error = null,
                    )
                }
            }

            is ListIntent.LoadMore -> {
                if (_state.value.items.isEmpty() || _state.value.isLoading) return
                _state.update { currentState ->
                    currentState.copy(isLoading = true)
                }
                viewModelScope.launch {
//                    val newDataList = repository.fetchPosts(offset = _state.value.offset, limit = 10)
                    val newDataList = repository.fetchUsers(results = 10)
                    _state.update { currentState ->
                        currentState.copy(
                            items = currentState.items + newDataList,
                            isLoading = false,
                            offset = currentState.offset + newDataList.size,
                        )
                    }
                }
            }

            is ListIntent.Select -> {
                _state.update { currentState ->
                    val selection = if (currentState.selectedIds.contains(intent.id)) {
                        currentState.selectedIds - intent.id
                    } else {
                        currentState.selectedIds + intent.id
                    }
                    currentState.copy(
                        selectedIds = selection
                    )
                }
            }

            is ListIntent.Remove -> {
                _state.update { currentState ->
                    currentState.copy(
                        items = currentState.items.filterNot { item ->
                            currentState.selectedIds.contains(
                                item.id
                            )
                        },
                        selectedIds = emptySet(),
                    )
                }
            }
        }
    }

    companion object {
        fun Factory(repository: InfiniteListRepository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(
                    modelClass: Class<T>,
                    extras: CreationExtras
                ): T {
                    return InfiniteListViewModel(repository) as T
                }
            }
    }
}
