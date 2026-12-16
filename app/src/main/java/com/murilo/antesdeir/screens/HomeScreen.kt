
package com.murilo.antesdeir.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.murilo.antesdeir.ui.theme.*
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

// CORES DA IDENTIDADE VISUAL

private val Vermelho = Color(0xFFC91836)
private val VermelhoVivo = Color(0xFFE63946)
private val VermelhoEscuro = Color(0xFF850B20)
private val RosaClaro = Color(0xFFFFD6DC)
private val RosaSuave = Color(0xFFFFE5E5)
private val Creme = Color(0xFFFFF8F2)


// TELA INICIAL

@Composable
fun HomeScreen(
    onAlarmes: () -> Unit = {},
    onChecklist: () -> Unit = {},
    onAgenda: () -> Unit = {},
    onRotina: () -> Unit = {}
) {

    var agora by remember {
        mutableStateOf(Date())
    }

    LaunchedEffect(Unit) {
        while (true) {
            agora = Date()
            delay(1000)
        }
    }

    val horario = SimpleDateFormat(
        "HH:mm",
        Locale.forLanguageTag("pt-BR")
    ).format(agora)

    val data = SimpleDateFormat(
        "EEEE, dd 'de' MMMM",
        Locale.forLanguageTag("pt-BR")
    ).format(agora)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Creme)
    ) {

        // Ondas decorativas do fundo

        FundoDecorativo()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding()
                .padding(horizontal = 20.dp)
        ) {

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Spacer(Modifier.height(24.dp))

                // LOGOTIPO

                Cabecalho()

                Spacer(Modifier.height(20.dp))

                // MENSAGEM DE BOAS-VINDAS

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.fillMaxWidth()
                ) {

                    IconeDesenhado(
                        tipo = "estrela",
                        modifier = Modifier.size(30.dp)
                    )

                    Text(
                        text = "Vamos organizar\nsua rotina, princesa?",
                        fontFamily = Fredoka,
                        fontWeight = FontWeight.Medium,
                        fontSize = 23.sp,
                        lineHeight = 29.sp,
                        color = VermelhoEscuro,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.weight(1f)
                    )

                    RaiosDecorativos(
                        modifier = Modifier.size(28.dp)
                    )
                }

                Spacer(Modifier.height(24.dp))

                // RELÓGIO

                CartaoRelogio(
                    horario = horario,
                    data = data
                )

                Spacer(Modifier.height(14.dp))

                // ATALHO ALARMES

                CartaoAtalho(
                    titulo = "Alarmes",
                    descricao = "Defina seus horários.",
                    icone = "alarme",
                    onClick = onAlarmes
                )

                Spacer(Modifier.height(10.dp))

                // ATALHO CHECKLIST

                CartaoAtalho(
                    titulo = "Checklist",
                    descricao = "Organize o que levar.",
                    icone = "checklist",
                    onClick = onChecklist
                )

                Spacer(Modifier.height(12.dp))

                // AGENDA E ROTINA

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {

                    CartaoPequeno(
                        titulo = "Minha agenda",
                        descricao = "Compromissos\ne lembretes.",
                        icone = "agenda",
                        modifier = Modifier.weight(1f),
                        onClick = onAgenda
                    )

                    CartaoPequeno(
                        titulo = "Minha rotina",
                        descricao = "Crie e salve\nsua rotina.",
                        icone = "mochila",
                        modifier = Modifier.weight(1f),
                        onClick = onRotina
                    )
                }

                Spacer(Modifier.height(18.dp))

                CoracaoAnimado()

                Spacer(Modifier.height(16.dp))
            }

            // NAVEGAÇÃO INFERIOR

            BarraNavegacao(
                onAlarmes = onAlarmes,
                onChecklist = onChecklist,
                onAgenda = onAgenda
            )

            Spacer(Modifier.height(12.dp))
        }
    }
}


// FUNDO COM ONDAS

