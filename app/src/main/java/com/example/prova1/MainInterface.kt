package com.example.prova1

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.runtime.Composable
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DatePicker
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.TextField
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

// exemplo de passar um objeto global entre as minhas "Sessões"
//data class Usuario(
//    val nome: String,
//    val email: String,
//    val idade: String
//)
//
//object Sessao {
//    var usuarioAtual: Usuario? = null
//}

@Composable
fun MainInterface(navController: NavController) {
    var texto by remember { mutableStateOf("") }
    var estaMarcado by remember { mutableStateOf(false) }
    val datePickerState = rememberDatePickerState()
    val dataEmMili = datePickerState.selectedDateMillis

    val dataFormatada = if (dataEmMili != null) {
        val formatador = java.text.SimpleDateFormat("dd/MM/yyyy", java.util.Locale("pt", "BR"))
        formatador.format(java.util.Date(dataEmMili))
    } else {
        "Nenhuma data selecionada"
    }

//    val contexto = LocalContext.current
//    Toast.makeText(contexto, "Ação executada com sucesso!", Toast.LENGTH_SHORT).show()

    Column (
        modifier = Modifier
            .fillMaxSize() // Adicionado para garantir o comportamento correto do scroll na tela toda
            .background(Color(0xFFF9F9F9))
            .verticalScroll(rememberScrollState())
            .padding(32.dp)
    ) {
        // Image = ImageView
        Image(
            painter = painterResource(id = R.drawable.lena),
            contentDescription = "The hottest old woman",
            modifier = Modifier.size(100.dp)
        )

        // Text = TextView
        Text(
            text = "Bem vindo, João!",
            fontSize = 18.sp,
            color = Color.Blue,
            fontWeight = FontWeight.W300
        )

        Row ( modifier = Modifier.padding(vertical = 32.dp) ) {
            Text(text = "Insira um texto")

            // TextField
            TextField(
                value = texto,
                onValueChange = { novoTexto -> texto = novoTexto },
                modifier = Modifier.width(300.dp).height(50.dp) // Ajustado de 25 para 50 para não cortar o texto do Material 3
            )
        }

        // ProgressBar
        Row ( modifier = Modifier.padding(vertical = 32.dp) ) {
            LinearProgressIndicator(
                modifier = Modifier.width(250.dp).padding(horizontal = 16.dp),
                color = Color(0xFF00A8FF),
                trackColor = Color(0xFFE0E0E0)
            )

            CircularProgressIndicator(
                strokeWidth = 4.dp,
                color = Color(0xFF00A8FF)
            )
        }

        // Button
        Button( onClick = {
            navController.navigate("tela1") {
                popUpTo("tela-inicial") { inclusive = true }
            }
        }, modifier = Modifier.fillMaxWidth()) {
            Text("Clique aqui")
        }

        // IconButton = ImageButton
        IconButton(onClick = { /* ação */ }) {
            Image(
                painter = painterResource(id = R.drawable.ic_android_black_24dp),
                contentDescription = "Botão personalizado"
            )
        }

        // Checkbox
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(16.dp)
        ) {
            Checkbox(
                checked = estaMarcado,
                onCheckedChange = { novoEstado -> estaMarcado = novoEstado }
            )

            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "Aceito os termos e condições")
        }

        // Exemplo de Button usando a condição do CheckBox
        Button(
            onClick = { /* Avançar */ },
            enabled = estaMarcado
        ) {
            Text("Avançar")
        }

        Spacer(modifier = Modifier.height(24.dp))

        DatePicker(state = datePickerState)

        Text(
            text = "Data Escolhida: $dataFormatada",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Exemplo de salvar um objeto
//        Button(onClick = {
//            val dadosCriados = Usuario(nome = "João", email = "joao@email.com", idade = "23")
//
//            Sessao.usuarioAtual = dadosCriados
//
//            navController.navigate("tela que recebe os dados")
//        }) {
//            Text("Salvar e Ir para Nova Tela")
//        }

        // Exemplo de tela que lê objeto
//        @Composable
//        fun TelaPerfil(navController: NavController) {
//            // Puxa o objeto inteiro de forma direta
//            val usuario = Sessao.usuarioAtual
//
//            Column(modifier = Modifier.fillMaxSize().padding(32.dp)) {
//                if (usuario != null) {
//                    Text("Nome: ${usuario.nome}")
//                    Text("E-mail: ${usuario.email}")
//                    Text("Idade: ${usuario.idade}")
//                } else {
//                    Text("Nenhum usuário encontrado.")
//                }
//            }
//        }
    }
}