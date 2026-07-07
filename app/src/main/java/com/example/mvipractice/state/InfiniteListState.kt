package com.example.mvipractice.state

import com.example.mvipractice.model.ListItem

data class InfiniteListState(
    val items: List<ListItem> = emptyList(),
    val selectedIds: Set<String> = emptySet(),
    val isLoading: Boolean = false,
    val offset: Int = 0,
    val error: String? = null,
)
