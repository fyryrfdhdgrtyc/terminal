package com.example.terminal.network

import com.example.terminal.models.Dish
import com.example.terminal.models.Position
import com.example.terminal.models.Waiter
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query
import retrofit2.http.Body
interface ApiService {
    @GET("/alldishes")
    suspend fun getAllDishes(): List<Dish>

    @GET("/allwaiters")
    suspend fun getAllWaiters(): List<Waiter>

    @POST("/order")
    suspend fun newOrder(
        @Query("tableno") tableNo: Int,
        @Query("waiter") waiter: Int,
        @Body positions: List<Position>
        )
}