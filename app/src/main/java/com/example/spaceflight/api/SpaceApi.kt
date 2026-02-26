package com.example.spaceflight.api

import com.example.spaceflight.model.FlightResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface SpaceApi {

    @GET("articles")
    suspend fun getArticles(
        @Query("limit") limit: Int = 20,
        @Query("offset") offset: Int = 0
    ): FlightResponse
}