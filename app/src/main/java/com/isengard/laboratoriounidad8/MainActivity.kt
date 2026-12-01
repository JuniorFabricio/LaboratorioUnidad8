package com.isengard.laboratoriounidad8

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Carga inicial de Gandalf sin añadirlo al historial de retroceso
        if (savedInstanceState == null) {
            val gandalfInicial = ConsejoFragment.newInstance(
                "Gandalf el Gris",
                "Istari (Orden de los Magos)",
                "\"El Anillo Único debe ser destruido en las grietas del Monte del Destino.\""
            )
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, gandalfInicial)
                .setReorderingAllowed(true)
                .commit()
        }

        findViewById<Button>(R.id.btnGandalf).setOnClickListener {
            cargarConsejo(
                "Gandalf el Gris",
                "Istari (Orden de los Magos)",
                "\"El Anillo Único debe ser destruido en las grietas del Monte del Destino.\""
            )
        }

        findViewById<Button>(R.id.btnAragorn).setOnClickListener {
            cargarConsejo(
                "Aragorn",
                "Heredero de Isildur",
                "\"Si con mi vida o mi muerte puedo protegerte, lo haré. Cuenta con mi espada.\""
            )
        }

        findViewById<Button>(R.id.btnLegolas).setOnClickListener {
            cargarConsejo(
                "Legolas",
                "Reino del Bosque Negro",
                "\"Las sombras crecen en el Este; los elfos marcharán junto a los hombres.\""
            )
        }

        findViewById<Button>(R.id.btnIrAtlas).setOnClickListener {
            val intent = Intent(this, AtlasActivity::class.java)
            startActivity(intent)
        }
    }

    private fun cargarConsejo(heroe: String, linaje: String, mensaje: String) {
        val fragment = ConsejoFragment.newInstance(heroe, linaje, mensaje)
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .setReorderingAllowed(true)
            .addToBackStack(null)
            .commit()
    }
}
