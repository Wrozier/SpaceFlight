package com.example.spaceflight.model

import kotlinx.serialization.Serializable

@Serializable
data class SpaceFlightResponse(
    val count: Int?,
    val next: String,
    val previous: Any,
    val articles: List<Article>
)