package br.com.leonardoSilvaOliveira.viacepapp.core.ui.screens.search

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.leonardoSilvaOliveira.viacepapp.core.ui.UiState
import br.com.leonardoSilvaOliveira.viacepapp.model.CepResponse
import br.com.leonardoSilvaOliveira.viacepapp.network.RetroFitInstance
import kotlinx.coroutines.launch


class SearchCepViewModel : ViewModel(){

    var cep by mutableStateOf("")
        private set

    var uiState by mutableStateOf<UiState<CepResponse>>(
        UiState.Initial
    )

        private set

    fun onCepCharge(newValue: String){
        cep = newValue.filter { it.isDigit() }.take(8)

        if (uiState is UiState.Error){
            uiState  = UiState.Initial
        }
    }

    fun searchCep() {
        val cepClear = cep.filter { it.isDigit() }

        if (cepClear.length !=8){

            uiState = UiState.Error(
                "Cep inválido"
            )

            return
        }

        uiState = UiState.Loading

        viewModelScope.launch{
            try {
                val response =
                    RetroFitInstance.api.buscarCep(cepClear)

                uiState =
                    UiState.Sucess(response)
            } catch (e: Exception){

                uiState =
                    UiState.Error(
                        "Erro ao buscar CEP"
                    )
            }
        }

    }



}