package com.example.spaceflight.repository

import com.example.spaceflight.model.SpaceFlightResponse

import com.example.spaceflight.api.SpaceApi
import com.example.spaceflight.model.Article
import com.example.spaceflight.model.Author
import javax.inject.Inject

class SpaceFlightRepository @Inject constructor(
    private val api: SpaceApi
) {
    suspend fun getArticles(
        limit: Int = 20,   // ← change this to see more!
        offset: Int = 0
    ): SpaceFlightResponse {
        return api.getArticles(limit = limit, offset = offset)
    }
}