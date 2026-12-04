package com.example.shinyhunttracker.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.shinyhunttracker.data.HuntRepository

class HuntViewModelFactory (
    private val repository: HuntRepository
    ) : ViewModelProvider.Factory {
        
    }