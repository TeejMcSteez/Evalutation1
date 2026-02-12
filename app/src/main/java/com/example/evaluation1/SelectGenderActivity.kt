package com.example.evaluation1

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.evaluation1.databinding.ActivitySelectGenderBinding

class SelectGenderActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySelectGenderBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySelectGenderBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.genderCancel.setOnClickListener {
            setResult(RESULT_CANCELED)
            finish()
        }
        binding.genderSubmit.setOnClickListener {
            val gender = binding.selectGenderRadioGroup.checkedRadioButtonId
            var genderVal = ""
            when (gender) {
                binding.femaleRadioButton.id -> genderVal = "Female"
                binding.maleRadioButton.id -> genderVal = "Male"
            }
            if (genderVal.isBlank()) {
                Toast.makeText(this, "No input selected please select a gender", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            val intent = Intent(this, MainActivity::class.java)
            intent.putExtra("gender", genderVal)
            setResult(RESULT_OK, intent)
            finish()
        }
    }
}