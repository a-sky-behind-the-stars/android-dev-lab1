package com.example.lab1.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun DetailsScreen(modifier: Modifier = Modifier,
                onBack:()->Unit){
    Column(){
        Button(onClick = onBack){Text ("Повернутися назад")}
        Text("Деталі про пісню")
    }
}