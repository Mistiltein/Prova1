package com.example.prova1

//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.height
//import androidx.compose.foundation.layout.padding
//import androidx.compose.material3.Button
//import androidx.compose.material3.Text
//import androidx.compose.material3.TextField
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.remember
//import androidx.compose.runtime.setValue
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import androidx.navigation.NavController
//
//@Composable
//fun Tela1(navController: NavController) {
//    var usuario by remember { mutableStateOf("") }
//    var senha by remember { mutableStateOf("") }
//
//    Column(modifier = Modifier.fillMaxSize().padding(32.dp)) {
//        Text("Login", fontSize = 24.sp)
//
//        TextField(value = usuario, onValueChange = { usuario = it }, label = { Text("Usuário") })
//        Spacer(modifier = Modifier.height(8.dp))
//        TextField(value = senha, onValueChange = { senha = it }, label = { Text("Senha") })
//        Spacer(modifier = Modifier.height(16.dp))
//
//        Button(
//            onClick = {
//                if (usuario == "admin" && senha == "1234") {
//                    // Navega para a tela2 destruindo a tela1 da pilha
//                    navController.navigate("tela2") {
//                        popUpTo("tela1") { inclusive = true }
//                    }
//                }
//            },
//            modifier = Modifier.fillMaxWidth()
//        ) {
//            Text("Entrar")
//        }
//    }
//}