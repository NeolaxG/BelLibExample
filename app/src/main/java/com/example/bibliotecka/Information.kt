package com.example.bibliotecka

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bibliotecka.file.Gides
import com.example.bibliotecka.file.gidesList

@Composable
fun InformationScreen(eventName: String?, data: List<Gides>,) {
    val user = data.find { it.name == eventName }
    if (user != null) {
        Column(modifier = Modifier.systemBarsPadding()) {
            Text("Name: ${user.name}", Modifier.padding(8.dp), fontSize = 22.sp)
            Text("Date: ${user.date}", Modifier.padding(8.dp), fontSize = 22.sp)
            Text("Description: ${user.description}", Modifier.padding(8.dp), fontSize = 22.sp)

        }
    } else {
        Text("Event not found")
    }
}