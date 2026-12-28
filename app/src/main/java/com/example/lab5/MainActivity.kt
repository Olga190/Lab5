package com.example.lab5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Scaffold
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import com.example.lab5.ui.theme.Lab5Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab5Theme {
                TipScreen()
            }
        }
    }
}

@Composable
fun TipScreen() {
    var sum by remember { mutableStateOf("") }
    var count by remember { mutableStateOf("") }
    var tips by remember { mutableStateOf(0f) }



    val discount = remember(count) {
        val c = count.toIntOrNull() ?: 0
        when {
            c in 1..2 -> 3
            c in 3..5 -> 5
            c in 6..10 -> 7
            c > 10 -> 10
            else -> 0
        }
    }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ){
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Сумма заказа: ")
            TextField(
                value = sum,
                onValueChange = { sum = it },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f)
            )
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(top = 8.dp)
        ) {
            Text("Количество блюд: ")
            TextField(
                value = count,
                onValueChange = { count = it },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f)
            )
        }
        Spacer(Modifier.height(24.dp))
        Text("Чаевые:")
        Slider(
            value = tips,
            onValueChange = { tips = it },
            valueRange = 0f..25f,
            steps = 24
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("0")
            Text("25")
        }

        Spacer(Modifier.height(24.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Скидка:", modifier = Modifier.padding(end = 8.dp))
            listOf(3, 5, 7, 10).forEach { d ->
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    RadioButton(
                        selected = discount == d,
                        onClick = {}
                    )
                    Text("$d%")
                }
            }
        }
    }



}

