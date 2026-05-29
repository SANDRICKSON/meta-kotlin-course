package com.example.littlelemoncompose

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@Composable
fun HomeScreen(navController: NavController) {
    Scaffold() {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(text = "Home Screen", fontWeight = FontWeight.Bold, fontSize = 32.sp)
            Button(onClick = {
                navController.navigate(MenuList.route)
            }, colors = ButtonDefaults.buttonColors(
                Color(0XFFF4CE14)
            )) {
                Text(text = "Order Take Away")
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun PreviewHomeScreen() {

    HomeScreen(
        navController = rememberNavController()
    )
}