package com.murilo.antesdeir.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.murilo.antesdeir.ui.theme.AntesDeIrTheme
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.contentDescription

private val FundoAlarmes = Color(0xFFFFF8F1)
private val VermelhoAlarmes = Color(0xFFC81035)
private val RosaAlarmes = Color(0xFFFFD8DE)
private val TextoAlarmes = Color(0xFF90102C)

data class Alarme(
    val id: Int,
    val horario: String,
    val nome: String,
    val dias: String,
    val ativo: Boolean = true
)

@Composable
fun AlarmesScreen(
    onVoltar: () -> Unit = {},
    onNovoAlarme: () -> Unit = {},
    onEditarAlarme: (Alarme) -> Unit = {}
) {
    var alarmes by remember {
        mutableStateOf(
            listOf(
                Alarme(
                    1,
                    "06:30",
                    "Hora de acordar",
                    "Seg, Ter, Qua, Qui, Sex"
                ),
                Alarme(
                    2,
                    "07:15",
                    "Hora de sair",
                    "Seg, Ter, Qua, Qui, Sex"
                ),
                Alarme(
                    3,
                    "22:00",
                    "Hora de dormir",
                    "Todos os dias",
                    false
                )
            )
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FundoAlarmes)
            .safeDrawingPadding()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // Cabeçalho

        Box(
            modifier = Modifier.fillMaxWidth()
        ) {
            TextButton(
                onClick = onVoltar,
                modifier = Modifier.align(
                    Alignment.CenterStart
                )
            ) {
                Text(
                    text = "‹",
                    color = VermelhoAlarmes,
                    fontSize = 32.sp
                )
            }

            Text(
                text = "Meus alarmes ♡",
                color = VermelhoAlarmes,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(
                    Alignment.Center
                )
            )
        }

        Spacer(Modifier.height(12.dp))

        Text(
            text = "Cada momento importa, princesa!",
            color = TextoAlarmes,
            fontSize = 15.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(24.dp))

        // Lista de alarmes

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(
                items = alarmes,
                key = { it.id }
            ) { alarme ->

                CartaoAlarme(
                    alarme = alarme,

                    onAtivar = { ativo ->
                        alarmes = alarmes.map {
                            if (it.id == alarme.id) {
                                it.copy(ativo = ativo)
                            } else {
                                it
                            }
                        }
                    },

                    onEditar = {
                        onEditarAlarme(alarme)
                    },

                    onExcluir = {
                        alarmes = alarmes.filter {
                            it.id != alarme.id
                        }
                    }
                )
            }

            if (alarmes.isEmpty()) {
                item {
                    Text(
                        text = "Nenhum alarme cadastrado ♡",
                        color = TextoAlarmes,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp)
                    )
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        // Botão de novo alarme

        Button(
            onClick = onNovoAlarme,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = VermelhoAlarmes,
                contentColor = Color.White
            )
        ) {
            Text(
                text = "+ Novo alarme",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(Modifier.height(16.dp))

        Text(
            text = "♡",
            fontSize = 36.sp,
            color = VermelhoAlarmes,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

// Cartão de alarme

@Composable
private fun CartaoAlarme(
    alarme: Alarme,
    onAtivar: (Boolean) -> Unit,
    onEditar: () -> Unit,
    onExcluir: () -> Unit
) {
    Card(
        modifier = Modifier
            .widthIn(max = 360.dp)
            .fillMaxWidth(0.96f),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = RosaAlarmes
        )
    ) {
        Column(
            modifier = Modifier.padding(
                horizontal = 14.dp,
                vertical = 8.dp
            )
        ) {

            // Horário e botão de ativação

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = alarme.horario,
                    fontSize = 34.sp,
                    fontWeight = FontWeight.Bold,
                    color = VermelhoAlarmes,
                    modifier = Modifier.weight(1f)
                )

                Switch(
                    checked = alarme.ativo,
                    onCheckedChange = onAtivar,
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = Color.White,
                        checkedTrackColor = VermelhoAlarmes,
                        uncheckedThumbColor = Color.White,
                        uncheckedTrackColor = Color(0xFFD8B7BD)
                    )
                )
            }

            // Nome do alarme

            Text(
                text = alarme.nome,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = TextoAlarmes
            )

            // Dias da semana e ícones

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = alarme.dias,
                    fontSize = 13.sp,
                    color = TextoAlarmes,
                    modifier = Modifier.weight(1f)
                )

                IconButton(
                    onClick = onEditar,
                    modifier = Modifier.size(48.dp)
                ) {
                    IconeLapis(
                        modifier = Modifier.size(24.dp)
                    )
                }

                IconButton(
                    onClick = onExcluir,
                    modifier = Modifier.size(48.dp)
                ) {
                    IconeLixeira(
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }
    }
}

// Ícone de lápis

@Composable
private fun IconeLapis(
    modifier: Modifier = Modifier
) {
    Canvas(
        modifier = modifier.semanticsEditar()
    ) {
        val w = size.width
        val h = size.height

        val contorno = Path().apply {
            moveTo(w * 0.15f, h * 0.65f)
            lineTo(w * 0.65f, h * 0.15f)
            lineTo(w * 0.85f, h * 0.35f)
            lineTo(w * 0.35f, h * 0.85f)
            lineTo(w * 0.10f, h * 0.90f)
            close()
        }

        drawPath(
            path = contorno,
            color = VermelhoAlarmes,
            style = Stroke(
                width = 1.8.dp.toPx(),
                cap = StrokeCap.Round,
                join = StrokeJoin.Round
            )
        )

        drawLine(
            color = VermelhoAlarmes,
            start = Offset(w * 0.52f, h * 0.28f),
            end = Offset(w * 0.72f, h * 0.48f),
            strokeWidth = 1.8.dp.toPx(),
            cap = StrokeCap.Round
        )
    }
}

// Ícone de lixeira

@Composable
private fun IconeLixeira(
    modifier: Modifier = Modifier
) {
    Canvas(
        modifier = modifier.semanticsExcluir()
    ) {
        val w = size.width
        val h = size.height
        val espessura = 1.8.dp.toPx()

        val corpo = Path().apply {
            moveTo(w * 0.23f, h * 0.30f)
            lineTo(w * 0.29f, h * 0.88f)
            lineTo(w * 0.71f, h * 0.88f)
            lineTo(w * 0.77f, h * 0.30f)
        }

        drawPath(
            path = corpo,
            color = VermelhoAlarmes,
            style = Stroke(
                width = espessura,
                cap = StrokeCap.Round,
                join = StrokeJoin.Round
            )
        )

        // Tampa

        drawLine(
            color = VermelhoAlarmes,
            start = Offset(w * 0.12f, h * 0.28f),
            end = Offset(w * 0.88f, h * 0.28f),
            strokeWidth = espessura,
            cap = StrokeCap.Round
        )

        // Alça

        val alca = Path().apply {
            moveTo(w * 0.38f, h * 0.28f)
            lineTo(w * 0.38f, h * 0.12f)
            lineTo(w * 0.62f, h * 0.12f)
            lineTo(w * 0.62f, h * 0.28f)
        }

        drawPath(
            path = alca,
            color = VermelhoAlarmes,
            style = Stroke(
                width = espessura,
                cap = StrokeCap.Round,
                join = StrokeJoin.Round
            )
        )

        // Linhas internas

        drawLine(
            color = VermelhoAlarmes,
            start = Offset(w * 0.41f, h * 0.44f),
            end = Offset(w * 0.43f, h * 0.73f),
            strokeWidth = espessura,
            cap = StrokeCap.Round
        )

        drawLine(
            color = VermelhoAlarmes,
            start = Offset(w * 0.59f, h * 0.44f),
            end = Offset(w * 0.57f, h * 0.73f),
            strokeWidth = espessura,
            cap = StrokeCap.Round
        )
    }
}

private fun Modifier.semanticsEditar(): Modifier =
    this.then(
        Modifier.semantics {
            contentDescription = "Editar alarme"
        }
    )

private fun Modifier.semanticsExcluir(): Modifier =
    this.then(
        Modifier.semantics {
            contentDescription = "Excluir alarme"
        }
    )

@Preview(showBackground = true)
@Composable
private fun AlarmesScreenPreview() {
    AntesDeIrTheme {
        AlarmesScreen()
    }
}
