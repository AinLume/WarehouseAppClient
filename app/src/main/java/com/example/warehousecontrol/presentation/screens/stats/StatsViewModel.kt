package com.example.warehousecontrol.presentation.screens.stats

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.warehousecontrol.domain.model.GlobalStats
import com.example.warehousecontrol.domain.usecase.stats.GetGlobalStatsUseCase
import com.example.warehousecontrol.presentation.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class StatsViewModel(
    private val getGlobalStats: GetGlobalStatsUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<UiState<GlobalStats>>(UiState.Loading)
    val state: StateFlow<UiState<GlobalStats>> = _state

    init { load() }

    fun load() {
        viewModelScope.launch {
            _state.value = UiState.Loading
            try {
                _state.value = UiState.Success(getGlobalStats())
            } catch (e: Exception) {
                _state.value = UiState.Error(e.message ?: "Ошибка загрузки")
            }
        }
    }
}