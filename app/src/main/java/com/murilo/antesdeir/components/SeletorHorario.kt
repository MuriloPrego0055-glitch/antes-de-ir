package com.murilo.antesdeir.components



import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.murilo.antesdeir.ui.theme.AntesDeIrTheme
import kotlinx.coroutines.launch

private val Vermelho = Color(0xFFC81035)
private val Rosa = Color(0xFFFFD8DE)
private val RosaSelecao = Color(0xFFFFBFCB)
private val Texto = Color(0xFF90102C)

@Composable
fun SeletorHorario(
    hora: Int,
    minuto: Int,
    onHoraChange: (Int) -> Unit,
    onMinutoChange: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(
                Rosa,
                RoundedCornerShape(22.dp)
            )
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        RoletaNumerica(
            quantidade = 24,
            valorInicial = hora,
            titulo = "Horas",
            onValorChange = onHoraChange,
            modifier = Modifier.weight(1f)
        )

        Text(
            text = ":",
            color = Vermelho,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.offset(y = (-12).dp)
        )

        RoletaNumerica(
            quantidade = 60,
            valorInicial = minuto,
            titulo = "Minutos",
            onValorChange = onMinutoChange,
            modifier = Modifier.weight(1f)
        )
    }
}

@OptIn(androidx.compose.foundation.ExperimentalFoundationApi::class)
@Composable
private fun RoletaNumerica(
    quantidade: Int,
    valorInicial: Int,
    titulo: String,
    onValorChange: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val totalItens = quantidade * 10000

    val indiceInicial = remember {
        quantidade * 5000 + valorInicial - 1
    }

    val estado = rememberLazyListState(
        initialFirstVisibleItemIndex = indiceInicial
    )

    val scope = rememberCoroutineScope()

    val comportamento = rememberSnapFlingBehavior(
        lazyListState = estado
    )

    val indiceSelecionado by remember {
        derivedStateOf {
            val layout = estado.layoutInfo

            val centro = (
                    layout.viewportStartOffset +
                            layout.viewportEndOffset
                    ) / 2

            layout.visibleItemsInfo.minByOrNull {
                kotlin.math.abs(
                    it.offset + it.size / 2 - centro
                )
            }?.index ?: (indiceInicial + 1)
        }
    }

    val callbackAtual by rememberUpdatedState(
        onValorChange
    )

    LaunchedEffect(indiceSelecionado) {
        callbackAtual(
            indiceSelecionado % quantidade
        )
    }

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // Seta superior

        IconButton(
            onClick = {
                scope.launch {
                    estado.animateScrollToItem(
                        (indiceSelecionado - 2)
                            .coerceAtLeast(0)
                    )
                }
            }
        ) {
            IconeSeta(subir = true)
        }

        // Roleta de números

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(144.dp),
            contentAlignment = Alignment.Center
        ) {

            // Fundo do número selecionado

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .background(
                        RosaSelecao,
                        RoundedCornerShape(14.dp)
                    )
            )

            LazyColumn(
                state = estado,
                flingBehavior = comportamento,
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment =
                    Alignment.CenterHorizontally
            ) {
                items(totalItens) { indice ->

                    val selecionado =
                        indice == indiceSelecionado

                    val numero = indice % quantidade

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = numero.toString()
                                .padStart(2, '0'),

                            color = if (selecionado) {
                                Vermelho
                            } else {
                                Texto.copy(alpha = 0.45f)
                            },

                            fontSize = if (selecionado) {
                                32.sp
                            } else {
                                24.sp
                            },

                            fontWeight = if (selecionado) {
                                FontWeight.Bold
                            } else {
                                FontWeight.Normal
                            }
                        )
                    }
                }
            }
        }

        // Seta inferior

        IconButton(
            onClick = {
                scope.launch {
                    estado.animateScrollToItem(
                        indiceSelecionado.coerceAtMost(
                            totalItens - 3
                        )
                    )
                }
            }
        ) {
            IconeSeta(subir = false)
        }

        Text(
            text = titulo,
            fontSize = 16.sp,
            color = Texto,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
private fun IconeSeta(
    subir: Boolean
) {
    Canvas(
        modifier = Modifier.size(24.dp)
    ) {
        val w = size.width
        val h = size.height

        val esquerda = Offset(
            w * 0.20f,
            h * if (subir) 0.65f else 0.35f
        )

        val centro = Offset(
            w * 0.50f,
            h * if (subir) 0.35f else 0.65f
        )

        val direita = Offset(
            w * 0.80f,
            h * if (subir) 0.65f else 0.35f
        )

        drawLine(
            color = Vermelho,
            start = esquerda,
            end = centro,
            strokeWidth = 2.dp.toPx(),
            cap = StrokeCap.Round
        )

        drawLine(
            color = Vermelho,
            start = centro,
            end = direita,
            strokeWidth = 2.dp.toPx(),
            cap = StrokeCap.Round
        )
    }
}

@Preview(
    showBackground = true,
    widthDp = 360,
    heightDp = 340
)
@Composable
private fun SeletorHorarioPreview() {
    AntesDeIrTheme {

        var hora by remember {
            mutableIntStateOf(6)
        }

        var minuto by remember {
            mutableIntStateOf(30)
        }

        Column(
            modifier = Modifier
                .background(Color(0xFFFFF8F1))
                .padding(20.dp)
        ) {
            SeletorHorario(
                hora = hora,
                minuto = minuto,
                onHoraChange = { hora = it },
                onMinutoChange = { minuto = it }
            )
        }
    }
}
