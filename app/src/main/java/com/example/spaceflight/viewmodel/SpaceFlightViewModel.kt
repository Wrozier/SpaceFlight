package com.example.spaceflight.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.spaceflight.repository.SpaceFlightRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


class SpaceFlightViewModel @Inject constructor(
    private val repository: SpaceFlightRepository
) : ViewModel() {

    private val _state = MutableStateFlow<SpaceFlightState>(SpaceFlightState.Loading)
    val spaceFlightState: StateFlow<SpaceFlightState> = _state.asStateFlow()

    init {
        loadArticles()
    }

    private fun loadArticles() {
        viewModelScope.launch {
            try {
                val response = repository.getArticles(limit = 30, offset = 0)  // ← key line: set limit higher
                _state.value = SpaceFlightState.Success(response.articles)  // pass full SpaceFlightResponse
                // Or: SpaceFlightState.Success(response.results)
            } catch (e: Exception) {
                _state.value = SpaceFlightState.Error(e.message ?: "Failed to load")
            }
        }
    }
}