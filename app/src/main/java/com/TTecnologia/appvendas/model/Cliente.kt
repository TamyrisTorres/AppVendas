package com.TTecnologia.appvendas.model

data class Cliente (
    val id: Int = 0,
    val razaoSocial: String? = null,
    val nomeFantasia: String? = null,
    val cnpj : String? = null,
    val endereco: String? = null,
    val cidadeUF: String? = null,
    val telefone: String? = null,
    val email: String? = null,
    val observacao: String? = null
    )