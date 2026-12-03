package com.example.shinyhunttracker.data

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface HuntDao {

    @Insert
    suspend fun insertHunt(hunt: HuntEntity)

    @Update
    suspend fun updateHunt(hunt: HuntEntity)

    @Delete
    suspend fun deleteHunt(hunt: HuntEntity)

    @Query("SELECT * FROM hunts ORDER BY id DESC")
    fun getAllHunts(): LiveData<List<HuntEntity>>
}
