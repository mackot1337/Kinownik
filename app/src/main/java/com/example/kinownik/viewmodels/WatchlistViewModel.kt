package com.example.kinownik.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kinownik.data.KinownikRepository
import kotlinx.coroutines.launch

class WatchlistViewModel : ViewModel() {
    private val repo = KinownikRepository.get()
    val titles = repo.titlesToWatch()

    fun addTrialTitle() {
        viewModelScope.launch {
            repo.addTrialTitle()
        }
    }
}
