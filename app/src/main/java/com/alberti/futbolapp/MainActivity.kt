package com.juanma.futbolapp

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.firebase.auth.FirebaseAuth
import com.juanma.futbolapp.R
import kotlin.jvm.java

class MainActivity : AppCompatActivity() {

    private lateinit var listView: ListView
    private lateinit var fabAdd: FloatingActionButton
    private lateinit var adapter: ArrayAdapter<String>

    private val viewModel: FutbolistaViewModel by viewModels()

    private var listaActual: List<Futbolista> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        if (FirebaseAuth.getInstance().currentUser == null) {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
            return
        }

        listView = findViewById(R.id.listView)
        fabAdd = findViewById(R.id.fabAdd)
        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, mutableListOf())
        listView.adapter = adapter

        viewModel.listaFutbolistas.observe(this) { futbolistas ->
            listaActual = futbolistas
            val textos = futbolistas.map { "${it.nombre} ${it.apellido} - ${it.posicion}" }

            adapter.clear()
            adapter.addAll(textos)
            adapter.notifyDataSetChanged()
        }

        viewModel.mensajeError.observe(this) { msg ->
            Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
        }

        viewModel.operacionExitosa.observe(this) {
        }

        viewModel.cargarDatos()

        fabAdd.setOnClickListener {
            val random = (1..99).random()
            val nuevo = Futbolista(
                nombre = "Jugador",
                apellido = "ViewModel $random",
                posicion = "Medio",
                dorsal = random,
                nacionalidad = "ES",
                equipoId = 1
            )
            viewModel.crearJugador(nuevo)
        }

        listView.setOnItemLongClickListener { _, _, position, _ ->
            val idBorrar = listaActual[position].id
            if (idBorrar != null) {
                viewModel.borrarJugador(idBorrar)
                Toast.makeText(this, "Borrando...", Toast.LENGTH_SHORT).show()
            }
            true
        }
    }
}