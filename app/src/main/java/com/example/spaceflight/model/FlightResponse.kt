package com.example.spaceflight.model
import com.google.gson.annotations.SerializedName

data class FlightResponse(
    val count: Int,
    @SerializedName("next") val nextUrl: String?,
    @SerializedName("previous") val previousUrl: String?,
    val results: List<Article>  // Your existing Article model
)