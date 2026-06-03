package com.example.prova1

//import androidx.compose.foundation.layout.*
//import androidx.compose.foundation.text.KeyboardOptions
//import androidx.compose.material3.*
//import androidx.compose.runtime.*
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.text.input.KeyboardType
//import androidx.compose.ui.unit.dp
//import androidx.navigation.NavController
//
//@Composable
//fun Tela2(navController: NavController) {
//    var num1 by remember { mutableStateOf("") }
//    var num2 by remember { mutableStateOf("") }
//    var resultadoSoma by remember { mutableStateOf("Resultado: -") }
//
//    Column(modifier = Modifier.fillMaxSize().padding(32.dp)) {
//        Text("Calculadora", style = MaterialTheme.typography.headlineMedium)
//        Spacer(modifier = Modifier.height(16.dp))
//
//        TextField(
//            value = num1,
//            onValueChange = { num1 = it },
//            label = { Text("Número 1") },
//            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
//        )
//        Spacer(modifier = Modifier.height(8.dp))
//        TextField(
//            value = num2,
//            onValueChange = { num2 = it },
//            label = { Text("Número 2") },
//            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
//        )
//        Spacer(modifier = Modifier.height(16.dp))
//
//        Button(
//            onClick = {
//                val n1 = num1.toDoubleOrNull() ?: 0.0
//                val n2 = num2.toDoubleOrNull() ?: 0.0
//                resultadoSoma = "Resultado: ${n1 + n2}"
//            },
//            modifier = Modifier.fillMaxWidth()
//        ) {
//            Text("Somar")
//        }
//
//        Spacer(modifier = Modifier.height(16.dp))
//        Text(text = resultadoSoma)
//
//        Spacer(modifier = Modifier.height(32.dp))
//        Button(onClick = { navController.popBackStack() }) {
//            Text("Voltar")
//        }
//    }
//}