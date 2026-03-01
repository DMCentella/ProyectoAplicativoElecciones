package com.example.proyectoaplicativoelecciones.ui.detail

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.proyectoaplicativoelecciones.R
import com.example.proyectoaplicativoelecciones.data.api.RetrofitClient
import com.example.proyectoaplicativoelecciones.databinding.FragmentCandidatosDetailBinding
import kotlinx.coroutines.launch

class CandidatosDetailFragment : Fragment(R.layout.fragment_candidatos_detail) {

    private var _binding: FragmentCandidatosDetailBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentCandidatosDetailBinding.bind(view)

        val candidateId = requireArguments().getString("candidateId") ?: return

        cargarDetalle(candidateId)
    }

    private fun cargarDetalle(id: String) {
        viewLifecycleOwner.lifecycleScope.launch {
            try {
                val lista = RetrofitClient.candidatosApi.getCandidatos()
                val candidato = lista.find { it.id == id }

                if (candidato == null) {
                    Toast.makeText(requireContext(), "Candidato no encontrado", Toast.LENGTH_LONG).show()
                    return@launch
                }

                binding.tvNombre.text = candidato.candidatoPresidencial.nombre
                binding.tvPartido.text = candidato.partidoPolitico
                binding.tvBiografia.text = candidato.candidatoPresidencial.biografia
                binding.tvEstudios.text = candidato.candidatoPresidencial.estudiosUniversitarios
                binding.tvPosgrado.text = candidato.candidatoPresidencial.estudiosPosgrado
                binding.tvExperiencia.text = candidato.candidatoPresidencial.experienciaLaboral
                binding.tvCargos.text = candidato.candidatoPresidencial.cargosPartidariosOEleccionPopular
                binding.tvSentencias.text = candidato.candidatoPresidencial.relacionDeSentencias
                binding.tvInfoAdicional.text = candidato.candidatoPresidencial.informacionAdicional

                val context = requireContext()

                val fotoId = context.resources.getIdentifier(
                    candidato.candidatoPresidencial.foto,
                    "drawable",
                    context.packageName
                )
                if (fotoId != 0) binding.imgCandidato.setImageResource(fotoId)

                val logoId = context.resources.getIdentifier(
                    candidato.logoPartido,
                    "drawable",
                    context.packageName
                )
                if (logoId != 0) binding.imgLogo.setImageResource(logoId)

                val vice1Id = context.resources.getIdentifier(
                    candidato.vicepresidente1.foto,
                    "drawable",
                    context.packageName
                )
                if (vice1Id != 0) binding.imgVice1.setImageResource(vice1Id)

                val vice2Id = context.resources.getIdentifier(
                    candidato.vicepresidente2.foto,
                    "drawable",
                    context.packageName
                )
                if (vice2Id != 0) binding.imgVice2.setImageResource(vice2Id)

                binding.tvVice1.text = candidato.vicepresidente1.nombre
                binding.tvVice2.text = candidato.vicepresidente2.nombre

                binding.btnPlanGobierno.setOnClickListener {
                    abrirLink(candidato.planGobierno)
                }

                binding.btnResumenPlan.setOnClickListener {
                    abrirLink(candidato.resumenPlanGobierno)
                }

            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Error al cargar detalle", Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun abrirLink(url: String) {
        if (url.isBlank()) {
            Toast.makeText(requireContext(), "Documento no disponible", Toast.LENGTH_SHORT).show()
            return
        }
        startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}