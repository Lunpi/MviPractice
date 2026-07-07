package com.example.mvipractice.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.mvipractice.api.ListMockApi
import com.example.mvipractice.model.ListItem

class InfiniteListRepository(
    private val api: ListMockApi,
) {
    fun fetch(): Pager<Int, ListItem> {
        return Pager(
            config = PagingConfig(
                pageSize = 10,
                enablePlaceholders = true,
            ),
            pagingSourceFactory = {
                InfiniteListPagingSource(api = api)
            }
        )
    }

    suspend fun fetchNoPager(offset: Int, limit: Int): List<ListItem> {
        return api.fetch(offset, limit)
    }
}

class InfiniteListPagingSource(
    private val api: ListMockApi
) : PagingSource<Int, ListItem>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, ListItem> {
        return try {
            val offset = params.key ?: 0
            val limit = params.loadSize
            val data = api.fetch(offset, limit)
            return LoadResult.Page(
                data = data,
                prevKey = if (offset == 0) null else offset - limit,
                nextKey = if (data.isEmpty()) null else offset + data.size
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, ListItem>): Int? {
        return state.anchorPosition?.let {
            state.closestPageToPosition(it)?.prevKey?.plus(state.config.pageSize)
                ?: state.closestPageToPosition(it)?.nextKey?.minus(state.config.pageSize)
        }
    }

}