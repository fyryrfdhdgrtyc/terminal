package com.example.terminal

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.room.util.copy
import com.example.terminal.models.Dish
import com.example.terminal.models.Order
import com.example.terminal.models.Position
import com.example.terminal.models.Waiter
import com.example.terminal.network.ApiService
import com.example.terminal.network.Client
import kotlinx.coroutines.launch

class TheViewModel: ViewModel() {
    val dishes = mutableStateOf<List<Dish>>(emptyList())
    val waiters = mutableStateOf<List<Waiter>>(emptyList())
    var refreshing by mutableStateOf(false)

    init {
        fetchWaiters()
        fetchDishes()
    }

    fun fetchDishes(){

        viewModelScope.launch {
            try{
                dishes.value = Client.apiService.getAllDishes()
                refreshing = false
            }
            catch(e: Exception){
                Log.e("FetchingErr", "${e.message}")
                refreshing = false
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



    fun changeCount(dishId: Int, delta: Int) {
        val realIndex = Order.positions.indexOfFirst { it.dishid == dishId }


        if (realIndex == -1) return


        val current = Order.positions[realIndex]
        val newCount = current.count + delta

        if (newCount > 0) {
            Order.positions[realIndex] = current.copy(count = newCount)
        } else {
            Order.positions.removeAt(realIndex)
        }
    }

    fun recalculateTotal() {
        val allDishes = dishes.value

        Order.total = Order.positions.sumOf { position ->
            val dish = allDishes.find { it.id == position.dishid }
            val price = dish?.price ?: 0f
            (price * position.count).toDouble()
        }.toFloat()
    }

    fun sendOrder(message:(String) -> Unit){

        viewModelScope.launch {
            try {
                if (!Order.positions.isEmpty() && Order.table > 0 && Order.waiter > 0){
                    Client.apiService.newOrder(Order.table, Order.waiter, Order.positions)
                    Order.positions.clear()
                    Order.total = 0f
                    message("Успешная оплата заказа")
                }
                else throw Exception("Not enough data to send")

            }
            catch (e: Exception){
                Log.e("SendingErr", "${e.message}")
                message(e.message.toString())

            }
        }
    }
}
