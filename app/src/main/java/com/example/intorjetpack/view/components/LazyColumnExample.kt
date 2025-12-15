package com.example.intorjetpack.view.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.intorjetpack.model.Materia

@Composable
fun LazyColumnExample() {
    var materias by remember {
        mutableStateOf(
            listOf(
                Materia("Base de Datos II", "Docente A", 78),
                Materia("Redes de Computadoras", "Docente B", 88),
                Materia("Ingeniería de Software", "Docente C", 92)
            )
        )
    }

    var nuevaMateria by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFF5F5F5))
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            TextField(
                value = nuevaMateria,
                onValueChange = { nuevaMateria = it },
                label = { Text("Nueva materia") },
                modifier = Modifier.weight(1f),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White
                )
            )

            Button(
                onClick = {
                    if (nuevaMateria.isNotBlank()) {
                        materias = materias + Materia(nuevaMateria, "Por asignar", 0)
                        nuevaMateria = ""
                    }
                },
                modifier = Modifier.align(Alignment.CenterVertically)
            ) {
                Text("+")
            }
        }

        Text(
            text = "Mis Materias (${materias.size})",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(materias) { materia ->
                MateriaCard(
                    materia = materia,
                    onDelete = { materias = materias.filter { it != materia } }
                )
            }
        }
    }
}
