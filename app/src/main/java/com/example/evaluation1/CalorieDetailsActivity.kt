package com.example.evaluation1

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.evaluation1.databinding.ActivityCalorieDetailsBinding
import com.example.evaruation1.Calorie

class CalorieDetailsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCalorieDetailsBinding

    private var calorie: Calorie? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityCalorieDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        calorie = intent.getSerializableExtra("calorie") as Calorie

        binding.genderRes.text = calorie?.gender
        binding.weightRes.text = calorie?.weight + "lbs"
        binding.heightFtRes.text = calorie?.height_ft + "Ft"
        binding.heightInRes.text = calorie?.height_in + "In"
        binding.ageRes.text = calorie?.age
        binding.alRes.text = calorie?.al

        if (calorie?.gender == "Male") {
            val bmr = (10 * calorie?.weight!!.toInt() / 2.205) + (15.875 * ((12 * calorie?.height_ft!!.toInt()) + calorie?.height_in!!.toInt())) - (5 * calorie?.age!!.toInt()) + 5
            binding.bmrRes.text = bmr.toString()
            when (calorie?.al) {
                "Sedentary" -> binding.tdeeRes.text = (bmr.toInt() * 1.2).toString()
                "Lightly Active" -> binding.tdeeRes.text = (bmr.toInt() * 1.375).toString()
                "Moderately Active" -> binding.tdeeRes.text = (bmr.toInt() * 1.55).toString()
                "Very Active" -> binding.tdeeRes.text = (bmr.toInt() * 1.725).toString()
                "Super Active" -> binding.tdeeRes.text = (bmr.toInt() * 1.9).toString()
            }
        } else {
            val bmr = (10 * calorie?.weight!!.toInt() / 2.205) + (15.875 * ((12 * calorie?.height_ft!!.toInt()) + calorie?.height_in!!.toInt())) - (5 * calorie?.age!!.toInt()) - 161
            binding.bmrRes.text = bmr.toString()
            when (calorie?.al) {
                "Sedentary" -> binding.tdeeRes.text = (bmr.toInt() * 1.2).toString()
                "Lightly Active" -> binding.tdeeRes.text = (bmr.toInt() * 1.375).toString()
                "Moderately Active" -> binding.tdeeRes.text = (bmr.toInt() * 1.55).toString()
                "Very Active" -> binding.tdeeRes.text = (bmr.toInt() * 1.725).toString()
                "Super Active" -> binding.tdeeRes.text = (bmr.toInt() * 1.9).toString()
            }
        }



    }
}