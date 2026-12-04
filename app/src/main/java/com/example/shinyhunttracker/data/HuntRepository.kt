package com.example.shinyhunttracker.data

import androidx.lifecycle.LiveData

class HuntRepository(private val huntDao: HuntDao) {

    val allHunts: LiveData<List<HuntEntity>> = huntDao.getAllHunts()
    
}