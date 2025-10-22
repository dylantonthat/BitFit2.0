package com.example.bitfit.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.bitfit.data.AppDatabase
import com.example.bitfit.data.FoodEntry
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class Stats(
    val count: Int = 0,
    val total: Int = 0,
    val avg: Double = 0.0,
    val min: Int? = null,
    val max: Int? = null
)

class FoodViewModel(app: Application) : AndroidViewModel(app) {
    private val dao = AppDatabase.get(app).foodDao()

    val entries: StateFlow<List<FoodEntry>> = dao.getAll()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    val stats: StateFlow<Stats> = entries
        .map { list ->
            if (list.isEmpty()) {
                Stats() // all zeros/nulls
            } else {
                val cals = list.map { it.calories }
                Stats(
                    count = cals.size,
                    total = cals.sum(),
                    avg = cals.average(),
                    min = cals.minOrNull(),
                    max = cals.maxOrNull()
                )
            }
        }
        .stateIn(viewModelScope, SharingStarted.Lazily, Stats())

    fun addFood(name: String, calories: Int) = viewModelScope.launch {
        dao.insert(FoodEntry(name = name.trim(), calories = calories))
    }

    fun delete(id: Long) = viewModelScope.launch {
        dao.deleteById(id)
    }
}
