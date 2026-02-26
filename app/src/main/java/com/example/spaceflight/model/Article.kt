package com.example.spaceflight.model

import com.google.gson.annotations.SerializedName

data class Article(
    val id: Int,
    val title: String,
    val url: String,
    @SerializedName("image_url") val imageUrl: String?,
    val news_site: String?,
    val summary: String?,
    @SerializedName("published_at") val publishedAt: String?,
)