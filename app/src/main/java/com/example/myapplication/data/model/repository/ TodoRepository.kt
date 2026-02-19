package com.example.myapplication.data.model.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import com.example.myapplication.data.model.remote.NetworkModule
import com.example.myapplication.data.model.remote.TodoPagingSource

class TodoRepository {

    fun getTodos() =
        Pager(
            config = PagingConfig(pageSize = 20),
            pagingSourceFactory = {
                TodoPagingSource(NetworkModule.api)
            }
        ).flow
}
