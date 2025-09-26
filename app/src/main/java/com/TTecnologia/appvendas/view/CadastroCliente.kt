package com.TTecnologia.appvendas.view

import android.os.Bundle
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.TTecnologia.appvendas.R
import com.TTecnologia.appvendas.databinding.ActivityCadastroclienteBinding
import com.TTecnologia.appvendas.model.Cliente
import com.TTecnologia.appvendas.service.ClienteService

class CadastroCliente : AppCompatActivity() {


    private lateinit var clienteService: ClienteService
    private lateinit var binding: ActivityCadastroclienteBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCadastroclienteBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        clienteService = ClienteService(this)


        binding.btCadastro.setOnClickListener {
            salvarCliente()
        }
    }

        private fun salvarCliente() {
            val razaoSocial = binding.razaoSocial.text.toString()
            val nomeFantasia = binding.nomeFantasia.text.toString()
            val cnpj = binding.cnpj.text.toString()
            val endereco = binding.endereco.text.toString()
            val cidadeUF = binding.cidade.text.toString()
            val telefone = binding.telefone.text.toString()
            val email = binding.email.text.toString()
            val observacao = binding.observacao.text.toString()


            if (validarCampos(razaoSocial, email)) {
                val cliente = Cliente(
                    razaoSocial = razaoSocial,
                    nomeFantasia = nomeFantasia,
                    cnpj = cnpj,
                    endereco = endereco,
                    cidadeUF = cidadeUF,
                    telefone = telefone,
                    email = email,
                    observacao = observacao
                )

                clienteService.salvarCliente(cliente)
                Toast.makeText(this, "Cliente salvo com sucesso!", Toast.LENGTH_SHORT).show()
                finish() // Volta para tela anterior
            }
        }
    }

    private fun validarCampos(nome: String, email: String): Boolean {
        // Sua lógica de validação aqui
        return nome.isNotEmpty() && email.isNotEmpty()
    }
