package com.example.spaceflight.api


import com.example.spaceflight.model.SpaceFlightResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface SpaceApi {

    @GET("v4/articles/")
    suspend fun getArticles(
        @Query("limit") limit: Int? = null,
        @Query("offset") offset: Int? = null,
        @Query("search") search: String? = null,
        @Query("ordering") ordering: String? = "-published_at"  // newest first
        // optional: @Query("news_site") newsSite: String? = null, etc.
    ): SpaceFlightResponse
}