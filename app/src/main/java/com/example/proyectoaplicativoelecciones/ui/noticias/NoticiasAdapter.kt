package com.example.proyectoaplicativoelecciones.ui.noticias


import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.proyectoaplicativoelecciones.data.model.NoticiasArticulos
import com.example.proyectoaplicativoelecciones.databinding.ItemNoticiasBinding

class NoticiasAdapter(
    private var lista: List<NoticiasArticulos>,
    private val onClick: (NoticiasArticulos) -> Unit
) : RecyclerView.Adapter<NoticiasAdapter.NoticiaViewHolder>() {

    inner class NoticiaViewHolder(val binding: ItemNoticiasBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoticiaViewHolder {
        val binding = ItemNoticiasBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return NoticiaViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NoticiaViewHolder, position: Int) {
        val noticia = lista[position]

        holder.binding.tvTitulo.text = noticia.title
        holder.binding.tvFuente.text = noticia.source.name
        holder.binding.tvFecha.text = noticia.publishedAt

        holder.binding.root.setOnClickListener {
            onClick(noticia)
        }
    }

    override fun getItemCount(): Int = lista.size

    fun actualizarLista(nuevaLista: List<NoticiasArticulos>) {
        lista = nuevaLista
        notifyDataSetChanged()
    }
}