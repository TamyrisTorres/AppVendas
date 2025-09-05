package com.TTecnologia.appvendas.view

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.TTecnologia.appvendas.R
import com.TTecnologia.appvendas.adapter.ServicosAdapter
import com.TTecnologia.appvendas.databinding.ActivityHomeBinding
import com.TTecnologia.appvendas.model.Servicos

class Home : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding
    private lateinit var servicosAdapter: ServicosAdapter
    private val listaServicos: MutableList<Servicos> = mutableListOf()
    private var nomeUsuario: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.hide()
        nomeUsuario = intent.extras?.getString("nome")

        binding.txtNomeUsuario.text = "Bem-Vindo(a), $nomeUsuario"

        configurarRecyclerView()
        getServicos()

        binding.btAgendar.setOnClickListener {
            val intent = Intent(this, CadastroCliente::class.java)
            intent.putExtra("nome", nomeUsuario)
            startActivity(intent)
        }
    }

    private fun quandoClicarNoServico(servico: Servicos) {
        when (servico.nome) {
            "Clientes" -> {
                val intent = Intent(this, ListaClientesActivity::class.java)
                intent.putExtra("nome", nomeUsuario)
                startActivity(intent)
            }
        }
    }

    private fun configurarRecyclerView() {
        val recyclerViewServicos = binding.recyclerViewServicos
        recyclerViewServicos.layoutManager = GridLayoutManager(this, 2)

        servicosAdapter = ServicosAdapter(
            context = this,
            listaServicos = listaServicos,
            onItemClick = { servico ->
                quandoClicarNoServico(servico)
            }
        )

        recyclerViewServicos.setHasFixedSize(true)
        recyclerViewServicos.adapter = servicosAdapter
    }



    private fun getServicos(){
        val servico1 = Servicos(R.drawable.logovinagrenova, "Clientes")
        listaServicos.add(servico1)

        val servico2 = Servicos(R.drawable.logovinagrenova, "Vendas")
        listaServicos.add(servico2)

        // ✅ Atualiza o adapter após adicionar os itens
        servicosAdapter.notifyDataSetChanged()
    }
}