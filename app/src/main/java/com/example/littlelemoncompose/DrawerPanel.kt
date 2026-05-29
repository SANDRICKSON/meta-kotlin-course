package com.example.littlelemoncompose

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DrawerPanel(modifier: Modifier = Modifier) {

    val items = List(10) { "Item #$it" }

    LazyColumn {

        items(items) { item ->

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),

                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Text(text = item)

                IconButton(onClick = {}) {
                    Icon(
                        imageVector = Icons.Default.ExitToApp,
                        contentDescription = "Close App"
                    )
                }
            }
        }
    }
}