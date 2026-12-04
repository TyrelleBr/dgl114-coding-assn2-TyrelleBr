package com.example.shinyhunttracker.data

import androidx.lifecycle.LiveData

class HuntRepository(private val huntDao: HuntDao) {

    val allHunts: LiveData<List<HuntEntity>> = huntDao.getAllHunts()

    suspend fun insertHunt(hunt: HuntEntity) {
        huntDao.insertHunt(hunt)
    }

    suspend fun updateHunt(hunt: HuntEntity) {
        huntDao.updateHunt(hunt)
    }

    suspend fun deleteHunt(hunt: HuntEntity) {
        huntDao.deleteHunt(hunt)
    }

}