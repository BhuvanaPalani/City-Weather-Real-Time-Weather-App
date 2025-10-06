package se.linerotech.module202.project3.weather

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.viewModels
import androidx.core.view.isGone
import androidx.core.view.isVisible
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.launch
import se.linerotech.module202.project3.R
import se.linerotech.module202.project3.databinding.ActivityWeatherDetailBinding
import kotlin.math.roundToInt

class WeatherDetailActivity : ComponentActivity() {

    companion object { const val EXTRA_CITY_NAME = "extra_city_name" }

    private lateinit var binding: ActivityWeatherDetailBinding
    private val viewModel: WeatherDetailViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWeatherDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val city = intent.getStringExtra(EXTRA_CITY_NAME) ?: ""

        // quick diagnostic (you already saw keyLen=32, good)
        Toast.makeText(
            this,
            "city=$city, keyLen=${se.linerotech.module202.project3.BuildConfig.WEATHER_API_KEY.length}",
            Toast.LENGTH_SHORT
        ).show()

        collectUiState()
        if (city.isNotBlank()) viewModel.load(city) else showError("Missing city.")
    }

    private fun collectUiState() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    when (state) {
                        is WeatherUiState.Loading -> showLoading()
                        is WeatherUiState.Success -> showWeather(state)
                        is WeatherUiState.Error -> showError(state.message)
                    }
                }
            }
        }
    }

    private fun showLoading() = with(binding) {
        progressBarLoadingWeather.isVisible = true
        textViewErrorMessage.isGone = true
    }

    private fun showError(message: String) = with(binding) {
        progressBarLoadingWeather.isGone = true
        textViewErrorMessage.isVisible = true
        textViewErrorMessage.text = message

        textViewTemperatureValue.text = "-- °C"
        textViewConditionText.text = "—"
        textViewCloudinessValue.text = "--%"
        textViewHumidityValue.text = "--%"
        textViewUvIndexValue.text = "--"
    }

    private fun showWeather(s: WeatherUiState.Success) = with(binding) {
        progressBarLoadingWeather.isGone = true
        textViewErrorMessage.isGone = true

        val c = s.data.current
        textViewTemperatureValue.text = "${c.tempC.roundToInt()} °C"
        textViewConditionText.text = c.condition.text
        textViewCloudinessValue.text = "${c.cloud}%"
        textViewHumidityValue.text = "${c.humidity}%"
        textViewUvIndexValue.text = formatUv(c.uv)

        Toast.makeText(this@WeatherDetailActivity, "Temp: ${c.tempC}°C", Toast.LENGTH_SHORT).show()

        layoutWeatherRoot.setBackgroundResource(
            selectBackgroundRes(isDay = c.isDay == 1, conditionText = c.condition.text, cloudiness = c.cloud)
        )
    }

    private fun formatUv(uv: Double): String =
        if (uv == 0.0) "0" else String.format("%.2f", uv)

    private fun selectBackgroundRes(isDay: Boolean, conditionText: String, cloudiness: Int): Int {
        val t = conditionText.lowercase()
        return when {
            listOf("rain", "drizzle", "storm", "shower", "thunder").any { t.contains(it) } ->
                R.drawable.background_rainy
            !isDay -> R.drawable.background_night
            cloudiness >= 60 || t.contains("cloud") -> R.drawable.background_cloudy
            else -> R.drawable.background_sunny
        }
    }
}
