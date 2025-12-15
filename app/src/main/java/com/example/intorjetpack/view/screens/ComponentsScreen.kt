
package com.example.intorjetpack.view.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.intorjetpack.view.components.ButtonExample
import com.example.intorjetpack.view.components.LazyColumnExample
import com.example.intorjetpack.view.components.TextFieldExample

@Composable
fun ComponentsScreen() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        item {
            Text(
                text = "Ejemplos de Componentes Jetpack Compose",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF6200EE)
            )
        }

        item {
            HorizontalDivider()
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "1. TextField Example",
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold
            )
            TextFieldExample()
        }

        item {
            HorizontalDivider()
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "2. Button Example",
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold
            )
            ButtonExample()
        }

        item {
            HorizontalDivider()
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "3. LazyColumn Example",
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold
            )
            LazyColumnExample()
        }
    }
}
