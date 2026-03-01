package com.example.proyectoaplicativoelecciones.ui.home

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.proyectoaplicativoelecciones.R

class HomeFragment : Fragment(R.layout.fragment_home) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<View>(R.id.btnCandidatos).setOnClickListener {
            findNavController().navigate(R.id.action_home_to_candidatos)
        }

        view.findViewById<View>(R.id.btnNoticias).setOnClickListener {
            findNavController().navigate(R.id.action_home_to_noticias)
        }

        view.findViewById<View>(R.id.btnInfo).setOnClickListener {
            findNavController().navigate(R.id.action_home_to_info)
        }
    }
}