package com.example.proyectoaplicativoelecciones.ui.noticias

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.proyectoaplicativoelecciones.R
import com.example.proyectoaplicativoelecciones.data.api.RetrofitClient
import com.example.proyectoaplicativoelecciones.data.model.NoticiasArticulos
import com.example.proyectoaplicativoelecciones.databinding.FragmentNoticiasBinding
import kotlinx.coroutines.launch

class NoticiasFragment : Fragment(R.layout.fragment_noticias) {

    private var _binding: FragmentNoticiasBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: NoticiasAdapter

    private val apiKey = "22cc986646c934270f10ca68db5b7d35"

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentNoticiasBinding.bind(view)

        adapter = NoticiasAdapter(emptyList()) { noticia ->
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(noticia.url)))
        }

        binding.rvNoticias.layoutManager = LinearLayoutManager(requireContext())
        binding.rvNoticias.adapter = adapter

        cargarNoticias()
    }

    private fun cargarNoticias() {
        viewLifecycleOwner.lifecycleScope.launch {
            try {
                val response = RetrofitClient.noticiasApi.getNoticias(
                    query = "elecciones Perú OR elecciones Peru OR candidatos Perú",
                    apiKey = apiKey
                )
                adapter.actualizarLista(response.articles)
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Error al cargar noticias", Toast.LENGTH_LONG).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}