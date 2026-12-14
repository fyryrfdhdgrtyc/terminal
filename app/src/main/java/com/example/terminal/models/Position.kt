package com.example.terminal.models

import com.google.gson.annotations.SerializedName

data class Position(
    @SerializedName("dish_id") var dishid: Int,
    @SerializedName("count") var count: Int
)
