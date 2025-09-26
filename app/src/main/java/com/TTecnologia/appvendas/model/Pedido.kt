package com.TTecnologia.appvendas.model

data class Pedido (
    val id: Int,
    val clienteId: Int,
    val data: String,
    val itens: List<ItemPedido>,
    val valorTotalPedido: Double,
)
