package com.TTecnologia.appvendas.view

import android.content.Intent
import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import com.TTecnologia.appvendas.R
import com.TTecnologia.appvendas.model.Cliente
import com.TTecnologia.appvendas.service.ClienteService

class DetalhesClienteActivity : AppCompatActivity() {

    private lateinit var textNome: TextView
    private lateinit var  textRazaoSocial: TextView
    private lateinit var textCNPJ: TextView
    private lateinit var textEmail: TextView
    private lateinit var textTelefone: TextView
    private lateinit var textEndereco: TextView
    private lateinit var textObservacacao: TextView
    private lateinit var btnEditar: ImageButton
    private lateinit var btnExcluir: ImageButton

    private lateinit var clienteService: ClienteService
    private var cliente: Cliente? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalhes_cliente)

        // Inicializar componentes
        initViews()
        initServices()
        carregarDadosCliente()
        setupListeners()
    }

    private fun initViews() {
        textNome = findViewById(R.id.textNome)
        textRazaoSocial = findViewById(R.id.textRazaoSocial)
        textCNPJ = findViewById(R.id.textCNPJ)
        textEmail = findViewById(R.id.textEmail)
        textTelefone = findViewById(R.id.textTelefone)
        textEndereco = findViewById(R.id.textEndereco)
        textObservacacao = findViewById(R.id.textObservacacao)
        btnEditar = findViewById(R.id.btnEditar)
        btnExcluir = findViewById(R.id.btnExcluir)
    }

    private fun initServices() {
        clienteService = ClienteService(this)
    }

    private fun carregarDadosCliente() {
        val clienteId = intent.getIntExtra("CLIENTE_ID", -1)

        if (clienteId == -1) {
            Toast.makeText(this,
                "Cliente não encontrado", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        cliente = clienteService.obterClientePorId(clienteId)

        cliente?.let {
            textNome.text = it.nomeFantasia
            textRazaoSocial.text = it.razaoSocial
            textCNPJ.text = it.cnpj
            textEmail.text = it.email
            textTelefone.text = it.telefone
            textEndereco.text = it.endereco
            textObservacacao.text = it.observacao
        } ?: run {
            Toast.makeText(this,
                "Cliente não encontrado", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun setupListeners() {
        btnEditar.setOnClickListener {
            abrirEdicaoCliente()
        }

        btnExcluir.setOnClickListener {
            confirmarExclusao()
        }
    }

   private fun abrirEdicaoCliente() {
        cliente?.let {
            val intent = Intent(this, EditarClienteActivity::class.java)
            intent.putExtra("CLIENTE_ID", it.id)
            startActivity(intent)
        }
    }

    private fun confirmarExclusao() {
        AlertDialog.Builder(this)
            .setTitle("Excluir Cliente")
            .setMessage("Tem certeza que deseja excluir este cliente? Esta ação não pode ser desfeita.")
            .setPositiveButton("Excluir") { dialog, which ->
                excluirCliente()
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    private fun excluirCliente() {
        cliente?.let {
            val sucesso = clienteService.excluirCliente(it.id)

            if (sucesso) {
                Toast.makeText(
                    this,
                    "Cliente excluído com sucesso", Toast.LENGTH_SHORT
                ).show()
                val intent = Intent(this, ListaClientesActivity::class.java)
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
                startActivity(intent)
                finish()
            }
            else{
                Toast.makeText(this,
                    "Erro ao excluir cliente", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onResume() {
        super.onResume()
        carregarDadosCliente()
    }
}