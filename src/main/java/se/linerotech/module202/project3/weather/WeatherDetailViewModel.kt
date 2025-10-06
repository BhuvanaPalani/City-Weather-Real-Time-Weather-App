package se.linerotech.module202.project3.weather

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import se.linerotech.module202.project3.api.WeatherRepository

class WeatherDetailViewModel(
    private val repository: WeatherRepository = WeatherRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow<WeatherUiState>(WeatherUiState.Loading)
    val uiState: StateFlow<WeatherUiState> = _uiState

    fun load(cityQueryName: String) {
        _uiState.value = WeatherUiState.Loading
        viewModelScope.launch {
            try {
                val res = repository.fetchCurrent(cityQueryName)
                _uiState.value = WeatherUiState.Success(res)
            } catch (e: Exception) {
                _uiState.value = WeatherUiState.Error(e.message ?: "Unable to retrieve weather right now.")
            }
        }
    }
}
