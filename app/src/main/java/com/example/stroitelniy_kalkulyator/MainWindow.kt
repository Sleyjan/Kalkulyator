package com.example.stroitelniy_kalkulyator
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
@Preview(showBackground = true)
fun AsosiyOyna() {

    var eshikRomOYnasiOchiq by remember { mutableStateOf(false) }
    var result by remember { mutableStateOf("") }
    var text1 by remember { mutableStateOf("") }
    var text2 by remember { mutableStateOf("") }
    var text3 by remember { mutableStateOf("") }

    var gishtOynasiOchiq by remember { mutableStateOf(false) }
    var devorOynasiOchiq by remember { mutableStateOf(false) }

    var isStandart by remember { mutableStateOf(false) }
    var isNoStandart by remember { mutableStateOf(false) }

    var ishalf by remember { mutableStateOf(false) }
    var isnormal by remember { mutableStateOf(false) }
    var isnonormal by remember { mutableStateOf(false) }


Column {
    Spacer(modifier = Modifier.height(25.dp))

    Row(modifier = Modifier.fillMaxWidth(),
        horizontalArrangement =  Arrangement.Center){

        OutlinedButton(onClick = { gishtOynasiOchiq = true ; devorOynasiOchiq = false } ,
            colors = ButtonDefaults.outlinedButtonColors(containerColor = Color.LightGray)) {
            Text(text = "G'isht turi")
        }
        Spacer(modifier = Modifier.width(40.dp))

        OutlinedButton (onClick = { devorOynasiOchiq = true; gishtOynasiOchiq =false } ,
            colors = ButtonDefaults.outlinedButtonColors(containerColor = Color.LightGray),
            ) {
            Text(text = "Devor turi")
        }


    }
    if (gishtOynasiOchiq) {
        Gisht(
            isStandart = isStandart,
            isNoStandart = isNoStandart,
            onStandartChange = {isStandart = it},
            onNoStandartChange = {isNoStandart = it},
            ochish =  {gishtOynasiOchiq = false})

    }

    if (devorOynasiOchiq ){
        Devor(
            ishalf = ishalf,
            isnormal = isnormal,
            isnonormal = isnonormal,
            onHalfChange = { ishalf = it },
            onNormalChange = {isnormal = it},
            onNoNormalChange = { isnonormal = it},

            ochish = {devorOynasiOchiq = false})
    }
    Spacer(modifier = Modifier.height(25.dp))

    OutlinedButton (onClick = { eshikRomOYnasiOchiq = true } ,
        colors = ButtonDefaults.outlinedButtonColors(containerColor = Color.LightGray),
    ) {
        Text(text = "Eshik_Rom")
    }
    if (eshikRomOYnasiOchiq){
        romHisobi(
            ochiq = {eshikRomOYnasiOchiq = false}
        )
    }
    Spacer(modifier = Modifier.height(25.dp))

    Row(modifier = Modifier
        .fillMaxWidth()
        .align(Alignment.CenterHorizontally))
    {
        Icon(imageVector = Icons.Default.Person, contentDescription = "User Icon",
            modifier = Modifier
                .width(60.dp)
                .align(Alignment.CenterVertically))

        TextField( value = text1,
            onValueChange = {text1 = it},
            label = { Text(text ="Balandlik",
                fontSize = 15.sp)},
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            )

    }
    Spacer(modifier = Modifier.padding(10.dp))
    Row(modifier = Modifier
        .fillMaxWidth()
        .align(Alignment.CenterHorizontally)){
        Icon(imageVector = Icons.Default.Person, contentDescription = "User Icon",
            modifier = Modifier
                .width(60.dp)
                .align(Alignment.CenterVertically))

        TextField( value = text2,
            onValueChange = {text2 = it},
            label = { Text(text ="Eni",
                fontSize = 15.sp)},
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true
        )

    }

    Spacer(modifier = Modifier.padding(10.dp))
    Row(modifier = Modifier
        .fillMaxWidth()
        .align(Alignment.CenterHorizontally)){
        Icon(imageVector = Icons.Default.Person, contentDescription = "User Icon",
            modifier = Modifier
                .width(60.dp)
                .align(Alignment.CenterVertically))

        TextField( value = text3,
            onValueChange = {text3 = it},
            label = { Text(text ="Narxi",
                fontSize = 15.sp)},
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true
        )

    }
    Spacer(modifier = Modifier.padding(20.dp))

    Row( modifier = Modifier.align(Alignment.CenterHorizontally)) {
        OutlinedButton(
            onClick = {
                // 1. Matnlarni xavfsiz ravishda Int (butun son) turiga o'giramiz
                val b = text1.toFloatOrNull() ?: 0f
                val e = text2.toFloatOrNull() ?: 0f
                val n = text3.toFloatOrNull() ?: 0f
                val d = b * e

                // 2. Endi b, e va n oddiy Int sonlar bo'lgani uchun ularni ko'paytirish mumkin!
                val jami = when {
                    ishalf == true && isStandart ->  d/0.01625
                    ishalf == true && isNoStandart-> d/0.022
                    isnormal == true && isStandart ->  d/0.0078
                    isnormal == true && isNoStandart -> d/0.01056
                    isnonormal == true && isStandart ->d/0.01625 + d/0.0078
                    isnonormal == true && isNoStandart -> d/0.022 + d/ 0.01056
                    else -> 0
                }

                result = "Jami: ${jami.toFloat()}-dona \n ${jami.toFloat()*n} so'm "

            },
            colors = ButtonDefaults.outlinedButtonColors()
        ) {
            Text(text = "Hisoblash")
        }

        Spacer( modifier = Modifier.width(20.dp))
        Text(text = "Natija: $result ",
            modifier = Modifier.align(Alignment.CenterVertically))
    }
}

}





