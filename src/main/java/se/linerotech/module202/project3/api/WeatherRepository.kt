package se.linerotech.module202.project3.api

import retrofit2.HttpException
import se.linerotech.module202.project3.BuildConfig
import java.io.IOException

class WeatherRepository {
    suspend fun fetchCurrent(cityQueryName: String): CurrentWeatherResponse {
        val key = BuildConfig.WEATHER_API_KEY
        require(key.isNotBlank()) { "WEATHER_API_KEY is blank. Put it in app/build.gradle (with quotes)." }
        try {
            return NetworkModule.weatherApi.getCurrentWeather(
                apiKey = key,
                cityQuery = cityQueryName,
                aqi = "no"
            )
        } catch (e: HttpException) {
            val code = e.code()
            val body = e.response()?.errorBody()?.string().orEmpty()
            throw RuntimeException("HTTP $code: ${if (body.isNotBlank()) body else (e.message() ?: "HTTP error")}")
        } catch (e: IOException) {
            throw RuntimeException("Network error: check internet connection.")
        } catch (e: Exception) {
            throw RuntimeException("Unexpected error: ${e.message}")
        }
    }
}
