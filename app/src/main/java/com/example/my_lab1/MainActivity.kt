package com.example.my_lab1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApp()
        }
    }
}
@Composable
fun MyApp() {
    var text by remember { mutableStateOf("") }
    var show by remember { mutableStateOf("") }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(text = if (show.isEmpty()) "Тут будет текст" else "Вы написали: $show")

        Spacer(Modifier.height(20.dp))
        TextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("Пишите тут") }
        )
        Spacer(Modifier.height(20.dp))
        Button(onClick = { show = text }) {
            Text("Показать")
        }
    }
}