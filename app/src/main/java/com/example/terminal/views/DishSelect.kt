package com.example.terminal.views

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.PullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.compose.TerminalTheme
import com.example.compose.primaryDark
import com.example.compose.secondaryDark
import com.example.terminal.TheViewModel
import com.example.terminal.models.Order
import com.example.terminal.models.Position

@Composable
fun ListItem(name: String, price: Float, id: Int, goback: () -> Unit, vm: TheViewModel){
    Column(Modifier
        .padding(10.dp)
        .fillMaxWidth()
        .clickable(enabled = true, onClick = {
            if (Order.positions.any { it.dishid == id }) {
                vm.changeCount(id, +1)
            } else Order.positions.add(Position(id, 1))
            vm.recalculateTotal()
            goback()
        }), horizontalAlignment = Alignment.Start){
        Text(
            text = name,
            textAlign = TextAlign.Start,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = primaryDark
        )
        Text(
            text = "$price",
            textAlign = TextAlign.Start,
            fontSize = 12.sp,
            color = secondaryDark
        )
    }
}

@Composable
fun Select(vm: TheViewModel, goback: () -> Unit) {

    val dishesList = vm.dishes.value

    TerminalTheme {
        PullToRefreshBox(isRefreshing = vm.refreshing, onRefresh = {vm.fetchDishes()}) {
            LazyColumn(Modifier.padding(vertical = 24.dp).fillMaxSize()) {
                if (!dishesList.isEmpty()) {
                    items(dishesList.size) { item ->
                        ListItem(
                            dishesList[item].name,
                            dishesList[item].price,
                            dishesList[item].id,
                            goback,
                            vm
                        )
                    }

                } else item {
                    Box(Modifier.fillParentMaxSize( ), contentAlignment = Alignment.Center) {
                        Text(
                            text = "Нет списка блюд",
                            fontSize = 18.sp,
                            textAlign = TextAlign.Center,
                            color = secondaryDark,
                            modifier = Modifier.padding(bottom = 10.dp)
                        )
                    }
                }
            }
        }

    }


}
