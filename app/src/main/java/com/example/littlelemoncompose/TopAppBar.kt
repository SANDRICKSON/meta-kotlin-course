package com.example.littlelemoncompose

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource

@Composable
fun TopAppBar(modifier: Modifier = Modifier) {
    Row() {
        IconButton(onClick = {}) {
            Image(painter = painterResource(id=R.drawable.ic_hamburger_menu), contentDescription = "Menu Icon")
        }

        IconButton(onClick = {}) {
            Image(painter = painterResource(id=R.drawable.ic_cart), contentDescription = "Cart")
        }
    }
}