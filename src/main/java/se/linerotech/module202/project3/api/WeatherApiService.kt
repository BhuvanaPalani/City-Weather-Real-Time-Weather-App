package se.linerotech.module202.project3.api

import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApiService {
    @GET("current.json")
    suspend fun getCurrentWeather(
        @Query("key") apiKey: String,
        @Query("q") cityQuery: String,
        @Query("aqi") aqi: String = "no"
    ): CurrentWeatherResponse
}
