package com.example.shinyhunttracker.viewmodel

import androidx.lifecycle.ViewModel
import com.example.shinyhunttracker.data.HuntEntity
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

import com.example.shinyhunttracker.data.HuntRepository

class HuntViewModel(private val repository: HuntRepository) : ViewModel() {
    val allHunts: LiveData<List<HuntEntity>> = repository.allHunts

    fun insertHunt(hunt: HuntEntity) {
        viewModelScope.launch {
            repository.insertHunt(hunt)
        }
    }

    fun updateHunt(hunt: HuntEntity) {
        viewModelScope.launch {
            repository.updateHunt(hunt)
        }
    }

    fun deleteHunt(hunt: HuntEntity) {
        viewModelScope.launch {
            repository.deleteHunt(hunt)
        }
    }
}