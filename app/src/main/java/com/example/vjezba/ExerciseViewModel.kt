package com.example.vjezba

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

data class ExerciseUiState(
    val brojponavljanja : Int=0
)

class ExerciseViewModel: ViewModel() {

    var uiState by mutableStateOf(ExerciseUiState())
    private set

    fun povecajBrojPonavljanja(){
        uiState = uiState.copy(brojponavljanja = uiState.brojponavljanja +1 )
    }
}