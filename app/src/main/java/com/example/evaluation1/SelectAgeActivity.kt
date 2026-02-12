package com.example.evaluation1

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.evaluation1.databinding.ActivitySelectAgeBinding

class SelectAgeActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySelectAgeBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySelectAgeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.ageSubmit.setOnClickListener {
            val age = binding.ageInput.text.toString()
            if (age.isBlank()) {
                Toast.makeText(this, "Invalid Input!", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            val intent = Intent(this, MainActivity::class.java)
            intent.putExtra("age", age)
            setResult(RESULT_OK, intent)
            finish()
        }

        binding.ageCancel.setOnClickListener {
            setResult(RESULT_CANCELED)
            finish()
        }
    }
}