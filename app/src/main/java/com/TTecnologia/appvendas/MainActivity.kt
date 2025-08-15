
package com.TTecnologia.appvendas

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.ComponentActivity
import com.TTecnologia.appvendas.databinding.ActivityMainBinding
import com.TTecnologia.appvendas.view.Home
import com.google.android.material.snackbar.Snackbar

class MainActivity : ComponentActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btLogin.setOnClickListener {

            val nome = binding.editNome.text.toString()
            val senha = binding.editSenha.text.toString()

            when{
                nome.isEmpty() -> {
                    mensagem(it, "Coloque o seu nome!")
                }
                senha.isEmpty() -> {
                    mensagem(it, "Preencha a senha!")
                }
                senha.length<=5 -> {
                    mensagem(it, "A senha precisa ter pelo menos 6 caracteres!")
                }
                else -> {
                    navegarPraHome(nome)
                }
            }
        }

    }

    private fun mensagem(view: View, mensagem: String){
        val snackbar = Snackbar.make(view, mensagem, Snackbar.LENGTH_SHORT)
        snackbar.setBackgroundTint(android.graphics.Color.parseColor("#FF0000"))
        snackbar.setTextColor(android.graphics.Color.parseColor("#FFFFFF"))
        snackbar.show()
    }

    private fun navegarPraHome(nome: String){
        val intent = Intent(this, Home::class.java)
        intent.putExtra("nome", nome)
        startActivity(intent)
    }
}
