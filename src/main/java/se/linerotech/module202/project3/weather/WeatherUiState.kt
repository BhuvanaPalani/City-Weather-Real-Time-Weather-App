package se.linerotech.module202.project3.weather

sealed class WeatherUiState {
    data object Loading : WeatherUiState()
    data class Success(val data: se.linerotech.module202.project3.api.CurrentWeatherResponse) : WeatherUiState()
    data class Error(val message: String) : WeatherUiState()
}
