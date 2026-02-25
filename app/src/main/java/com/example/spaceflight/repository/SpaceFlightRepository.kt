package com.example.spaceflight.repository

import com.example.spaceflight.api.SpaceApi
import com.example.spaceflight.model.Article
import com.example.spaceflight.model.FlightResponse
import com.example.spaceflight.remote.RetrofitClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class SpaceFlightRepository(
    private val api: SpaceApi = RetrofitClient.api
) {

    suspend fun getArticles(
        limit: Int = 20,
        offset: Int = 0
    ): Result<List<Article>> = withContext(Dispatchers.IO) {
        try {
            val response: FlightResponse = api.getArticles(
                limit = limit,
                offset = offset
            )
            val articles = response.results ?: emptyList()
            Result.success(articles)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}