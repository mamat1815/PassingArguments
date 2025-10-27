package com.afsar.passingarguments

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.afsar.passingarguments.ui.theme.PassingArgumentsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PassingArgumentsTheme {
                BasicNavigationApp()
            }
        }
    }
}

@Composable
fun BasicNavigationApp() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Home
    ){
        composable<Home> {
            HomeScreen (
                onNavigateToDetail = { productName, quantity, price ->
                    navController.navigate(OrderDetails(productName, quantity.toInt(), price.toInt()))
                }
            )
        }

        composable<OrderDetails> {
            val args = it.toRoute<OrderDetails>()
            OrderDetailScreen(
                navController,
                args.productName,
                args.quantity,
                args.price
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PassingArgumentsTheme {

    }
}