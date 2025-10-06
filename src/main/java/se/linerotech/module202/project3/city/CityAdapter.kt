package se.linerotech.module202.project3.city

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import se.linerotech.module202.project3.databinding.ItemCityCardBinding

class CityAdapter(
    private val items: List<City>,
    private val onCitySelected: (City) -> Unit
) : RecyclerView.Adapter<CityAdapter.CityViewHolder>() {

    inner class CityViewHolder(
        private val binding: ItemCityCardBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: City) = with(binding) {
            imageViewCityIllustration.setImageResource(item.illustrationResId)
            cardCity.setOnClickListener { onCitySelected(item) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CityViewHolder {
        val binding = ItemCityCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CityViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CityViewHolder, position: Int) =
        holder.bind(items[position])

    override fun getItemCount() = items.size
}
