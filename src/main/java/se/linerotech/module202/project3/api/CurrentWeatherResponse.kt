package se.linerotech.module202.project3.api

import com.squareup.moshi.Json

data class CurrentWeatherResponse(
    val location: Location,
    val current: Current
)

data class Location(
    val name: String,
    val country: String
)

data class Current(
    @Json(name = "temp_c") val tempC: Double,
    @Json(name = "is_day") val isDay: Int,
    val condition: Condition,
    val cloud: Int,
    val humidity: Int,
    val uv: Double
)

data class Condition(
    val text: String,
    val code: Int
)
