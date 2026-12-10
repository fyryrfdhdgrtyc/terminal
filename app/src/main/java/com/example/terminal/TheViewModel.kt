package com.example.terminal

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.terminal.models.Dish
import com.example.terminal.models.Waiter
import com.example.terminal.network.ApiService
import com.example.terminal.network.Client
import kotlinx.coroutines.launch

class TheViewModel: ViewModel() {
    val dishes = mutableStateOf<List<Dish>>(emptyList())
    val waiters = mutableStateOf<List<Waiter>>(emptyList())

    init {
        fetchWaiters()
        fetchDishes()
    }

    fun fetchDishes(){
        viewModelScope.launch {
            try{
                dishes.value = Client.apiService.getAllDishes()
            }
            catch(e: Exception){
                Log.e("FetchingErr", "${e.message}")
            }
        }
    }

    fun fetchWaiters(){
        viewModelScope.launch {
            try{
                waiters.value = Client.apiService.getAllWaiters()
            }
            catch(e: Exception){
                Log.e("FetchingErr", "${e.message}")
            }
        }
    }
}
