package com.example.mvipractice.intent

sealed interface ListIntent {
    data object LoadInitial : ListIntent
    data object LoadMore : ListIntent
    data class Select(val id: Int) : ListIntent
    data object Remove : ListIntent
}