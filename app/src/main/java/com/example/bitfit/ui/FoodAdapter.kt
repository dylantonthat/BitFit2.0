package com.example.bitfit.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.bitfit.data.FoodEntry
import com.example.bitfit.databinding.ItemFoodBinding
import java.text.NumberFormat

class FoodAdapter(
    private val onLongPressDelete: (Long) -> Unit
) : ListAdapter<FoodEntry, FoodAdapter.VH>(Diff) {

    object Diff : DiffUtil.ItemCallback<FoodEntry>() {
        override fun areItemsTheSame(o: FoodEntry, n: FoodEntry) = o.id == n.id
        override fun areContentsTheSame(o: FoodEntry, n: FoodEntry) = o == n
    }

    inner class VH(private val binding: ItemFoodBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(item: FoodEntry) {
            binding.foodName.text = item.name
            binding.calories.text = NumberFormat.getIntegerInstance().format(item.calories)
            binding.subtitle.text = "Calories"
            binding.root.setOnLongClickListener {
                onLongPressDelete(item.id)
                true
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        VH(ItemFoodBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: VH, position: Int) =
        holder.bind(getItem(position))
}
