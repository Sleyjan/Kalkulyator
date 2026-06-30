package com.example.stroitelniy_kalkulyator

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp

@Composable
fun romHisobi(ochiq:() ->Unit) {

    AlertDialog(
        onDismissRequest = { ochiq() },
        confirmButton = {},
        title = { Text(text = "Devor va Romlarni razmerini kiriting", fontSize = 18.sp, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth()) },
        text = {

        })
}