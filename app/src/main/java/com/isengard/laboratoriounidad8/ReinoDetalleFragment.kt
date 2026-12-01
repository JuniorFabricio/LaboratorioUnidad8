package com.isengard.laboratoriounidad8

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment

class ReinoDetalleFragment : Fragment(R.layout.fragment_reino_detalle) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val nombre = arguments?.getString(ARG_NOMBRE) ?: ""
        val capital = arguments?.getString(ARG_CAPITAL) ?: ""
        val descripcion = arguments?.getString(ARG_DESCRIPCION) ?: ""

        view.findViewById<TextView>(R.id.tvNombreReino).text = nombre
        view.findViewById<TextView>(R.id.tvCapitalReino).text = capital
        view.findViewById<TextView>(R.id.tvDescripcionReino).text = descripcion
    }

    companion object {
        private const val ARG_NOMBRE = "arg_nombre"
        private const val ARG_CAPITAL = "arg_capital"
        private const val ARG_DESCRIPCION = "arg_descripcion"

        fun newInstance(nombre: String, capital: String, descripcion: String): ReinoDetalleFragment {
            return ReinoDetalleFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_NOMBRE, nombre)
                    putString(ARG_CAPITAL, capital)
                    putString(ARG_DESCRIPCION, descripcion)
                }
            }
        }
    }
}
