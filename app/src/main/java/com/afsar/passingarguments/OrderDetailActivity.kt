package com.afsar.passingarguments

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController

@Composable
fun OrderDetailScreen(
    navController: NavController,
    product: String,
    quantity: Int,
    price: Int
) {



    Column (
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Text("Order Details")
        Text("Products Name : $product")
        Text("Products Quantity : $quantity")
        Text("Products Price : $price")
        Text("Total Price : ${quantity * price}")
        Button(
            onClick = {
                navController.navigate(Home)
            },
        ) {
            Text("Back")
        }

    }
}

@Preview(showBackground = true)
@Composable
fun OrderDetailScreenPreview(){
    OrderDetailScreen(
        navController = NavController(LocalContext.current),
        product = "Product",
        quantity = 5,
        price = 10000
    )
}