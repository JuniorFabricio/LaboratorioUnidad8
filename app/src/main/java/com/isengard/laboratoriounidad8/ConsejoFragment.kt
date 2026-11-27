package com.isengard.laboratoriounidad8

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment

class ConsejoFragment: Fragment(R.layout.fragment_consejo)
{

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val heroe = arguments?.getString(ARG_HEROE) ?: ""
        val linaje = arguments?.getString(ARG_LINAJE) ?: ""
        val mensaje = arguments?.getString(ARG_MENSAJE) ?: ""

        view.findViewById<TextView>(R.id.tvHeroe).text = heroe
        view.findViewById<TextView>(R.id.tvLinaje).text = linaje
        view.findViewById<TextView>(R.id.tvMensaje).text = mensaje
    }

    companion object {
        private const val ARG_HEROE = "arg_heroe"
        private const val ARG_LINAJE = "arg_linaje"
        private const val ARG_MENSAJE = "arg_mensaje"

        fun newInstance(heroe: String, linaje: String, mensaje: String): ConsejoFragment {
            return ConsejoFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_HEROE, heroe)
                    putString(ARG_LINAJE, linaje)
                    putString(ARG_MENSAJE, mensaje)
                }
            }
        }
    }



}