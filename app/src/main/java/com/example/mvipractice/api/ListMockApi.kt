package com.example.mvipractice.api

import com.example.mvipractice.model.ListItem
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

class ListMockApi {
    suspend fun fetch(offset: Int, limit: Int): List<ListItem> {
        delay(duration = 3000.milliseconds)
        return (1..limit).map {
            val index = offset + it
            ListItem(
                id = index,
                title = "Title $index",
                content = "Content $index",
            )
        }
    }
}