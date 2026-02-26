package com.example.spaceflight.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.spaceflight.repository.SpaceFlightRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.koin.android.annotation.KoinViewModel


//@KoinViewModel
class SpaceFlightViewModel(
    private val repository: SpaceFlightRepository
) : ViewModel() {

    private val _state = MutableStateFlow<SpaceFlightState>(SpaceFlightState.Loading)
    val spaceFlightState: StateFlow<SpaceFlightState> = _state.asStateFlow()

    init {
        fetchArticles()
    }

    fun fetchArticles() {  // made public for refresh support
        viewModelScope.launch {
            _state.value = SpaceFlightState.Loading

            val result = repository.getArticles(limit = 20, offset = 0)

            _state.value = result.fold(
                onSuccess = { SpaceFlightState.Success(it) },
                onFailure = { SpaceFlightState.Error(it.message ?: "Unknown error") }
            )
        }
    }
}