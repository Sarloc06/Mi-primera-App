package com.example.appview

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.appview.databinding.ActivityContactoBinding

class ContactoActivity : AppCompatActivity() {

    private lateinit var binding: ActivityContactoBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Inflar layout con View Binding
        binding = ActivityContactoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnEnviar.setOnClickListener {
            val nombre = binding.etNombre.text.toString()
            val email = binding.etEmail.text.toString()
            val mensaje = binding.etMensaje.text.toString()

            // Crear intent para devolver datos
            val intent = Intent()
            intent.putExtra("NOMBRE", nombre)
            intent.putExtra("EMAIL", email)
            intent.putExtra("MENSAJE", mensaje)
            
            // Establecer resultado y finalizar
            setResult(Activity.RESULT_OK, intent)
            finish()
        }

        binding.btnVolver.setOnClickListener {
            // Volver a la actividad anterior sin guardar
            finish()
        }
    }
}
