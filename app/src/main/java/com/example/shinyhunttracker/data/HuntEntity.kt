package com.example.shinyhunttracker.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "hunts")
data class HuntEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val pokemonName: String,
    val pokemonGameName: String,
    val numOfEncounters:Int = 0,
    val isHuntDone: Boolean = false


) {
}