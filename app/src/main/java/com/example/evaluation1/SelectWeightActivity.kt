package com.example.evaluation1

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.evaluation1.databinding.ActivitySelectWeightBinding

class SelectWeightActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySelectWeightBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySelectWeightBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.weightSubmit.setOnClickListener {
            val weight = binding.weightInput.text.toString()
            if (weight.isBlank()) {
                Toast.makeText(this, "Invalid input!", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            intent = Intent(this, MainActivity::class.java)
            intent.putExtra("weight", weight)
            setResult(RESULT_OK, intent)
            finish()
        }
        binding.weightCancel.setOnClickListener {
            setResult(RESULT_CANCELED)
            finish()
        }
    }
}