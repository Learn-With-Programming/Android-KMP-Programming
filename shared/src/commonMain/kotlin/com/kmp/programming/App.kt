package com.kmp.programming

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
    var count by remember { mutableStateOf(0) }
    //Tasbih Apps Create Fixed color-plate
    val green = Color(0xFF0B3B2E)
    val cardGreen = Color(0xFF14503F)
    val gold = Color(0xFFE9C46A)
    val cream = Color(0xFFFFFDE7)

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

    //Tasbih Apps Create Design
    MaterialTheme{
        Column(
        modifier = Modifier.fillMaxSize()
            .background(green)
            .safeContentPadding()
            .padding(20.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            //Item 01
            Text(
                text = "ডিজিটাল তাজবিহ",
                fontSize = 35.sp,
                color = gold,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(0.dp, 40.dp, 0.dp, 0.dp)
            )
            //Item 02
            Column(
            modifier = Modifier
                .border(2.dp, gold, CircleShape)
                .size(250.dp)
                .padding(12.dp)
                .border(8.dp, color = gold, CircleShape)
                .background(cream, CircleShape),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,

            ) {
                Text(
                    text = "$count",
                    fontSize = 94.sp,
                    lineHeight = 104.sp,
                    color = green,
                    fontWeight = FontWeight.Bold
                )
            }
            //Item 03
            Row(
                horizontalArrangement = Arrangement.spacedBy(40.dp)
            ) {
                Button(
                    onClick = {
                        count--
                    },
                    enabled = count>0,
                    shape = CircleShape,
                    modifier = Modifier.size(90.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = cream,
                        contentColor = green,
                        disabledContainerColor = cardGreen,
                        disabledContentColor = Color.Gray,
                    )
                ){
                    Text(text = "-", fontSize = 45.sp, lineHeight = 54.sp, fontWeight = FontWeight.Bold)
                }
                Button(
                    onClick = {
                        count++
                    },
                    shape = CircleShape,
                    modifier = Modifier.size(90.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = gold,
                        contentColor = green,
                    )
                ){
                    Text(text = "+", fontSize = 45.sp, lineHeight = 54.sp, fontWeight = FontWeight.Bold)
                }
            }
            //Item 04
            OutlinedButton(
                onClick = {
                    count = 0
                },
                enabled = count>0,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent,
                    contentColor = gold,
                    disabledContainerColor = Color.Gray,
                ),
                modifier = Modifier.fillMaxWidth().padding(50.dp)
            ){
                Text(
                    text = "Reset",
                    fontSize = 25.sp,
                    lineHeight = 35.sp,
                )
            }
        }
    }
}
