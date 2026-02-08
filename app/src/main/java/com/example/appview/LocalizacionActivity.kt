package com.example.appview

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.appview.databinding.ActivityLocalizacionBinding

class LocalizacionActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLocalizacionBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Configurar View Binding
        binding = ActivityLocalizacionBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnVolver.setOnClickListener {
            finish()
        }
    }
}
