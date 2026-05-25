package com.example.campominado.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.campominado.R
import com.example.campominado.model.Partida

class PartidaAdapter(
    private val lista: List<Partida>
)
    : RecyclerView.Adapter<PartidaAdapter.PartidaViewHolder>() {

    class PartidaViewHolder(itemView: View)
        : RecyclerView.ViewHolder(itemView){

        val txtNome =
            itemView.findViewById<TextView>(R.id.txtItemNome)

        val txtPontos =
            itemView.findViewById<TextView>(R.id.txtItemPontos)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PartidaViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_partida,parent,false)

        return PartidaViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: PartidaViewHolder,
        position: Int
    ) {

        val partida = lista[position]

        holder.txtNome.text = partida.nome

        holder.txtPontos.text =
            "Pontos: ${partida.pontos}"
    }

    override fun getItemCount(): Int {

        return lista.size
    }
}