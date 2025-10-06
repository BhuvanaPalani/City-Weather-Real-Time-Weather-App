package se.linerotech.module202.project3.city

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.recyclerview.widget.GridLayoutManager
import se.linerotech.module202.project3.R
import se.linerotech.module202.project3.databinding.ActivityCitySelectionBinding
import se.linerotech.module202.project3.weather.WeatherDetailActivity

class CitySelectionActivity : ComponentActivity() {

    private lateinit var binding: ActivityCitySelectionBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCitySelectionBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val cities = buildCityList()

        binding.recyclerViewCityGrid.apply {
            layoutManager = GridLayoutManager(this@CitySelectionActivity, 2)
            adapter = CityAdapter(cities) { selected ->
                val intent = Intent(this@CitySelectionActivity, WeatherDetailActivity::class.java)
                intent.putExtra(WeatherDetailActivity.EXTRA_CITY_NAME, selected.apiQueryName)
                startActivity(intent)
            }
            setHasFixedSize(true)
        }
    }

    private fun buildCityList(): List<City> = listOf(
        City("Beijing", R.drawable.beijing),
        City("Sydney", R.drawable.sydney),
        City("Paris", R.drawable.paris),
        City("New York", R.drawable.new_york),
        City("London", R.drawable.london),
        City("Rio de Janeiro", R.drawable.rio_de_janeiro),
        City("Moscow", R.drawable.moscow),
        City("Rome", R.drawable.rome),
        City("Agra", R.drawable.agra),
        City("Barcelona", R.drawable.barcelona)
    )
}
