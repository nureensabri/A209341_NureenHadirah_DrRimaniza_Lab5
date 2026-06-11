package com.example.a209341_drrimaniza_lab1

import android.app.Application
import android.content.Context
import android.content.SharedPreferences
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class PlantViewModel(application: Application) :
    AndroidViewModel(application) {

    private val db = Room.databaseBuilder(
        application,
        PlantDatabase::class.java,
        "plant_db"
    ).build()

    private val dao = db.plantDao()

    // Repository
    private val repository = PlantRepository(dao)

    // Shared Preferences
    private val prefs: SharedPreferences =
        application.getSharedPreferences(
            "user_prefs",
            Context.MODE_PRIVATE
        )

    // Selected plant
    var selectedPlant by mutableStateOf<Plant?>(null)
        private set

    // Username
    var userName by mutableStateOf("")
        private set

    // My Activity
    var streak by mutableStateOf(0)
        private set

    var hasCheckedInToday by mutableStateOf(false)
        private set

    val activities = mutableStateListOf<String>()

    // Water Calculator
    var waterResult by mutableStateOf("")
        private set

    // Plant fields (follow Plant.kt)
    var plantId by mutableStateOf(0)
        private set

    var plantName by mutableStateOf("")
        private set

    var scientificName by mutableStateOf("")
        private set

    var description by mutableStateOf("")
        private set

    var imageUri by mutableStateOf("")
        private set

    var imageRes by mutableStateOf(0)
        private set

    // Room Database
    private val _myPlants =
        MutableStateFlow<List<Plant>>(emptyList())

    val myPlants: StateFlow<List<Plant>>
            = _myPlants.asStateFlow()

    init {

        // Load username
        userName =
            prefs.getString("name", "") ?: ""

        // Load streak
        streak =
            prefs.getInt("streak", 0)

        // Check today's date
        val savedDate =
            prefs.getString(
                "last_check_in",
                ""
            )

        val today =
            SimpleDateFormat(
                "yyyyMMdd",
                Locale.getDefault()
            ).format(Date())

        hasCheckedInToday =
            savedDate == today

        // Load Room database
        viewModelScope.launch {

            repository.getAllPlants().collect {

                _myPlants.value = it
            }
        }
    }

    fun selectPlant(plant: Plant) {

        selectedPlant = plant

        plantId = plant.id
        plantName = plant.name
        scientificName = plant.scientificName
        description = plant.description
        imageUri = plant.imageUri
        imageRes = plant.imageRes
    }

    fun updateUserName(name: String) {

        userName = name

        prefs.edit()
            .putString("name", name)
            .apply()

        activities.add(
            0,
            "Updated profile name ✏️"
        )
    }

    fun addPlant(plant: Plant) {

        viewModelScope.launch {

            repository.insertPlant(plant)
        }

        activities.add(
            0,
            "Added ${plant.name} 🌱"
        )
    }

    fun deletePlant(plant: Plant) {

        viewModelScope.launch {

            repository.deletePlant(plant)
        }

        activities.add(
            0,
            "Deleted ${plant.name} ❌"
        )
    }

    fun checkInToday() {

        // Prevent multiple check in same day
        if (hasCheckedInToday) return

        streak += 1
        hasCheckedInToday = true

        val today =
            SimpleDateFormat(
                "yyyyMMdd",
                Locale.getDefault()
            ).format(Date())

        // Save data
        prefs.edit()
            .putInt("streak", streak)
            .putString(
                "last_check_in",
                today
            )
            .apply()

        activities.add(
            0,
            "Daily check in completed 🔥"
        )
    }

    fun calculateWater(
        diameter: Int,
        height: Int,
        sunlight: String,
        placement: String,
        state: String
    ) {
        val base = when {
            diameter < 10 -> 100
            diameter <= 20 -> 200
            else -> 300
        }

        val sunFactor = when (sunlight) {
            "Dark" -> 0.8
            "Full Shade" -> 0.8
            "Partial Sun" -> 1.0
            "Grow Lights" -> 1.1
            else -> 1.0
        }

        val placeFactor = when (placement) {
            "Indoors, far from window" -> 0.8
            "Indoors, near window" -> 1.0
            "Outdoors, potted" -> 1.2
            "Outdoors, in ground" -> 1.3
            else -> 1.0
        }

        val result = base * sunFactor * placeFactor

        waterResult = "${result.toInt()} ml per day"
    }
}