package com.example.spaceflight.repository

import com.example.spaceflight.api.SpaceApi
import com.example.spaceflight.model.Article
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.IOException

class SpaceFlightRepository(private val api: SpaceApi) {

    suspend fun getArticles(limit: Int = 20, offset: Int = 0): Result<List<Article>> =
        withContext(Dispatchers.IO) {
            try {
                val response = api.getArticles(limit, offset)
                Result.success(response.results)
            } catch (e: IOException) {
                // Network errors (no internet, timeout, etc.)
                Result.failure(e)
            } catch (e: Exception) {
                // Other unexpected errors (e.g., parsing, server 5xx)
                Result.failure(e)
            }
        }

    // Optional: later add search, refresh, etc.
}