package com.example.terminal.views

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.compose.TerminalTheme
import com.example.compose.backgroundDark
import com.example.compose.primaryContainerDark
import com.example.compose.primaryDark
import com.example.compose.secondaryDark
import com.example.terminal.TheViewModel
import com.example.terminal.models.Order
import com.example.terminal.models.Waiter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Header(vm: TheViewModel) {
    val waitersList: List<Waiter> = vm.waiters.value
    val tablesList = listOf(1, 2, 3 ,4 ,5, 6, 7)

    var waiterExpanded by remember { mutableStateOf(false) }
    var selectedWaiter by remember { mutableStateOf(if (Order.waiter > 0) {
        waitersList.find { it.id == Order.waiter }?.waiter ?: "Официант"
    } else {
        "Официант"
    })}


    var tableExpanded by remember { mutableStateOf(false) }
    var selectedTable by remember { mutableStateOf(if (Order.table > 0) {
        tablesList.find { it == Order.table }.toString() ?: "Стол"
    } else {
        "Стол"
    })}

    Box(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp))
            .background(primaryContainerDark)
    ) {
        Column(Modifier.padding(horizontal = 24.dp)) {
            Text(
                text = "Новый заказ",
                fontSize = 32.sp,
                color = primaryDark,
                modifier = Modifier.padding(top = 52.dp, bottom = 32.dp)
            )

            Row(modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp), horizontalArrangement = Arrangement.SpaceBetween){
                ExposedDropdownMenuBox(
                    expanded = waiterExpanded,
                    onExpandedChange = { waiterExpanded = !waiterExpanded },
                    modifier = Modifier.width(190.dp)
                ) {
                    TextField(
                        value = selectedWaiter,
                        onValueChange = {},
                        readOnly = true,
                        singleLine = true,
                        textStyle = TextStyle(fontSize = 16.sp),
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(expanded = waiterExpanded)
                        },
                        colors = ExposedDropdownMenuDefaults.textFieldColors(),
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                    )

                    ExposedDropdownMenu(
                        expanded = waiterExpanded,
                        onDismissRequest = { waiterExpanded = false }
                    ) {
                            waitersList.forEach { option ->
                                DropdownMenuItem(
                                    text = {
                                        Text(
                                            option.waiter,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            fontSize = 16.sp
                                        )
                                    },
                                    onClick = {
                                        Order.waiter = option.id
                                        selectedWaiter = option.waiter
                                        waiterExpanded = false
                                    },
                                    contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding
                                )
                            }
                    }
                }



                ExposedDropdownMenuBox(
                    expanded = tableExpanded,
                    onExpandedChange = { tableExpanded = !tableExpanded },
                    modifier = Modifier.width(110.dp)
                ) {
                    TextField(
                        value = selectedTable,
                        onValueChange = {},
                        readOnly = true,
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(expanded = tableExpanded)
                        },
                        colors = ExposedDropdownMenuDefaults.textFieldColors(),
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                    )

                    ExposedDropdownMenu(
                        expanded = tableExpanded,
                        onDismissRequest = { tableExpanded = false }
                    ) {
                        tablesList.forEach { table ->
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        "$table",
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                },
                                onClick = {
                                    selectedTable = "$table"
                                    Order.table = table
                                    tableExpanded = false
                                },
                                contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding
                            )
                        }
                    }
                }
            }



        }
    }
}

@Composable
fun PosListItem(name: String, count: Int, index: Int, price: Float, vm: TheViewModel){



    val dismissState = rememberSwipeToDismissBoxState(
        confirmValueChange = { value ->
            when(value){
                SwipeToDismissBoxValue.StartToEnd -> {
                    vm.changeCount(index, +1)
                    vm.recalculateTotal()
                    false}
                SwipeToDismissBoxValue.EndToStart -> {
                    vm.changeCount(index, -1)
                    vm.recalculateTotal()
                    !(count > 0)}
                SwipeToDismissBoxValue.Settled -> false
            }

        }
    )

    SwipeToDismissBox(state =  dismissState,
        backgroundContent = {
            val color = when (dismissState.dismissDirection) {
                SwipeToDismissBoxValue.StartToEnd -> Color(0xFF4CAF50)
                SwipeToDismissBoxValue.EndToStart -> Color(0xFFF44336)
                SwipeToDismissBoxValue.Settled -> Color.Transparent
            }

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(color)
            )
        }){
        Row(Modifier
            .padding(horizontal = 10.dp)
            .fillMaxWidth()
            .background(color = backgroundDark)
            .height(64.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically){
            Text(
                text = name,
                textAlign = TextAlign.Start,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = primaryDark,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.width(250.dp)
            )
            Text(
                text = "$price * $count",
                fontSize = 18.sp,
                color = secondaryDark
            )
        }
    }


}

@Composable
fun Home(addNew: () -> Unit, vm: TheViewModel){
    TerminalTheme() {
        val context = LocalContext.current
        Box(Modifier.fillMaxSize()){
            Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
                Header(vm)
                Spacer(Modifier.height(24.dp))
                LazyColumn(Modifier
                    .fillMaxWidth()
                    .padding(bottom = 112.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    if (!Order.positions.isEmpty()){
                        items(items = Order.positions, key = { position -> position.dishid }) { position->
                            val dish = vm.dishes.value.find { it.id == position.dishid }
                            val dishName = dish?.name ?: "Неизвестное блюдо"
                            val dishPrice = dish?.price ?: 0f

                            PosListItem(dishName, position.count, position.dishid, dishPrice, vm)
                        }
                    }
                    else item{Text(text = "Добавьте позиции в заказ", fontSize = 18.sp, textAlign = TextAlign.Center, color = secondaryDark, modifier = Modifier.padding(bottom = 10.dp))}

                    item { Button(addNew, Modifier.width(100.dp), colors = ButtonDefaults.buttonColors(primaryContainerDark, primaryDark) ){Text("+", fontSize = 18.sp) } }
                }
            }

            Button({ vm.sendOrder({message ->
                        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()}) }, Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 24.dp)
                .padding(horizontal = 24.dp)
                .height(64.dp)
                .fillMaxWidth()
                , colors = ButtonDefaults.buttonColors(primaryContainerDark, primaryDark)) { Text("Оплатить ${Order.total}", fontSize = 18.sp)}

        }

    }
}