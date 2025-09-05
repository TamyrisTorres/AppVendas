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
    private lateinit var btnLigar: Button
    private lateinit var btnEmail: Button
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
        btnLigar = findViewById(R.id.btnLigar)
        btnEmail = findViewById(R.id.btnEmail)
        btnExcluir = findViewById(R.id.btnExcluir)
    }

    private fun initServices() {
        clienteService = ClienteService(this)
    }

    private fun carregarDadosCliente() {
        val clienteId = intent.getIntExtra("CLIENTE_ID", -1)

        if (clienteId == -1) {
            Toast.makeText(this, "Cliente não encontrado", Toast.LENGTH_SHORT).show()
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

        btnLigar.setOnClickListener {
            fazerLigacao()
        }

        btnEmail.setOnClickListener {
            enviarEmail()
        }

        /*btnExcluir.setOnClickListener {
            confirmarExclusao()
        }*/
    }

   private fun abrirEdicaoCliente() {
        cliente?.let {
            val intent = Intent(this, EditarClienteActivity::class.java).apply {
                putExtra("CLIENTE_ID", it.id)
            }
            startActivity(intent)
        }
    }

    private fun fazerLigacao() {
       /* cliente?.let {
            val telefone = it.telefone.replace("[^0-9]".toRegex(), "")
            if (telefone.isNotEmpty()) {
                val intent = Intent(Intent.ACTION_DIAL).apply {
                    data = Uri.parse("tel:$telefone")
                }
                startActivity(intent)
            } else {
                Toast.makeText(this, "Telefone inválido", Toast.LENGTH_SHORT).show()
            }
        }*/
    }

    private fun enviarEmail() {
       /* cliente?.let {
            if (it.email.isNotEmpty()) {
                val intent = Intent(Intent.ACTION_SENDTO).apply {
                    data = Uri.parse("mailto:${it.email}")
                    putExtra(Intent.EXTRA_SUBJECT, "Contato - ${it.nomeFantasia}")
                }
                startActivity(intent)
            } else {
                Toast.makeText(this, "Email não disponível", Toast.LENGTH_SHORT).show()
            }
        }*/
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
        // Você precisa implementar a função de excluir no ClienteService
        Toast.makeText(this, "Funcionalidade de exclusão em desenvolvimento", Toast.LENGTH_SHORT).show()

        // Quando implementar, ficaria assim:
        /*
        cliente?.let {
            clienteService.excluirCliente(it.id)
            Toast.makeText(this, "Cliente excluído com sucesso", Toast.LENGTH_SHORT).show()
            finish()
        }
        */
    }

    override fun onResume() {
        super.onResume()
        // Recarregar dados se voltar da edição
        carregarDadosCliente()
    }
}