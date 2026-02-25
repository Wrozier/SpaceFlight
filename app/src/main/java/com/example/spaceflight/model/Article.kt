package com.example.spaceflight.model
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

import com.google.gson.annotations.SerializedName

// In your model file (e.g. model/Article.kt)
data class Article(
    val id: Int,
    val title: String,
    val url: String,
    val image_url: String?,         // nullable in API
    val summary: String?,
    val published_at: String?,
    val authors: List<Author>? = null
)

//data class Author(
//    val name: String,
//    val socials: Any
//    // add more if your API returns socials, etc.
//)