package com.example.campominado

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.campominado.adapter.PartidaAdapter
import com.example.campominado.model.Partida

class HistoricoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_historico)

        val recycler =
            findViewById<RecyclerView>(R.id.recyclerHistorico)

        val lista = listOf(

            Partida("Rafael",50),
            Partida("Maria",30),
            Partida("João",80),
            Partida("Carlos",20)

        )

        recycler.layoutManager =
            LinearLayoutManager(this)

        recycler.adapter =
            PartidaAdapter(lista)
    }
}