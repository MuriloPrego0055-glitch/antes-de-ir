package com.murilo.antesdeir.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.murilo.antesdeir.components.SeletorHorario

@Composable
fun NovoAlarmeScreen() {

    var hora by remember {
        mutableIntStateOf(6)
    }

    var minuto by remember {
        mutableIntStateOf(30)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF8F1))
            .safeDrawingPadding()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Novo alarme ♡",
            color = Color(0xFFC81035),
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(24.dp))

        Text(
            text = "Que horas vamos começar, princesa?",
            color = Color(0xFF90102C),
            fontSize = 16.sp
        )

        Spacer(Modifier.height(24.dp))

        SeletorHorario(
            hora = hora,
            minuto = minuto,
            onHoraChange = { hora = it },
            onMinutoChange = { minuto = it }
        )
    }
}
