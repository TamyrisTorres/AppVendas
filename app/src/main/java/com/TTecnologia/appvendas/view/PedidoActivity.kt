package com.TTecnologia.appvendas.view

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.get
import androidx.core.widget.doAfterTextChanged
import com.TTecnologia.appvendas.R
import com.TTecnologia.appvendas.databinding.ActivityPedidoBinding
import com.TTecnologia.appvendas.model.Cliente
import com.TTecnologia.appvendas.model.Pedido
import com.TTecnologia.appvendas.service.ClienteService
import com.TTecnologia.appvendas.service.PedidoService
import com.google.android.material.floatingactionbutton.FloatingActionButton

class PedidoActivity : AppCompatActivity(){

    private lateinit var fabPedido: FloatingActionButton
    private lateinit var pedidoService: PedidoService
    private lateinit var clienteService: ClienteService
    private var cliente: Cliente? = null
    private var pedido: Pedido? = null

    private lateinit var razaoSocial: EditText

    private lateinit var binding: ActivityPedidoBinding

    override fun onCreate(saveInstanceState: Bundle?){
        super.onCreate(saveInstanceState)
        binding = ActivityPedidoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        clienteService = ClienteService(this)
        pedidoService = PedidoService.getInstance(this)

        initViews()
        carregarDadosCliente()
        binding.btnAddCampoProduto.setOnClickListener {
            adicionarCampoProduto()
        }

        binding.btnEnviarPedido.setOnClickListener {
            enviarPedido()
        }
    }

    private fun initViews(){
        razaoSocial = findViewById(R.id.razaoSocialPedido)
    }

    private fun carregarDadosCliente(){
        val clienteId = intent.getIntExtra("CLIENTE_ID", -1)

        if (clienteId == -1){
            Toast.makeText(this,
                "Cliente não encontrado",
                Toast.LENGTH_SHORT).show()
                 finish()
            return
        }

        cliente = clienteService.obterClientePorId(clienteId);

        cliente?.let {
            razaoSocial.setText(it.razaoSocial)
        } ?: run{
            Toast.makeText(
                this,
                "Cliente não encontrado", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun adicionarCampoProduto() {
        val containerPai = binding.containerCamposProdutos
        val itemView = layoutInflater.inflate(R.layout.item_produto, containerPai, false)
        containerPai.addView(itemView)

        val quantidadeEdit = itemView.findViewById<EditText>(R.id.editQuantidade)
        val precoEdit = itemView.findViewById<EditText>(R.id.editValor)
        val totalText = itemView.findViewById<TextView>(R.id.editValorTotal)

        fun calcularTotal() {
            val quantidade = quantidadeEdit.text.toString().toIntOrNull() ?: 0
            val preco = precoEdit.text.toString().toDoubleOrNull() ?: 0.0
            val total = quantidade * preco
            totalText.text = String.format("%.2f", total)
        }

        quantidadeEdit.doAfterTextChanged { calcularTotal() }
        precoEdit.doAfterTextChanged { calcularTotal() }
    }

    private fun enviarPedido() {
        val clienteId = intent.getIntExtra("CLIENTE_ID", -1)
        val cliente = clienteService.obterClientePorId(clienteId)

        if (cliente == null) {
            Toast.makeText(this, "Cliente inválido",
                Toast.LENGTH_SHORT).show()
            return
        }

        val mensagem =
            pedidoService.enviarAddPedido(
                binding.containerCamposProdutos,
                cliente.razaoSocial.toString(), clienteId)

        if (mensagem.isBlank()) {
            Toast.makeText(this, "Adicione produtos ao pedido!",
                Toast.LENGTH_SHORT).show()
            return
        }
        else{
            val clienteId = intent.getIntExtra("CLIENTE_ID", -1)
            Toast.makeText(this, "Pedido enviado com Sucesso!",
                Toast.LENGTH_SHORT).show()
            val intent = Intent(this,
                DetalhesClienteActivity::class.java)
            intent.putExtra("CLIENTE_ID", clienteId)
            startActivity(intent)
        }

    }

}