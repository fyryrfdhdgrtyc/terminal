package com.example.terminal.network

import com.example.terminal.models.Dish
import com.example.terminal.models.Waiter
import retrofit2.http.GET

interface ApiService {
    @GET("/alldishes")
    suspend fun getAllDishes(): List<Dish>

    @GET("/allwaiters")
    suspend fun getAllWaiters(): List<Waiter>
}