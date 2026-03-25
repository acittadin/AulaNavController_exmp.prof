package com.example.aulanavcontroller

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val navController = rememberNavController()

            NavHost(
                navController = navController,
                startDestination = "/tela01"
            ){
                composable ("/tela01") { Tela(
                    nomeDaTela = "Tela 01",
                    clickAnterior = { navController.navigate("/tela03") },
                    clickProximo = { navController.navigate("/tela02") }
                )}
                composable ("/tela02") { Tela(
                    nomeDaTela = "Tela 02",
                    clickAnterior = { navController.navigate("/tela01") },
                    clickProximo = { navController.navigate("/tela03") }
                )}
                composable ("/tela03") { Tela(
                    nomeDaTela = "Tela 03",
                    clickAnterior = { navController.navigate("/tela02") },
                    clickProximo = { navController.navigate("/tela01") }
                )}
            }
        }
    }
}

@Composable
fun Tela(nomeDaTela: String,
         clickAnterior: () -> Unit,
         clickProximo: () -> Unit
){
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text(text = nomeDaTela, fontSize = 30.sp)
        Button(onClick = clickAnterior) { Text(text = "Anterior") }
        Button(onClick = clickProximo) { Text(text = "Próximo") }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewTela() {
    Tela(
        nomeDaTela = "Tela Preview",
        clickAnterior = {},
        clickProximo = {}
    )
}
