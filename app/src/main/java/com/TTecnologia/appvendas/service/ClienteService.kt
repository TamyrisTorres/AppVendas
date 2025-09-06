package com.TTecnologia.appvendas.service

import android.content.Context
import android.content.SharedPreferences
import com.TTecnologia.appvendas.model.Cliente
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class ClienteService(private val context: Context) {

    private val sharedPref: SharedPreferences =
        context.getSharedPreferences("clientes_prefs", Context.MODE_PRIVATE)
    private val gson = Gson()
    private val key = "lista_clientes"

    fun salvarCliente(cliente: Cliente) {
        val lista = obterClientes().toMutableList()
        lista.add(cliente.copy(id = if (lista.isEmpty()) 1 else lista.maxOf { it.id } + 1))
        val json = gson.toJson(lista)
        sharedPref.edit().putString(key, json).apply()
    }

    fun obterClientes(): List<Cliente> {
        val json = sharedPref.getString(key, null)
        return if (json != null) {
            gson.fromJson(json, object : TypeToken<List<Cliente>>() {}.type) ?: emptyList()
        } else {
            emptyList()
        }
    }

    fun obterClientePorId(id: Int): Cliente? {
        return obterClientes().find { it.id == id }
    }

    fun atualizarCliente(clienteAtualizado: Cliente){
        val lista = obterClientes().toMutableList()
        val index = lista.indexOfFirst { it.id == clienteAtualizado.id }

        if (index != -1) {
            lista[index] = clienteAtualizado
            val json = gson.toJson(lista)
            sharedPref.edit().putString(key, json).apply()
        }
    }

    fun excluirCliente(id: Int): Boolean{
        val lista = obterClientes().toMutableList()
        val iterator = lista.iterator()
        var clienteRemovido = false

        while (iterator.hasNext()){
            val cliente = iterator.next()
            if (cliente.id == id){
                iterator.remove()
                clienteRemovido = true
                break
            }
        }
        if (clienteRemovido){
            val json = gson.toJson(lista)
            sharedPref.edit().putString(key, json).apply()
        }

        return clienteRemovido
    }
}