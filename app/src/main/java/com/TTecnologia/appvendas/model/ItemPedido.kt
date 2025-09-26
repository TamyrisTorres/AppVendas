package com.TTecnologia.appvendas.model

import java.util.Date

data class ItemPedido(
    val valorUnitario: Double,
    val produto: String,
    val quantidade: Int,
    val valorTotal: Double
)
