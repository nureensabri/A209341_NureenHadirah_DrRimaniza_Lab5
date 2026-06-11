package com.example.a209341_drrimaniza_lab1

import kotlinx.coroutines.flow.Flow
//connect viewmodel and DAO
class PlantRepository(
    private val dao: PlantDao
) {

    fun getAllPlants(): Flow<List<Plant>> {
        return dao.getAllPlants()
    }

    suspend fun insertPlant(plant: Plant) {
        dao.insertPlant(plant)
    }

    suspend fun deletePlant(plant: Plant) {
        dao.deletePlant(plant)
    }
}