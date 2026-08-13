package br.com.leonardoSilvaOliveira.viacepapp.model

data class CepResponse(
    val cpf: String?,
    val logradouro: String?,
    val bairro: String?,
    val localidade: String?,
    val estado: String?,
    val região: String?,
    val uf: String?,
)