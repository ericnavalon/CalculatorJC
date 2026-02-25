package com.example.calculatorjc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CalculatorScreen()
        }
    }
}

@Composable
fun CalculatorScreen() {
    var textDisplay by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Bottom // Els botons estan a la part inferior
    ) {
        // PANTALLA DE RESULTATS
        Text(
            text = textDisplay.ifEmpty { "0" }, // Si està buit, mostro un 0
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 32.dp),
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.End // El text alineat a la dreta
        )

        // FILA 1
        Row(modifier = Modifier.fillMaxWidth()) {
            CalculatorButton("7", Modifier.weight(1f)) { textDisplay += "7" }
            CalculatorButton("8", Modifier.weight(1f)) { textDisplay += "8" }
            CalculatorButton("9", Modifier.weight(1f)) { textDisplay += "9" }
            CalculatorButton("/", Modifier.weight(1f)) { textDisplay += "/" }
        }

        // FILA 2
        Row(modifier = Modifier.fillMaxWidth()) {
            CalculatorButton("4", Modifier.weight(1f)) { textDisplay += "4" }
            CalculatorButton("5", Modifier.weight(1f)) { textDisplay += "5" }
            CalculatorButton("6", Modifier.weight(1f)) { textDisplay += "6" }
            CalculatorButton("*", Modifier.weight(1f)) { textDisplay += "*" }
        }

        // FILA 3
        Row(modifier = Modifier.fillMaxWidth()) {
            CalculatorButton("1", Modifier.weight(1f)) { textDisplay += "1" }
            CalculatorButton("2", Modifier.weight(1f)) { textDisplay += "2" }
            CalculatorButton("3", Modifier.weight(1f)) { textDisplay += "3" }
            CalculatorButton("-", Modifier.weight(1f)) { textDisplay += "-" }
        }

        // FILA 4
        Row(modifier = Modifier.fillMaxWidth()) {
            CalculatorButton("C", Modifier.weight(1f)) { textDisplay = "" } // Esborrar tot
            CalculatorButton("0", Modifier.weight(1f)) { textDisplay += "0" }
            CalculatorButton("=", Modifier.weight(1f)) { textDisplay = calculateResult(textDisplay) }
            CalculatorButton("+", Modifier.weight(1f)) { textDisplay += "+" }
        }
    }
}

// Component pels botons
@Composable
fun CalculatorButton(symbol: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = modifier
            .padding(4.dp)
            .aspectRatio(1f)
    ) {
        Text(text = symbol, fontSize = 24.sp)
    }
}

// Calcular resultat
fun calculateResult(expression: String): String {
    return try {
        when {
            expression.contains("+") -> {
                val parts = expression.split("+")
                (parts[0].toDouble() + parts[1].toDouble()).toString()
            }
            expression.contains("-") -> {
                val parts = expression.split("-")
                (parts[0].toDouble() - parts[1].toDouble()).toString()
            }
            expression.contains("*") -> {
                val parts = expression.split("*")
                (parts[0].toDouble() * parts[1].toDouble()).toString()
            }
            expression.contains("/") -> {
                val parts = expression.split("/")
                if (parts[1].toDouble() == 0.0) "Error" else (parts[0].toDouble() / parts[1].toDouble()).toString()
            }
            else -> expression
        }
    } catch (e: Exception) { // Controlo posibles erros com la divisio entre 0
        "Error"
    }
}