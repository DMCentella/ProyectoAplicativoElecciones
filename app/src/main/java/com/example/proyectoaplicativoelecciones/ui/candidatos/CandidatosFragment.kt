package com.example.proyectoaplicativoelecciones.ui.candidatos

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.proyectoaplicativoelecciones.R
import com.example.proyectoaplicativoelecciones.databinding.FragmentCandidatosBinding

class CandidatosFragment : Fragment(R.layout.fragment_candidatos) {

    private var _binding: FragmentCandidatosBinding? = null
    private val binding get() = _binding!!

    private val viewModel: CandidatosViewModel by viewModels()
    private lateinit var adapter: CandidatosAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentCandidatosBinding.bind(view)
        
        setupRecyclerView()
        observeViewModel()
        configurarEventos()

        if (viewModel.candidatos.value == null) {
            viewModel.fetchCandidatos()
        }
    }

    private fun setupRecyclerView() {
        adapter = CandidatosAdapter(emptyList()) { candidato ->
            val bundle = bundleOf("candidateId" to candidato.id)
            findNavController().navigate(R.id.action_candidatos_to_detalle, bundle)
        }
        binding.rvCandidatos.layoutManager = LinearLayoutManager(requireContext())
        binding.rvCandidatos.adapter = adapter
        binding.rvCandidatos.setHasFixedSize(true)
    }

    private fun observeViewModel() {
        viewModel.candidatos.observe(viewLifecycleOwner) { lista ->
            adapter.actualizarLista(lista)
        }

        viewModel.error.observe(viewLifecycleOwner) { errorMsg ->
            errorMsg?.let {
                Toast.makeText(requireContext(), it, Toast.LENGTH_LONG).show()
            }
        }

        viewModel.isLoading.observe(viewLifecycleOwner) { _ ->

        }
    }

    private fun configurarEventos() {
        binding.btnBuscar.setOnClickListener {
            val texto = binding.etBuscar.text.toString().trim()
            val listaCompleta = viewModel.candidatos.value ?: emptyList()

            if (texto.isEmpty()) {
                adapter.actualizarLista(listaCompleta)
                return@setOnClickListener
            }

            val resultados = listaCompleta.filter {
                it.candidatoPresidencial.nombre.contains(texto, ignoreCase = true) ||
                        it.partidoPolitico.contains(texto, ignoreCase = true)
            }

            if (resultados.isEmpty()) {
                Toast.makeText(requireContext(), "No se encontraron resultados", Toast.LENGTH_SHORT).show()
                adapter.actualizarLista(emptyList())
            } else {
                adapter.actualizarLista(resultados)
            }
        }

        binding.btnLimpiar.setOnClickListener {
            binding.etBuscar.text?.clear()
            binding.etBuscar.error = null
            adapter.actualizarLista(viewModel.candidatos.value ?: emptyList())
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}