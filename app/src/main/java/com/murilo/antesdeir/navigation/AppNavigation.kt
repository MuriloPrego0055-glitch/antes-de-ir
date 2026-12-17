package com.murilo.antesdeir.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.murilo.antesdeir.screens.HomeScreen
import com.murilo.antesdeir.screens.AlarmesScreen
import com.murilo.antesdeir.screens.NovoAlarmeScreen

object Rotas {
    const val INICIO = "inicio"
    const val ALARMES = "alarmes"
    const val NOVO_ALARME = "novo_alarme"
    const val CHECKLIST = "checklist"
    const val AGENDA = "agenda"
    const val ROTINA = "rotina"
}

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Rotas.INICIO
    ) {

        composable(Rotas.INICIO) {
            HomeScreen(
                onAlarmes = {
                    navController.navigate(Rotas.ALARMES)
                },
                onChecklist = {
                    navController.navigate(Rotas.CHECKLIST)
                },
                onAgenda = {
                    navController.navigate(Rotas.AGENDA)
                },
                onRotina = {
                    navController.navigate(Rotas.ROTINA)
                }
            )
        }

        composable(Rotas.ALARMES) {
            AlarmesScreen(
                onVoltar = {
                    navController.popBackStack()
                },
                onNovoAlarme = {
                    navController.navigate(Rotas.NOVO_ALARME)
                }
            )
        }

        composable(Rotas.NOVO_ALARME) {
            NovoAlarmeScreen()
        }

        composable(Rotas.CHECKLIST) {
            TelaTemporaria("Checklist") {
                navController.popBackStack()
            }
        }

        composable(Rotas.AGENDA) {
            TelaTemporaria("Minha agenda") {
                navController.popBackStack()
            }
        }

        composable(Rotas.ROTINA) {
            TelaTemporaria("Minha rotina") {
                navController.popBackStack()
            }
        }
    }
}

@Composable
private fun TelaTemporaria(
    titulo: String,
    onVoltar: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = titulo,
                style = MaterialTheme.typography.headlineLarge
            )

            Spacer(Modifier.height(24.dp))

            Text("Tela em desenvolvimento")

            Spacer(Modifier.height(24.dp))

            Button(onClick = onVoltar) {
                Text("Voltar ao início")
            }
        }
    }
}
