package com.TTecnologia.appvendas.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.TTecnologia.appvendas.databinding.ServicosItemBinding
import com.TTecnologia.appvendas.model.Servicos

class ServicosAdapter(private val context: Context, private val listaServicos: MutableList<Servicos>,
                      private val onItemClick: (Servicos) -> Unit):

    RecyclerView.Adapter<ServicosAdapter.ServicosViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ServicosViewHolder {
        val itemLista = ServicosItemBinding.inflate(LayoutInflater.from(context), parent, false)
        return ServicosViewHolder(itemLista)
    }

    override fun onBindViewHolder(holder: ServicosViewHolder, position: Int) {
        holder.imgServico.setImageResource(listaServicos[position].img!!)
        holder.txtServico.text = listaServicos[position].nome

        val servico = listaServicos[position]

        holder.imgServico.setImageResource(servico.img)
        holder.txtServico.text = servico.nome

        holder.itemView.setOnClickListener {
            onItemClick(servico)
        }
    }

    override fun getItemCount() = listaServicos.size

    inner class ServicosViewHolder(binding: ServicosItemBinding): RecyclerView.ViewHolder(binding.root){
        val imgServico = binding.imgServicos
        val txtServico = binding.txtServicos
    }
}