package com.TTecnologia.appvendas.view

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.TTecnologia.appvendas.R
import com.TTecnologia.appvendas.model.Cliente
import com.TTecnologia.appvendas.service.ClienteService

class EditarClienteActivity : AppCompatActivity() {

    private lateinit var clienteService: ClienteService
    private var cliente: Cliente? = null

    private lateinit var editNomeFantasia: EditText
    private lateinit var editRazaoSocial: EditText
    private lateinit var editCnpj: EditText
    private lateinit var editEndereco: EditText
    private lateinit var editCidadeUF: EditText
    private lateinit var editTelefone: EditText
    private lateinit var editEmail: EditText
    private lateinit var editObservacao: EditText

    private lateinit var btnSalvar: Button
    private lateinit var btnCancelar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_editar_cliente)

        clienteService = ClienteService(this)
        initViews()
        carregarDadosCliente()
        setupListeners()
    }

    private fun initViews() {
        editNomeFantasia = findViewById(R.id.editNomeFantasia)
        editRazaoSocial = findViewById(R.id.editRazaoSocial)
        editCnpj = findViewById(R.id.editCnpj)
        editEmail = findViewById(R.id.editEmail)
        editTelefone = findViewById(R.id.editTelefone)
        editEndereco = findViewById(R.id.editEndereco)
        editCidadeUF = findViewById(R.id.editCidadeUF)
        editObservacao = findViewById(R.id.editObservacao)
        btnSalvar = findViewById(R.id.btnSalvar)
        btnCancelar = findViewById(R.id.btnCancelar)
    }

    private fun carregarDadosCliente() {
        val clienteId = intent.getIntExtra("CLIENTE_ID", -1)

        if (clienteId == -1) {
            Toast.makeText(
                this,
                "Cliente não encontrado", Toast.LENGTH_SHORT
            ).show()
            finish()
            return
        }

        cliente = clienteService.obterClientePorId(clienteId);

        cliente?.let {
            editNomeFantasia.setText(it.nomeFantasia)
            editRazaoSocial.setText(it.razaoSocial ?: "")
            editCnpj.setText(it.cnpj ?: "")
            editEmail.setText(it.email)
            editTelefone.setText(it.telefone)
            editEndereco.setText(it.endereco)
            editCidadeUF.setText(it.cidadeUF)
            editObservacao.setText(it.observacao ?: "")
        } ?: run {
            Toast.makeText(
                this,
                "Cliente não encontrado", Toast.LENGTH_SHORT
            ).show()
            finish()
        }
    }

    private fun setupListeners() {
        btnSalvar.setOnClickListener {
            salvarAlteracoes()
        }

        btnCancelar.setOnClickListener {
            finish()
        }
    }

    private fun salvarAlteracoes() {
        cliente?.let { clienteExistente ->
            val nomeFantasia = editNomeFantasia.text.toString()
            val razaoSocial = editRazaoSocial.text.toString()
            val cnpj = editCnpj.text.toString()
            val email = editEmail.text.toString()
            val telefone = editTelefone.text.toString()
            val endereco = editEndereco.text.toString()
            val cidadeUF = editCidadeUF.text.toString()
            val observacao = editObservacao.text.toString()

            if (validarCampos(nomeFantasia, email)) {
                val clienteAtualizado = Cliente(
                    id = clienteExistente.id,
                    nomeFantasia = nomeFantasia,
                    razaoSocial = if (razaoSocial.isNotEmpty()) razaoSocial else null,
                    cnpj = if (cnpj.isNotEmpty()) cnpj else null,
                    email = email,
                    telefone = telefone,
                    endereco = endereco,
                    cidadeUF = cidadeUF,
                    observacao = if (observacao.isNotEmpty()) observacao else null
                )

                clienteService.atualizarCliente(clienteAtualizado)

                Toast.makeText(
                    this,
                    "Cliente atualizado com sucesso!", Toast.LENGTH_SHORT
                ).show()

                val intent = Intent(this, DetalhesClienteActivity::class.java)
                intent.putExtra("CLIENTE_ID", clienteExistente.id)
                startActivity(intent)
                finish()
            }
        }
    }

    private fun validarCampos(nome: String, email: String): Boolean {
        if (nome.isEmpty()) {
            editNomeFantasia.error = "Nome é obrigatório"
            return false
        }

        if (email.isEmpty()) {
            editEmail.error = "Email é obrigatório"
            return false
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            editEmail.error = "Email inválido"
            return false
        }

        return true
    }
}