package com.juanma.futbolapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth


class LoginActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        auth = FirebaseAuth.getInstance()

        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        btnLogin.setOnClickListener {
            val email = etEmail.text.toString()
            val pass = etPassword.text.toString()

            if (email.isNotEmpty() && pass.isNotEmpty()) {
                if (pass.length < 6) {
                    Toast.makeText(this, "La contraseña debe tener 6 caracteres", Toast.LENGTH_SHORT).show()
                } else {
                    loginOrRegister(email, pass)
                }
            } else {
                Toast.makeText(this, "Por favor, rellena los campos", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun loginOrRegister(email: String, pass: String) {
        // 1. Intentamos INICIAR SESIÓN
        auth.signInWithEmailAndPassword(email, pass)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    // Login correcto -> Vamos a la app
                    irAPantallaPrincipal()
                } else {
                    // 2. Si falla el login, intentamos REGISTRAR al usuario automáticamente
                    // (Esto es un truco para hacer la práctica más rápida)
                    auth.createUserWithEmailAndPassword(email, pass)
                        .addOnCompleteListener(this) { taskRegistro ->
                            if (taskRegistro.isSuccessful) {
                                Toast.makeText(this, "¡Cuenta creada! Entrando...", Toast.LENGTH_SHORT).show()
                                irAPantallaPrincipal()
                            } else {
                                Toast.makeText(this, "Error: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
                            }
                        }
                }
            }
    }

    private fun irAPantallaPrincipal() {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish() // Cerramos el login para que no se pueda volver atrás
    }
}