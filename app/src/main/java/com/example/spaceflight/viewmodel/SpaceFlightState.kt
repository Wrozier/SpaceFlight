package com.example.spaceflight.viewmodel

import com.example.spaceflight.model.Article

sealed class SpaceFlightState {
    data object Loading : SpaceFlightState()
    data class Success(val articles: List<Article>) : SpaceFlightState()  // replace Article with your model
    data class Error(val message: String) : SpaceFlightState()
}