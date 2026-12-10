package com.example.terminal.views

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.compose.TerminalTheme
import com.example.compose.primaryContainerDark
import com.example.compose.primaryDark
import com.example.compose.secondaryDark
import com.example.terminal.TheViewModel
import com.example.terminal.models.Order
import com.example.terminal.models.Waiter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Header(vm: TheViewModel = viewModel()) {
    val waitersList: List<Waiter> = vm.waiters.value
    val tablesList = listOf(1, 2, 3 ,4 ,5, 6, 7)

    var waiterExpanded by remember { mutableStateOf(false) }
    var selectedWaiter by remember { mutableStateOf("Официант") }


    var tableExpanded by remember { mutableStateOf(false) }
    var selectedTable by remember { mutableStateOf("Стол") }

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
                                    selectedWaiter = option.waiter
                                    Order.waiter = option.id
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
fun PosListItem(name: String, count: Int){
    Column(Modifier
        .padding(10.dp)
        .fillMaxWidth(), horizontalAlignment = Alignment.Start){
        Text(
            text = name,
            textAlign = TextAlign.Start,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = primaryDark
        )
    }
}

@Composable
fun Home(addNew: () -> Unit, vm: TheViewModel = viewModel()){
    TerminalTheme() {
        Box(Modifier.fillMaxSize()){
            Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
                Header()
                Spacer(Modifier.height(24.dp))
                LazyColumn(Modifier
                    .fillMaxWidth()
                    .padding(bottom = 112.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    items(Order.positions.size) { item ->
                        PosListItem(Order.dishes[item], Order.positions[item].count)
                    }
                    item { Button(addNew, Modifier.width(100.dp), colors = ButtonDefaults.buttonColors(primaryContainerDark, primaryDark) ){Text("+", fontSize = 18.sp) } }
                }
            }
            
            Button({ print("ok") }, Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 24.dp)
                .padding(horizontal = 24.dp)
                .height(64.dp)
                .fillMaxWidth()
                , colors = ButtonDefaults.buttonColors(primaryContainerDark, primaryDark)) { Text("Оплатить", fontSize = 18.sp)}

        }

    }
}