@Composable
private fun FundoDecorativo() {

    Canvas(
        modifier = Modifier.fillMaxSize()
    ) {

        val w = size.width
        val h = size.height

        val ondaSuperior = Path().apply {

            moveTo(0f, 0f)

            lineTo(w * 0.35f, 0f)

            cubicTo(
                w * 0.28f, h * 0.09f,
                w * 0.17f, h * 0.015f,
                w * 0.11f, h * 0.065f
            )

            cubicTo(
                w * 0.07f, h * 0.10f,
                w * 0.03f, h * 0.10f,
                0f, h * 0.10f
            )

            close()
        }

        drawPath(
            path = ondaSuperior,
            color = Vermelho
        )

        val ondaInferior = Path().apply {

            moveTo(w, h)

            lineTo(w * 0.35f, h)

            cubicTo(
                w * 0.48f, h * 0.91f,
                w * 0.62f, h * 0.87f,
                w * 0.74f, h * 0.90f
            )

            cubicTo(
                w * 0.86f, h * 0.93f,
                w * 0.90f, h * 0.80f,
                w, h * 0.83f
            )

            close()
        }

        drawPath(
            path = ondaInferior,
            color = VermelhoVivo
        )
    }
}


// CABEÇALHO E LOGOTIPO

@Composable
private fun Cabecalho() {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {

            RaiosDecorativos(
                modifier = Modifier
                    .size(25.dp)
                    .graphicsLayer(rotationZ = 180f)
            )

            Text(
                text = "Antes de Ir",
                fontFamily = Fredoka,
                fontWeight = FontWeight.SemiBold,
                fontSize = 38.sp,
                color = Vermelho,
                modifier = Modifier.graphicsLayer(
                    rotationZ = -4f
                )
            )

            Spacer(Modifier.width(6.dp))

            IconeDesenhado(
                tipo = "coracao",
                modifier = Modifier
                    .size(33.dp)
                    .graphicsLayer(rotationZ = 12f)
            )
        }

        Canvas(
            modifier = Modifier
                .width(155.dp)
                .height(16.dp)
        ) {

            val linha = Path().apply {

                moveTo(0f, size.height * 0.6f)

                quadraticTo(
                    size.width * 0.5f,
                    -size.height * 0.2f,
                    size.width,
                    size.height * 0.4f
                )
            }

            drawPath(
                path = linha,
                color = Vermelho,
                style = Stroke(
                    width = 4.dp.toPx(),
                    cap = StrokeCap.Round
                )
            )

            drawLine(
                color = Vermelho,
                start = Offset(
                    size.width * 0.30f,
                    size.height * 0.95f
                ),
                end = Offset(
                    size.width * 0.72f,
                    size.height * 0.80f
                ),
                strokeWidth = 3.dp.toPx(),
                cap = StrokeCap.Round
            )
        }
    }
}


// CARTÃO DO RELÓGIO

@Composable
private fun CartaoRelogio(
    horario: String,
    data: String
) {

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(30.dp),
        color = RosaClaro,
        border = androidx.compose.foundation.BorderStroke(
            1.5.dp,
            Color(0xFFFFBFC8)
        )
    ) {

        Column(
            modifier = Modifier.padding(
                horizontal = 12.dp,
                vertical = 16.dp
            ),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {

                IconeDesenhado(
                    tipo = "agenda",
                    modifier = Modifier.size(22.dp)
                )

                Spacer(Modifier.width(8.dp))

                Text(
                    text = data,
                    fontFamily = Nunito,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 15.sp,
                    color = VermelhoEscuro
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {

                RaiosDecorativos(
                    modifier = Modifier
                        .size(28.dp)
                        .graphicsLayer(rotationZ = 180f)
                )

                Text(
                    text = horario,
                    fontFamily = Fredoka,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 76.sp,
                    color = Vermelho,
                    modifier = Modifier.padding(
                        horizontal = 8.dp
                    )
                )

                RaiosDecorativos(
                    modifier = Modifier.size(28.dp)
                )
            }
        }
    }
}


// CARTÕES GRANDES

@Composable
private fun CartaoAtalho(
    titulo: String,
    descricao: String,
    icone: String,
    onClick: () -> Unit
) {

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(24.dp),
        color = RosaClaro,
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            Color(0xFFFFBFC8)
        )
    ) {

        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            IconeDesenhado(
                tipo = icone,
                modifier = Modifier.size(42.dp)
            )

            Spacer(Modifier.width(16.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = titulo,
                    fontFamily = Fredoka,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 24.sp,
                    color = Vermelho
                )

                Text(
                    text = descricao,
                    fontFamily = Nunito,
                    fontSize = 15.sp,
                    color = VermelhoEscuro
                )
            }

            IconeDesenhado(
                tipo = "seta",
                modifier = Modifier.size(22.dp)
            )
        }
    }
}


