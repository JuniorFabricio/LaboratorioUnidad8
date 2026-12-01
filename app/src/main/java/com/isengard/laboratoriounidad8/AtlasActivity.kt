package com.isengard.laboratoriounidad8

import android.os.Bundle
import androidx.activity.OnBackPressedCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.navigation.NavigationView

class AtlasActivity : AppCompatActivity() {

    private lateinit var drawerLayout: DrawerLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_atlas)

        drawerLayout = findViewById(R.id.drawerLayout)
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        val navigationView = findViewById<NavigationView>(R.id.navigationView)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainAtlas)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Aqui configuramos el menu hamburgesa
        setSupportActionBar(toolbar)
        val toggle = ActionBarDrawerToggle(
            this,
            drawerLayout,
            toolbar,
            android.R.string.ok,
            android.R.string.cancel
        )
        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        // Carga inicial de Reinos Libres sin duplicar al rotar
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.atlasFragmentContainer, ReinosLibresFragment())
                .setReorderingAllowed(true)
                .commit()
            navigationView.setCheckedItem(R.id.nav_reinos)
            toolbar.title = "Reinos Libres"
        }

        // Listener del menú lateral
        navigationView.setNavigationItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.nav_reinos -> {
                    toolbar.title = "Reinos Libres"
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.atlasFragmentContainer, ReinosLibresFragment())
                        .setReorderingAllowed(true)
                        .commit()
                }
                R.id.nav_mordor -> {
                    toolbar.title = "Mapa de Mordor"
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.atlasFragmentContainer, MordorFragment())
                        .setReorderingAllowed(true)
                        .commit()
                }
            }
            drawerLayout.closeDrawers()
            true
        }

        // Interceptar el botón Atrás para cerrar el menú lateral si está abierto
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START)
                } else {
                    isEnabled = false
                    onBackPressedDispatcher.onBackPressed()
                }
            }
        })
    }
}
