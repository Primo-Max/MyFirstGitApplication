package com.example.todos.data.remote

import com.example.todos.data.model.User
import com.example.todos.data.model.Todo
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query


interface ApiService {

    @GET("users")
    suspend fun getUsers(): Response<List<User>>

    @GET("todos")
    suspend fun getTodosByUser(
        @Query("userId") userId: Int
    ): Response<List<Todo>>
}
