package com.example.mvipractice.repository

import com.example.mvipractice.api.JsonPlaceholderApi
import com.example.mvipractice.api.RandomUserApi
import com.example.mvipractice.model.ListItem

class InfiniteListRepository(
    private val api: JsonPlaceholderApi = JsonPlaceholderApi.create(),
    private val userApi: RandomUserApi = RandomUserApi.create()
) {
    suspend fun fetchPosts(offset: Int, limit: Int): List<ListItem> {
        val response = api.getPosts(start = offset, limit = limit)
        return response.map { it.toListItem() }
    }

    suspend fun fetchUsers(results: Int): List<ListItem> {
        val response = userApi.getUsers(results = results)
        return response.results.map { it.toListItem() }
    }
}