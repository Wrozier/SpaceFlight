package com.example.spaceflight.model

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

@Serializable
data class Author(
    val name: String,
    val socials: Any? = null
)
