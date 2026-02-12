package com.example.evaluation1

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.evaluation1.databinding.ActivitySelectLevelBinding

class SelectActivityLevel : AppCompatActivity() {
    private lateinit var binding: ActivitySelectLevelBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySelectLevelBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.sedentary.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.putExtra("al", "Sedentary")
            setResult(RESULT_OK, intent)
            finish()
        }
        binding.lightlyActive.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.putExtra("al", "Lightly Active")
            setResult(RESULT_OK, intent)
            finish()
        }
        binding.moderateActive.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.putExtra("al", "Moderately Active")
            setResult(RESULT_OK, intent)
            finish()
        }
        binding.veryActive.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.putExtra("al", "Very Active")
            setResult(RESULT_OK, intent)
            finish()
        }
        binding.superActive.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.putExtra("al", "Super Active")
            setResult(RESULT_OK, intent)
            finish()
        }
        binding.alCancel.setOnClickListener {
            setResult(RESULT_CANCELED)
            finish()
        }

    }
}