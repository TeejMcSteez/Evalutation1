package com.example.evaluation1

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.evaluation1.databinding.ActivitySelectHeightBinding

class SelectHeightActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySelectHeightBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySelectHeightBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.heightSubmit.setOnClickListener {
            val height_in = binding.heightInputIn.text.toString()
            val height_ft = binding.heightInputFt.text.toString()

            if (height_in.isBlank() || height_ft.isBlank()) {
                Toast.makeText(this, "Invalid Input", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            val intent = Intent(this, MainActivity::class.java)
            intent.putExtra("height_in", height_in)
                .putExtra("height_ft", height_ft)
            setResult(RESULT_OK, intent)
            finish()
        }

        binding.heightCancel.setOnClickListener {
            setResult(RESULT_CANCELED)
            finish()
        }
    }
}