// CARTÕES PEQUENOS

@Composable
private fun CartaoPequeno(
    titulo: String,
    descricao: String,
    icone: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {

    Surface(
        modifier = modifier
            .heightIn(min = 110.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(22.dp),
        color = RosaSuave,
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            Color(0xFFFFBFC8)
        )
    ) {

        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            IconeDesenhado(
                tipo = icone,
                modifier = Modifier.size(32.dp)
            )

            Spacer(Modifier.width(8.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = titulo,
                    fontFamily = Fredoka,
                    fontWeight = FontWeight.Medium,
                    fontSize = 17.sp,
                    color = Vermelho
                )

                Spacer(Modifier.height(4.dp))

                Text(
                    text = descricao,
                    fontFamily = Nunito,
                    fontSize = 12.sp,
                    lineHeight = 16.sp,
                    color = VermelhoEscuro
                )
            }
        }
    }
}


// BARRA DE NAVEGAÇÃO

@Composable
private fun BarraNavegacao(
    onAlarmes: () -> Unit,
    onChecklist: () -> Unit,
    onAgenda: () -> Unit
) {

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(32.dp),
        color = Creme,
        shadowElevation = 4.dp,
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            RosaClaro
        )
    ) {

        Row(
            modifier = Modifier.padding(7.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {

            ItemNavegacao(
                titulo = "Início",
                icone = "casa",
                selecionado = true,
                modifier = Modifier.weight(1f),
                onClick = {}
            )

            ItemNavegacao(
                titulo = "Alarmes",
                icone = "alarme",
                modifier = Modifier.weight(1f),
                onClick = onAlarmes
            )

            ItemNavegacao(
                titulo = "Checklist",
                icone = "checklist",
                modifier = Modifier.weight(1f),
                onClick = onChecklist
            )

            ItemNavegacao(
                titulo = "Agenda",
                icone = "agenda",
                modifier = Modifier.weight(1f),
                onClick = onAgenda
            )
        }
    }
}


@Composable
private fun ItemNavegacao(
    titulo: String,
    icone: String,
    modifier: Modifier = Modifier,
    selecionado: Boolean = false,
    onClick: () -> Unit
) {

    Column(
        modifier = modifier
            .background(
                color = if (selecionado)
                    RosaClaro
                else
                    Color.Transparent,
                shape = RoundedCornerShape(24.dp)
            )
            .clickable(onClick = onClick)
            .padding(vertical = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        IconeDesenhado(
            tipo = icone,
            modifier = Modifier.size(26.dp)
        )

        Spacer(Modifier.height(4.dp))

        Text(
            text = titulo,
            fontFamily = Fredoka,
            fontWeight = FontWeight.Medium,
            fontSize = 12.sp,
            color = Vermelho
        )
    }
}


// CORAÇÃO COM ANIMAÇÃO

@Composable
private fun CoracaoAnimado() {

    val transicao = rememberInfiniteTransition(
        label = "Coracao"
    )

    val escala by transicao.animateFloat(
        initialValue = 1f,
        targetValue = 1.16f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 650,
                easing = FastOutSlowInEasing
            ),
            repeatMode = RepeatMode.Reverse
        ),
        label = "Batimento"
    )

    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {

        RaiosDecorativos(
            modifier = Modifier
                .size(24.dp)
                .graphicsLayer(rotationZ = 180f)
        )

        IconeDesenhado(
            tipo = "coracao",
            modifier = Modifier
                .size(42.dp)
                .graphicsLayer {
                    scaleX = escala
                    scaleY = escala
                }
        )

        RaiosDecorativos(
            modifier = Modifier.size(24.dp)
        )
    }
}


