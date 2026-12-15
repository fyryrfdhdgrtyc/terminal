package com.example.terminal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.composable
import com.example.compose.TerminalTheme
import com.example.compose.backgroundDark
import com.example.terminal.views.Home
import com.example.terminal.views.Select


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TerminalTheme(darkTheme = true, dynamicColor = false){
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = backgroundDark
                ) {
                    Main()
                }
            }
        }
    }
}

@Preview
@Composable
fun Main() {
        val navController = rememberNavController()
        val vm: TheViewModel = viewModel()
        NavHost(navController = navController, startDestination = "Home"){
            composable("Home"){Home(vm = vm, addNew = {navController.navigate("select")})}
            composable("select"){ Select(vm = vm, goback = {if (navController.currentBackStackEntry?.lifecycle?.currentState == Lifecycle.State.RESUMED) navController.popBackStack()})}
            }

}