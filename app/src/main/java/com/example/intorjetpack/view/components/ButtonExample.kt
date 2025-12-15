package com.example.intorjetpack.view.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ButtonExample() {
    var contador by remember { mutableIntStateOf(0) }
    var mensaje by remember { mutableStateOf("Presiona el botón para comenzar") }
    var colorFondo by remember { mutableStateOf(Color(0xFFF5F5F5)) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(colorFondo)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = mensaje,
            fontSize = 16.sp,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Button(
            onClick = {
                contador++
                mensaje = when {
                    contador == 1 -> "¡Primer click! Sigue presionando"
                    contador < 5 -> "Has presionado $contador veces"
                    contador == 5 -> "¡5 clicks! ¡Excelente!"
                    contador < 10 -> "Llevas $contador clicks"
                    else -> "¡Wow! Ya van $contador clicks 🎉"
                }

                colorFondo = when {
                    contador % 3 == 0 -> Color(0xFFE3F2FD)
                    contador % 3 == 1 -> Color(0xFFFFF3E0)
                    else -> Color(0xFFF1F8E9)
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF6200EE)
            )
        ) {
            Text(
                text = "Presionar (Clicks: $contador)",
                fontSize = 16.sp
            )
        }

        OutlinedButton(
            onClick = {
                contador = 0
                mensaje = "Contador reseteado. ¡Empieza de nuevo!"
                colorFondo = Color(0xFFF5F5F5)
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        ) {
            Text("Resetear contador")
        }
    }
}
