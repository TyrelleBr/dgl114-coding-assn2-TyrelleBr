package com.example.shinyhunttracker.viemodel

import androidx.lifecycle.ViewModel
import com.example.shinyhunttracker.data.HuntEntity
import androidx.lifecycle.LiveData

import com.example.shinyhunttracker.data.HuntRepository

class HuntViewModel(private val repository: HuntRepository) : ViewModel() {
    val allHunts: LiveData<List<HuntEntity>> = repository.allHunts
}