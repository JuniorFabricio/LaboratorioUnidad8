package com.isengard.laboratoriounidad8

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter

class ReinosPagerAdapter(fragment: Fragment) : FragmentStateAdapter(fragment) {

    override fun getItemCount(): Int = 3

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> ReinoDetalleFragment.newInstance(
                "Reino de Gondor",
                "Capital: Minas Tirith ",
                "El gran reino de los hombres del Sur, custodio de la Torre de Ecthelion y bastión frente a las sombras de Mordor."
            )
            1 -> ReinoDetalleFragment.newInstance(
                "Marca de Rohan",
                "Capital: Edoras ",
                "Tierra de los Señores de los Caballos, célebres por su caballería de los Rohirrim y su alianza eterna con Gondor."
            )
            2 -> ReinoDetalleFragment.newInstance(
                "Rivendell",
                "Señor: Elrond Medio Elfo",
                "La Última Morada al oeste de las Montañas Nubladas, refugio de sabiduría élfica donde se forjó la Comunidad del Anillo."
            )
            else -> throw IllegalArgumentException("Posición no válida: $position")
        }
    }
}
