package com.example.terminal.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object Client {

    private val retrofit = Retrofit.Builder()
        .baseUrl("http://192.168.0.73:8000/") // Базовый адрес API
        .addConverterFactory(GsonConverterFactory.create()) // Автоконвертация JSON в Kotlin-объекты
        .build()

    val apiService: ApiService = retrofit.create(ApiService::class.java)
}