package com.example.spaceflight.api

import com.example.spaceflight.model.FlightResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface SpaceApi {

    @GET("v4/articles")
    suspend fun getArticles(
        @Query("limit") limit: Int? = null,
        @Query("offset") offset: Int? = null
    ): FlightResponse
}