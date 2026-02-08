package com.example.appview

import android.content.Intent
import android.app.Activity
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.appview.databinding.ActivityInicioBinding

class InicioActivity : AppCompatActivity() {

    private lateinit var binding: ActivityInicioBinding

    // Registrar el launcher para obtener resultados de ContactoActivity
    private val contactoLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val data = result.data
            // Recuperar datos devueltos
            val nombre = data?.getStringExtra("NOMBRE")
            val email = data?.getStringExtra("EMAIL")
            val mensaje = data?.getStringExtra("MENSAJE")
            
            // Mostrar los datos en el TextView
            binding.tvResultadoContacto.text = "Último contacto recibido:\nNombre: $nombre\nEmail: $email\nMensaje: $mensaje"
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Configurar View Binding
        binding = ActivityInicioBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Recuperar y mostrar el nombre de usuario
        val usuario = intent.getStringExtra("USUARIO")
        binding.tvBienvenida.text = "Bienvenido, $usuario"

        // Navegación a Contacto esperando resultado
        binding.btnContacto.setOnClickListener {
            val intent = Intent(this, ContactoActivity::class.java)
            contactoLauncher.launch(intent)
        }

        // Navegación simple a Sobre Nosotros
        binding.btnSobreNosotros.setOnClickListener {
            val intent = Intent(this, SobreNosotrosActivity::class.java)
            startActivity(intent)
        }

        // Navegación simple a Localización
        binding.btnLocalizacion.setOnClickListener {
            val intent = Intent(this, LocalizacionActivity::class.java)
            startActivity(intent)
        }
    }
}