// RAIOS DECORATIVOS

@Composable
private fun RaiosDecorativos(
    modifier: Modifier = Modifier
) {

    Canvas(modifier = modifier) {

        val w = size.width
        val h = size.height

        drawLine(
            color = Vermelho,
            start = Offset(w * 0.25f, h * 0.30f),
            end = Offset(w * 0.60f, h * 0.05f),
            strokeWidth = 3.dp.toPx(),
            cap = StrokeCap.Round
        )

        drawLine(
            color = Vermelho,
            start = Offset(w * 0.40f, h * 0.50f),
            end = Offset(w * 0.90f, h * 0.45f),
            strokeWidth = 3.dp.toPx(),
            cap = StrokeCap.Round
        )

        drawLine(
            color = Vermelho,
            start = Offset(w * 0.25f, h * 0.70f),
            end = Offset(w * 0.65f, h * 0.95f),
            strokeWidth = 3.dp.toPx(),
            cap = StrokeCap.Round
        )
    }
}


// ÍCONES VETORIAIS DESENHADOS COM CANVAS

@Composable
private fun IconeDesenhado(
    tipo: String,
    modifier: Modifier = Modifier
) {

    Canvas(modifier = modifier) {

        val w = size.width
        val h = size.height
        val traco = w * 0.075f

        fun ponto(x: Float, y: Float): Offset {
            return Offset(w * x, h * y)
        }

        fun linha(
            x1: Float,
            y1: Float,
            x2: Float,
            y2: Float
        ) {

            drawLine(
                color = Vermelho,
                start = ponto(x1, y1),
                end = ponto(x2, y2),
                strokeWidth = traco,
                cap = StrokeCap.Round
            )
        }

        fun retangulo(
            x: Float,
            y: Float,
            largura: Float,
            altura: Float
        ) {

            drawRoundRect(
                color = Vermelho,
                topLeft = ponto(x, y),
                size = Size(
                    w * largura,
                    h * altura
                ),
                cornerRadius =
                    androidx.compose.ui.geometry.CornerRadius(
                        w * 0.10f
                    ),
                style = Stroke(traco)
            )
        }

        when (tipo) {

            "coracao" -> {

                val coracao = Path().apply {

                    moveTo(w * 0.5f, h * 0.88f)

                    cubicTo(
                        w * 0.1f, h * 0.60f,
                        -w * 0.02f, h * 0.25f,
                        w * 0.22f, h * 0.15f
                    )

                    cubicTo(
                        w * 0.35f, h * 0.08f,
                        w * 0.46f, h * 0.17f,
                        w * 0.5f, h * 0.30f
                    )

                    cubicTo(
                        w * 0.62f, h * 0.02f,
                        w * 0.95f, h * 0.08f,
                        w * 0.92f, h * 0.36f
                    )

                    cubicTo(
                        w * 0.90f, h * 0.56f,
                        w * 0.67f, h * 0.76f,
                        w * 0.5f, h * 0.88f
                    )

                    close()
                }

                drawPath(
                    path = coracao,
                    color = Vermelho,
                    style = Stroke(
                        width = traco,
                        cap = StrokeCap.Round
                    )
                )
            }

            "alarme" -> {

                drawCircle(
                    color = Vermelho,
                    radius = w * 0.34f,
                    center = ponto(0.5f, 0.55f),
                    style = Stroke(traco)
                )

                linha(0.5f, 0.32f, 0.5f, 0.55f)
                linha(0.5f, 0.55f, 0.68f, 0.66f)

                linha(0.25f, 0.82f, 0.15f, 0.94f)
                linha(0.75f, 0.82f, 0.85f, 0.94f)

                drawArc(
                    color = Vermelho,
                    startAngle = 180f,
                    sweepAngle = 105f,
                    useCenter = false,
                    topLeft = ponto(0.04f, 0.02f),
                    size = Size(w * 0.35f, h * 0.35f),
                    style = Stroke(traco, cap = StrokeCap.Round)
                )

                drawArc(
                    color = Vermelho,
                    startAngle = 255f,
                    sweepAngle = 105f,
                    useCenter = false,
                    topLeft = ponto(0.61f, 0.02f),
                    size = Size(w * 0.35f, h * 0.35f),
                    style = Stroke(traco, cap = StrokeCap.Round)
                )
            }

            "checklist" -> {

                retangulo(0.08f, 0.08f, 0.84f, 0.84f)

                for (y in listOf(0.35f, 0.65f)) {

                    linha(0.22f, y, 0.29f, y + 0.06f)
                    linha(0.29f, y + 0.06f, 0.39f, y - 0.06f)
                    linha(0.53f, y, 0.77f, y)
                }
            }

            "agenda" -> {

                retangulo(0.08f, 0.18f, 0.84f, 0.73f)

                linha(0.30f, 0.06f, 0.30f, 0.29f)
                linha(0.70f, 0.06f, 0.70f, 0.29f)
                linha(0.10f, 0.40f, 0.90f, 0.40f)

                for (x in listOf(0.30f, 0.50f, 0.70f)) {

                    drawCircle(
                        color = Vermelho,
                        radius = w * 0.035f,
                        center = ponto(x, 0.60f)
                    )
                }
            }

            "mochila" -> {

                retangulo(0.18f, 0.20f, 0.64f, 0.73f)
                retangulo(0.30f, 0.55f, 0.40f, 0.25f)

                drawArc(
                    color = Vermelho,
                    startAngle = 180f,
                    sweepAngle = 180f,
                    useCenter = false,
                    topLeft = ponto(0.35f, 0.02f),
                    size = Size(w * 0.30f, h * 0.35f),
                    style = Stroke(traco)
                )

                linha(0.18f, 0.40f, 0.82f, 0.40f)
            }

            "casa" -> {

                val casa = Path().apply {

                    moveTo(w * 0.10f, h * 0.43f)
                    lineTo(w * 0.50f, h * 0.08f)
                    lineTo(w * 0.90f, h * 0.43f)
                    lineTo(w * 0.82f, h * 0.43f)
                    lineTo(w * 0.82f, h * 0.92f)
                    lineTo(w * 0.60f, h * 0.92f)
                    lineTo(w * 0.60f, h * 0.60f)
                    lineTo(w * 0.40f, h * 0.60f)
                    lineTo(w * 0.40f, h * 0.92f)
                    lineTo(w * 0.18f, h * 0.92f)
                    lineTo(w * 0.18f, h * 0.43f)

                    close()
                }

                drawPath(
                    path = casa,
                    color = Vermelho
                )
            }

            "seta" -> {

                linha(0.32f, 0.18f, 0.65f, 0.50f)
                linha(0.65f, 0.50f, 0.32f, 0.82f)
            }

            "estrela" -> {

                val estrela = Path()

                for (i in 0 until 10) {

                    val angulo =
                        Math.PI * i / 5 - Math.PI / 2

                    val raio = if (i % 2 == 0)
                        w * 0.45f
                    else
                        w * 0.23f

                    val x = w / 2 +
                            raio * kotlin.math.cos(angulo).toFloat()

                    val y = h / 2 +
                            raio * kotlin.math.sin(angulo).toFloat()

                    if (i == 0) {
                        estrela.moveTo(x, y)
                    } else {
                        estrela.lineTo(x, y)
                    }
                }

                estrela.close()

                rotate(-12f) {

                    drawPath(
                        path = estrela,
                        color = Vermelho,
                        style = Stroke(
                            width = traco,
                            cap = StrokeCap.Round,
                            join = androidx.compose.ui.graphics.StrokeJoin.Round
                        )
                    )
                }
            }
        }
    }
}


// PRÉ-VISUALIZAÇÃO

@Preview(
    showBackground = true,
    showSystemUi = true,
    widthDp = 393,
    heightDp = 852
)
@Composable
fun HomeScreenPreview() {

    AntesDeIrTheme {
        HomeScreen()
    }
}
