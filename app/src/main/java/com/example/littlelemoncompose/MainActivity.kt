package com.example.littlelemoncompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Row(modifier=Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly, verticalAlignment = Alignment.CenterVertically) {
                Categories.forEach {
                    MenuCategory(category = it)
                }
            }
        }
    }
}

@Composable
fun MenuCategory(category: String) {
    Button(onClick = {}, colors = ButtonDefaults.buttonColors(Color.LightGray), shape = RoundedCornerShape(40), modifier = Modifier.padding(5.dp)) {
        Text(text=category)
    }
}

val Categories = listOf(
    "Appetizers",
    "Salads",
    "Mains",
    "Desserts",
    "Beverages"
)