package com.example.todos.data.repository

import com.example.todos.data.model.User   // ✅ ADD THIS
import com.example.todos.data.model.Todo
import com.example.todos.data.remote.RetrofitClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


/**
 * Repository class to handle data operations
 * Acts as a single source of truth for user data
 * Separates the data layer from the UI layer
 */
class UserRepository {

    // API service instance from RetrofitClient
    private val apiService = RetrofitClient.apiService

    /**
     * Fetches users from the API
     */
    suspend fun getUsers(): Result<List<User>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getUsers()

                if (response.isSuccessful) {
                    val users = response.body()
                    if (users != null) {
                        Result.success(users)
                    } else {
                        Result.failure(Exception("Empty response body"))
                    }
                } else {
                    Result.failure(Exception("HTTP Error: ${response.code()} - ${response.message()}"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    /**
     * Fetch todos by userId
     */
    suspend fun getTodosByUser(userId: Int): Result<List<Todo>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getTodosByUser(userId)

                if (response.isSuccessful) {
                    val todos = response.body()
                    if (todos != null) {
                        Result.success(todos)
                    } else {
                        Result.failure(Exception("Empty todos response"))
                    }
                } else {
                    Result.failure(Exception("HTTP Error: ${response.code()} - ${response.message()}"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
}
