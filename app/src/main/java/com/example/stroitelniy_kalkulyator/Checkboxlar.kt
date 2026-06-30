package com.example.stroitelniy_kalkulyator

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconToggleButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Gisht(isStandart: Boolean,
          isNoStandart: Boolean,
          onStandartChange:(Boolean)-> Unit,
          onNoStandartChange:(Boolean) -> Unit,
          ochish: () -> Unit) {


    AlertDialog(
        onDismissRequest = { ochish() },
        confirmButton = {},
        title = { Text(text = "G'isht turini tanlang", fontSize = 18.sp, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth()) },
        text = {

            // Hamma mantiqiy elementlar tekst (text) parametri ichidagi Column ichiga joylashadi
            Column(modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally) {

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(80.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Row {
                        // Standart gisht qismi
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            IconToggleButton(
                                checked =  isStandart,
                                onCheckedChange = {newValue ->
                                    onStandartChange(newValue)
                                if (newValue) {
                                    onNoStandartChange(false)
                                }
                                }
                            ) {
                                Icon(
                                    painter = painterResource(
                                        id = if (isStandart) R.drawable.ic_launcher_foreground else R.drawable.ic_launcher_background
                                    ),
                                    contentDescription = "Like Checkbox",
                                    tint = if (isStandart) Color.Green else Color.Gray // isNoStandart emas, o'zining holati bo'lishi kerak
                                )
                            }
                            Text(text = "Standart")
                        }

                        Spacer(modifier = Modifier.width(60.dp))

                        // Poltara gisht qismi
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            IconToggleButton(
                                checked = isNoStandart,
                                onCheckedChange = { newValue ->
                                    onNoStandartChange(newValue)
                                if(newValue){
                                    onStandartChange(false)
                                } }
                            ) {
                                Icon(
                                    painter = painterResource(
                                        id = if (isNoStandart) R.drawable.ic_launcher_foreground else R.drawable.ic_launcher_background
                                    ),
                                    contentDescription = "Like NoCheckbox",
                                    tint = if (isNoStandart) Color.Green else Color.Gray
                                )
                            }
                            Text(text = "Poltara")
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Yopish tugmasi Column ichida, pastda o'ng tomonda turadi
                OutlinedButton(
                    onClick = { ochish() },
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                ) {
                    Text("Yopish")
                }
            }
        }
    )
}

@Composable
fun Devor(ishalf: Boolean,
          isnormal : Boolean,
          isnonormal : Boolean,
          onHalfChange:(Boolean) -> Unit,
          onNormalChange: (Boolean) -> Unit,
          onNoNormalChange:(Boolean) -> Unit,
    ochish: () -> Unit) {


    AlertDialog(
        onDismissRequest = { ochish() },
        confirmButton = {},
        title = { Text(text = "Devor turini tanlang", fontSize = 18.sp, modifier = Modifier.fillMaxWidth(), textAlign =TextAlign.Center ) },
        text = {
            Column(modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(80.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Row {
                        // Yarim devor
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            IconToggleButton(
                                checked = ishalf,
                                onCheckedChange = {newValeu ->
                                    onHalfChange(newValeu)
                                if (newValeu){
                                    onNormalChange(false); onNoNormalChange (false)
                                } }
                            ) {
                                Icon(
                                    painter = painterResource(
                                        id = if (ishalf) R.drawable.ic_launcher_foreground else R.drawable.ic_launcher_background
                                    ),
                                    contentDescription = "Half Wall",
                                    tint = if (ishalf) Color.Green else Color.Gray
                                )
                            }
                            Text(text = "Yarim")
                        }

                        Spacer(modifier = Modifier.width(30.dp))

                        // Bir devor
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            IconToggleButton(
                                checked = isnormal,
                                onCheckedChange = { newValue ->
                                    onNormalChange( newValue)
                                if(newValue) {
                                    onHalfChange(false); onNoNormalChange(false)
                                } }
                            ) {
                                Icon(
                                    painter = painterResource(
                                        id = if (isnormal) R.drawable.ic_launcher_foreground else R.drawable.ic_launcher_background
                                    ),
                                    contentDescription = "Normal Wall",
                                    tint = if (isnormal) Color.Green else Color.Gray
                                )
                            }
                            Text(text = "Bir")
                        }

                        Spacer(modifier = Modifier.width(30.dp))

                        // Bir yarim devor
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            IconToggleButton(
                                checked = isnonormal,
                                onCheckedChange = {newValeu ->
                                    onNoNormalChange(newValeu)
                                if (newValeu){
                                    onHalfChange(false); onNormalChange(false)
                                }}
                            ) {
                                Icon(
                                    painter = painterResource(
                                        id = if (isnonormal) R.drawable.ic_launcher_foreground else R.drawable.ic_launcher_background
                                    ),
                                    contentDescription = "Thick Wall",
                                    tint = if (isnonormal) Color.Green else Color.Gray
                                )
                            }
                            Text(text = "Bir yarim")
                        }
                    }
                }

                Spacer(modifier = Modifier.height(30.dp))

                // Devor oynasi uchun ham yopish tugmasi
                OutlinedButton(
                    onClick = { ochish() },
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                ) {
                    Text("Yopish")
                }
            }
        }
    )
}