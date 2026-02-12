package com.example.evaluation1

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.evaluation1.databinding.ActivityMainBinding
import com.example.evaruation1.Calorie

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private var calorie: Calorie = Calorie("N/A", "N/A", "", "N/A", "", "N/A")

    private var genderLauncher: ActivityResultLauncher<Intent> = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) {
            result -> if (result.resultCode == RESULT_OK && result.data != null) {
                calorie.gender = result.data!!.getStringExtra("gender").toString()
                updateUI()
            }
    }
    private var weightLauncher: ActivityResultLauncher<Intent> = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) {
            result -> if (result.resultCode == RESULT_OK && result.data != null) {
                calorie.weight = result.data!!.getStringExtra("weight").toString()
                updateUI()
        }
    }
    private var heightLauncher: ActivityResultLauncher<Intent> = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) {
            result -> if (result.resultCode == RESULT_OK && result.data != null) {
                calorie.height_in = result.data!!.getStringExtra("height_in").toString()
                calorie.height_ft = result.data!!.getStringExtra("height_ft").toString()
                updateUI()
        }
    }
    private var ageLauncher: ActivityResultLauncher<Intent> = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) {
            result -> if (result.resultCode == RESULT_OK && result.data != null) {
                calorie.age = result.data!!.getStringExtra("age").toString()
                updateUI()
    }
    }
    private var alLauncher: ActivityResultLauncher<Intent> = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) {
            result -> if (result.resultCode == RESULT_OK && result.data != null) {
                calorie.al = result.data!!.getStringExtra("al").toString()
                updateUI()
    }
    }
    private fun updateUI() {
        binding.genderVal.text = calorie.gender
        if (calorie.weight != "N/A") {
            binding.weightVal.text = calorie.weight + " lbs"
        } else {
            binding.weightVal.text = "N/A"
        }
        if (calorie.height_ft != "N/A" && calorie.height_ft.isNotBlank()) {
            binding.heightValFt.text = calorie.height_ft + "Ft"
        } else {
            binding .heightValFt.text = calorie.height_ft
        }
        if (calorie.height_in.isNotBlank()) {
            binding.heightValIn.text = calorie.height_in + "In"
        } else {
            binding.heightValIn.text = calorie.height_in
        }
        if (calorie.age.isNotBlank()) {
            binding.ageVal.text = calorie.age.toString()
        } else {
            binding.ageVal.text = "N/A"
        }
        binding.alVal.text = calorie.al
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        updateUI()
        binding.selectGenderButton.setOnClickListener {
            genderLauncher.launch(Intent(this, SelectGenderActivity::class.java))
        }
        binding.selectWeightButton.setOnClickListener {
            weightLauncher.launch(Intent(this, SelectWeightActivity::class.java))
        }
        binding.selectHeightButton.setOnClickListener {
            heightLauncher.launch(Intent(this, SelectHeightActivity::class.java))
        }
        binding.selectAgeButton.setOnClickListener {
            ageLauncher.launch(Intent(this, SelectAgeActivity::class.java))
        }
        binding.selectActivityLevelButton.setOnClickListener {
            alLauncher.launch(Intent(this, SelectActivityLevel::class.java))
        }
        binding.submitButton.setOnClickListener {
            if (calorie.age.isBlank() ||
                calorie.weight.isBlank() ||
                calorie.height_ft == "N/A" ||
                calorie.height_in.isBlank() ||
                calorie.gender == "N/A" ||
                calorie.al == "N/A"
                ) {
                Toast.makeText(this, "Not all field are completed!", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            val intent = Intent(this, CalorieDetailsActivity::class.java)
            intent.putExtra("calorie", calorie)
            startActivity(intent)
        }
    }
}