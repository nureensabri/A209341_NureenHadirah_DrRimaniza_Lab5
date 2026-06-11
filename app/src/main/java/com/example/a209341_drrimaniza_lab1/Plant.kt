package com.example.a209341_drrimaniza_lab1

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "plants")
data class Plant(
//hold items (plants)
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val scientificName: String,
    val description: String,
    val imageUri: String = "",
    val imageRes: Int = 0
)