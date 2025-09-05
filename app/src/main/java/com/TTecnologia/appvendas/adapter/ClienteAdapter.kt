package com.TTecnologia.appvendas.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.TTecnologia.appvendas.R
import com.TTecnologia.appvendas.model.Cliente

class ClienteAdapter(
    private var clientes: List<Cliente>,
    private val onItemClick: (Cliente) -> Unit
) : RecyclerView.Adapter<ClienteAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val textNome: TextView = view.findViewById(R.id.nomeFantasia)
        val textRazaoSocial: TextView = view.findViewById(R.id.razaoSocial)
        val textEmail: TextView = view.findViewById(R.id.email)

        val textTelefone: TextView = view.findViewById(R.id.telefone)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cliente, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val cliente = clientes[position]
        holder.textNome.text = cliente.nomeFantasia
        holder.textRazaoSocial.text = cliente.razaoSocial
        holder.textEmail.text = cliente.email
        holder.textTelefone.text = cliente.telefone

        holder.itemView.setOnClickListener {
            onItemClick(cliente)
        }
    }

    override fun getItemCount() = clientes.size

    fun atualizarLista(novaLista: List<Cliente>) {
        clientes = novaLista
        notifyDataSetChanged()
    }
}