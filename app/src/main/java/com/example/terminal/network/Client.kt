package com.example.terminal.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object Client {

    private val retrofit = Retrofit.Builder()
        .baseUrl("https://callmedaddy.tail51ecad.ts.net/") // Базовый адрес API
        .addConverterFactory(GsonConverterFactory.create()) // Автоконвертация JSON в Kotlin-объекты
        .build()

    val apiService: ApiService = retrofit.create(ApiService::class.java)
}