package com.example.vjezba

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CalculatorScreen(
    stanje: CalculatorUiState,
    onBroj1Change: (String) -> Unit,
    onBroj2Change: (String) -> Unit,
    onZbrojClick: () -> Unit,
    onNavigateToExercise:() -> Unit,
    modifier: Modifier = Modifier
) {
    val prvibroj = remember { mutableStateOf(value = "") }
    val drugibroj = remember { mutableStateOf(value = "") }
    var rezultat = remember { mutableStateOf(value = "") }

    Column() {

        Text(
            text = "Calculator!",
            modifier = modifier.padding(24.dp)
        )

        OutlinedTextField(
            value = prvibroj.value,
            label = { Text(text = "Unesi neki broj:") },
            onValueChange = {
                prvibroj.value = it
            },
        )
        OutlinedTextField(
            value = drugibroj.value,
            label = { Text(text = "Unesi neki broj:") },
            onValueChange = {
                drugibroj.value = it
            },
        )
        Text(
            text = rezultat.value,
            modifier = modifier.padding(24.dp)
        )

        Button(
            onClick = {
                val a = prvibroj.value.toDoubleOrNull()
                val b = prvibroj.value.toDoubleOrNull()
                if (a != null && b != null) {
                    val zbroj = a + b
                    rezultat.value = zbroj.toString()
                } else {
                    rezultat.value = "Greska"
                }
            },
            modifier = modifier.padding(24.dp)
        ) {
            Text("Zbroj")

        }
        Button(
            onClick = onNavigateToExercise,
            modifier = modifier.padding(24.dp)
        ){
            Text("Idi na exercise screen")
        }
    }
}