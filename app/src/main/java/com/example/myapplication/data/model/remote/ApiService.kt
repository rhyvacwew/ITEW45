package com.example.myapplication.data.model.remote

import com.example.myapplication.data.model.Todo
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("todos")
    suspend fun getTodos(
        @Query("_page") page: Int,
        @Query("_limit") limit: Int
    ): List<Todo>
}
