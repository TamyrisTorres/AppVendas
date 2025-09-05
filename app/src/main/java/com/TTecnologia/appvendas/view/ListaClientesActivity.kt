package com.TTecnologia.appvendas.view

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.TTecnologia.appvendas.R
import com.TTecnologia.appvendas.adapter.ClienteAdapter
import com.TTecnologia.appvendas.service.ClienteService
import com.google.android.material.floatingactionbutton.FloatingActionButton

class ListaClientesActivity : AppCompatActivity() {

    private lateinit var recyclerViewClientes: RecyclerView
    private lateinit var textEmptyState: TextView
    private lateinit var fabAdicionar: FloatingActionButton

    private lateinit var clienteService: ClienteService
    private lateinit var adapter: ClienteAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista_clientes)

        // Inicializar componentes
        initViews()
        initServices()
        setupRecyclerView()
        setupListeners()

        // Carregar dados
        carregarClientes()
    }

    override fun onResume() {
        super.onResume()
        // Recarregar dados quando voltar para esta activity
        carregarClientes()
    }

    private fun initViews() {
        recyclerViewClientes = findViewById(R.id.recyclerViewClientes)
        textEmptyState = findViewById(R.id.textEmptyState)
        fabAdicionar = findViewById(R.id.fabAdicionar)
    }

    private fun initServices() {
        clienteService = ClienteService(this)
    }

    private fun setupRecyclerView() {
        recyclerViewClientes.layoutManager = LinearLayoutManager(this)

        val divider = DividerItemDecoration(this, LinearLayoutManager.VERTICAL)
        recyclerViewClientes.addItemDecoration(divider)

        adapter = ClienteAdapter(emptyList()) { cliente ->
            abrirDetalhesCliente(cliente.id)
        }
        recyclerViewClientes.adapter = adapter
    }

    private fun setupListeners() {
        fabAdicionar.setOnClickListener {
            abrirCadastroCliente()
        }
    }

    private fun carregarClientes() {
        val clientes = clienteService.obterClientes()

        if (clientes.isEmpty()) {
            // Mostrar mensagem de lista vazia
            recyclerViewClientes.visibility = View.GONE
            textEmptyState.visibility = View.VISIBLE
        } else {
            // Mostrar lista de clientes
            recyclerViewClientes.visibility = View.VISIBLE
            textEmptyState.visibility = View.GONE
            adapter.atualizarLista(clientes)
        }
    }

    private fun abrirCadastroCliente() {
        val intent = Intent(this, CadastroCliente::class.java)
        startActivity(intent)
    }

    private fun abrirDetalhesCliente(id: Int) {
        val cliente = clienteService.obterClientePorId(id)
        cliente?.let {
            val intent = Intent(this, DetalhesClienteActivity::class.java).apply {
                putExtra("CLIENTE_ID", id)
            }
            startActivity(intent)
        } ?: run {
            Toast.makeText(this, "Cliente não encontrado", Toast.LENGTH_SHORT).show()
        }
    }

    // Opcional: Menu de opções
    override fun onCreateOptionsMenu(menu: android.view.Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_lista_clientes, menu)
        return true
    }

    override fun onOptionsItemSelected(item: android.view.MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menu_limpar_tudo -> {
                limparTodosClientes()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun limparTodosClientes() {
        // Implemente esta função no ClienteService se quiser
        Toast.makeText(this, "Funcionalidade em desenvolvimento", Toast.LENGTH_SHORT).show()
    }
}