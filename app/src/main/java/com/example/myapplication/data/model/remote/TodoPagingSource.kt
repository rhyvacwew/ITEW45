package com.example.myapplication.data.model.remote

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.myapplication.data.model.Todo

class TodoPagingSource(
    private val api: ApiService
) : PagingSource<Int, Todo>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Todo> {
        return try {
            val page = params.key ?: 1
            val response = api.getTodos(page, 20)

            LoadResult.Page(
                data = response,
                prevKey = if (page == 1) null else page - 1,
                nextKey = if (response.isEmpty()) null else page + 1
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Todo>): Int? {
        return state.anchorPosition
    }
}
