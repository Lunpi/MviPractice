package com.example.mvipractice.api

import com.example.mvipractice.model.ListItem
import com.example.mvipractice.model.Post
import com.example.mvipractice.model.UserResponse
import kotlinx.coroutines.delay
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query
import kotlin.time.Duration.Companion.milliseconds

class MockApi {
    suspend fun fetch(offset: Int, limit: Int): List<ListItem> {
        delay(duration = 1500.milliseconds)
        return (1..limit).map {
            val index = offset + it
            ListItem(
                id = index.toString(),
                title = "Title $index",
                content = "Content $index",
            )
        }
    }
}

interface JsonPlaceholderApi {
    @GET("posts")
    suspend fun getPosts(
        @Query("_start") start: Int,
        @Query("_limit") limit: Int,
    ): List<Post>

    companion object {
        private const val BASE_URL = "https://jsonplaceholder.typicode.com/"

        fun create(): JsonPlaceholderApi {
            return Retrofit
                .Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(JsonPlaceholderApi::class.java)
        }
    }
}

interface RandomUserApi {
    @GET("api")
    suspend fun getUsers(
        @Query("results") results: Int,
    ): UserResponse

    companion object {
        private const val BASE_URL = "https://randomuser.me/"

        fun create(): RandomUserApi {
            return Retrofit
                .Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(RandomUserApi::class.java)
        }
    }
}
