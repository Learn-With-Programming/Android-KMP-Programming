package com.kmp.programming

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.painterResource

import programming.shared.generated.resources.Res
import programming.shared.generated.resources.compose_multiplatform

@Composable
@Preview
fun App() {
    var buyPrice by remember { mutableStateOf(300) }
    var sellPrice by remember { mutableStateOf(500) } //ui change the render { remember { mutableSetOf(500) }
    var profit by remember { mutableStateOf(0) }
        profit = sellPrice - buyPrice
    val greenColor = Color(0xFFEC0A0A)
    var var1: String = "Muzahid"
    MaterialTheme {
        Column(
            modifier = Modifier
                .padding(20.dp)
                .fillMaxSize().safeContentPadding(),
            verticalArrangement = Arrangement.spacedBy(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
//              text = "Buy Price: $buyPrice\nSell Price: $sellPrice\nProfit: $profit",
//              text = "Buy Price: " + (buyPrice - sellPrice) ,
//               text = "Profit is: ${sellPrice-buyPrice}",
//                text = "Profit is: $profit",
                text = "Profit is: ${profit}",
                fontSize = 35.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 45.sp,
                color = greenColor
            )
            Button(
                onClick = {
                    sellPrice = 600
                },
            ){
                Text("Change Sell Price")
            }
        }
    }
}
