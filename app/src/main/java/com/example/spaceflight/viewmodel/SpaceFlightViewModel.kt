package com.example.spaceflight.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.spaceflight.repository.SpaceFlightRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SpaceFlightViewModel(
    private val repository: SpaceFlightRepository = SpaceFlightRepository()
) : ViewModel() {

    private val _state = MutableStateFlow<SpaceFlightState>(SpaceFlightState.Loading)
    val spaceFlightState: StateFlow<SpaceFlightState> = _state.asStateFlow()

    init {
        fetchArticles()
    }

    private fun fetchArticles() {
        viewModelScope.launch {
            _state.value = SpaceFlightState.Loading

            val result = repository.getArticles(limit = 20, offset = 0)

            _state.value = if (result.isSuccess) {
                val articles = result.getOrNull() ?: emptyList()
                SpaceFlightState.Success(articles)
            } else {
                SpaceFlightState.Error(
                    result.exceptionOrNull()?.message ?: "Unknown Error"
                )
            }
        }
    }
}