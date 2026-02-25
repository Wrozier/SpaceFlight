package com.example.spaceflight.viewmodel

import com.example.spaceflight.model.Article

sealed class SpaceFlightState {
    object Loading : SpaceFlightState()
    data class Success(val articles: List<Article>) : SpaceFlightState()
    data class Error(val message: String?) : SpaceFlightState()
}
