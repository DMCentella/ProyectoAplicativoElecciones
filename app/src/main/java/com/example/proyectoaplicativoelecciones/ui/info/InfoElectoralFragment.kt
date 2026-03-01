package com.example.proyectoaplicativoelecciones.ui.info

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.example.proyectoaplicativoelecciones.R
import com.google.android.material.button.MaterialButton

class InfoElectoralFragment : Fragment(R.layout.fragment_info_electoral) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnVerificarLocal = view.findViewById<MaterialButton>(R.id.btnVerificarLocal)

        btnVerificarLocal.setOnClickListener {
            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://consultaelectoral.onpe.gob.pe/inicio")
            )
            startActivity(intent)
        }
    }
}