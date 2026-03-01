package com.example.proyectoaplicativoelecciones.ui.candidatos

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.proyectoaplicativoelecciones.data.model.CandidatoResponse
import com.example.proyectoaplicativoelecciones.databinding.ItemCandidatoBinding

class CandidatosAdapter(
    private var lista: List<CandidatoResponse>,
    private val onClick: (CandidatoResponse) -> Unit
) : RecyclerView.Adapter<CandidatosAdapter.CandidatoViewHolder>() {

    inner class CandidatoViewHolder(val binding: ItemCandidatoBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CandidatoViewHolder {
        val binding = ItemCandidatoBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CandidatoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CandidatoViewHolder, position: Int) {
        val candidato = lista[position]

        holder.binding.tvNombre.text = candidato.candidatoPresidencial.nombre
        holder.binding.tvPartido.text = candidato.partidoPolitico

        val context = holder.binding.root.context


        val fotoId = context.resources.getIdentifier(
            candidato.candidatoPresidencial.foto,
            "drawable",
            context.packageName
        )
        if (fotoId != 0) {
            holder.binding.imgCandidato.setImageResource(fotoId)
        } else {
            holder.binding.imgCandidato.setImageResource(android.R.drawable.ic_menu_gallery)
        }

        val logoId = context.resources.getIdentifier(
            candidato.logoPartido,
            "drawable",
            context.packageName
        )
        if (logoId != 0) {
            holder.binding.imgLogo.setImageResource(logoId)
        }

        holder.binding.root.setOnClickListener {
            onClick(candidato)
        }
    }

    override fun getItemCount(): Int = lista.size

    fun actualizarLista(nuevaLista: List<CandidatoResponse>) {
        lista = nuevaLista
        notifyDataSetChanged()
    }
}