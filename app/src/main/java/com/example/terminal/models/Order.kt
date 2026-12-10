package com.example.terminal.models

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

object Order {
    var table = 0
    var waiter = 0

    val positions = mutableStateListOf<Position>()

    val dishes= mutableStateListOf<String>()

    var total by mutableFloatStateOf(0f)
}