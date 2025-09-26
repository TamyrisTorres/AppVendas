package com.TTecnologia.appvendas.service

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.net.Uri
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import com.TTecnologia.appvendas.R
import com.TTecnologia.appvendas.model.ItemPedido
import com.TTecnologia.appvendas.model.Pedido
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class PedidoService private constructor(private val context: Context) {

    val sharedPrefs = context.getSharedPreferences("AppVendas", Context.MODE_PRIVATE)
    private val gson = Gson()

    private val key = "lista_pedidos"
    private val pedidos = mutableListOf<Pedido>()

    companion object {
        @Volatile private var instance: PedidoService? = null

        fun getInstance(context: Context): PedidoService =
            instance ?: synchronized(this) {
                instance ?: PedidoService(context).also { instance = it }
            }
    }

    fun criarPedido(pedido: Pedido) {
        pedidos.add(pedido)
       val json = gson.toJson(pedidos)
        sharedPrefs.edit().putString("pedidos", json).apply()
    }

    fun listarPedidos(): List<Pedido> {
        carregarPedidos()
        return pedidos
    }

    fun carregarPedidos() {
        val gson = Gson()
        val json = sharedPrefs.getString("pedidos", null)
        if (json != null) {
            val type = object : TypeToken<MutableList<Pedido>>() {}.type
            pedidos.clear()
            pedidos.addAll(gson.fromJson(json, type))
        }
    }

    fun obterUltimoPedidoPorClienteId(clienteId: Int): Pedido?{
        return pedidos.lastOrNull() {
            it.clienteId == clienteId
        }
    }

    fun removerPedido(id: Int) {
        pedidos.removeIf { it.id == id }
    }

    fun enviarAddPedido(
        container: LinearLayout, razaoSocial: String, clienteId: Int
    ): String {
        //val mensagem = enviarPedidoWhatsap(container, razaoSocial)
        val novoPedido = buildPedido(container, clienteId)
        criarPedido(novoPedido)

        val mensagem = "OK"
        return mensagem
    }

    private fun buildPedido(container: LinearLayout, clienteId: Int): Pedido {
        val itens = mutableListOf<ItemPedido>()
        var valorTotalPedido = 0.0

        for (i in 0 until container.childCount) {
            val itemView = container.getChildAt(i)
            val quantidade = itemView.findViewById<EditText>(R.id.editQuantidade)
                .text.toString().toIntOrNull() ?: 0
            val nomeProduto = itemView.findViewById<EditText>(R.id.editNomeProduto)
                .text.toString()
            val valorProduto = itemView.findViewById<EditText>(R.id.editValor)
                .text.toString().toDoubleOrNull() ?: 0.0
            val valorTotalItem = itemView.findViewById<TextView>(R.id.editValorTotal)
                .text.toString().toDoubleOrNull() ?: 0.0

            if (nomeProduto.isNotEmpty() && quantidade > 0) {
                itens.add(
                    ItemPedido(
                        quantidade = quantidade,
                        produto = nomeProduto,
                        valorUnitario = valorProduto,
                        valorTotal = valorTotalItem
                    )
                )
            }

            valorTotalPedido += valorTotalItem
        }

        val calendario = Calendar.getInstance()
        val formatador = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        val dataAtual = formatador.format(calendario.time)

        return Pedido(
            id = pedidos.size + 1,
            clienteId = clienteId,
            data = dataAtual,
            itens = itens,
            valorTotalPedido = valorTotalPedido
        )
    }

    private fun enviarPedidoWhatsap(container: LinearLayout, razaoSocial: String): String {
        val pedidoBuilder = StringBuilder()

        pedidoBuilder.append("📦 *Pedido de Venda*\n\n")
        pedidoBuilder.append("👤 Cliente: $razaoSocial\n\n")
        pedidoBuilder.append("🛒 Produtos:\n")

        for (i in 0 until container.childCount) {
            val itemView = container.getChildAt(i)
            val quantidade = itemView.findViewById<EditText>(R.id.editQuantidade).text.toString()
            val nomeProduto = itemView.findViewById<EditText>(R.id.editNomeProduto).text.toString()
            val valorProduto = itemView.findViewById<EditText>(R.id.editValor).text.toString()
            val valorTotalItem = itemView.findViewById<TextView>(R.id.editValorTotal).text.toString()

            if (nomeProduto.isNotEmpty() && quantidade.isNotEmpty()) {
                pedidoBuilder.append("(Qtd: $quantidade - $nomeProduto " +
                        "- Valor: $valorProduto) - Valor Total: $valorTotalItem\n")
            }
        }

        val mensagem = pedidoBuilder.toString()

        if (mensagem.isNotBlank()) {
            val phoneNumber = "5581997433452"
            val uri = Uri.parse(
                "https://wa.me/$phoneNumber?text=${Uri.encode(mensagem)}"
            )
            val intent = Intent(Intent.ACTION_VIEW, uri).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }

            try {
                context.startActivity(intent)
            } catch (e: Exception) {
                Toast.makeText(context, "WhatsApp não instalado!",
                    Toast.LENGTH_SHORT).show()
            }
        }

        return mensagem
    }
}
