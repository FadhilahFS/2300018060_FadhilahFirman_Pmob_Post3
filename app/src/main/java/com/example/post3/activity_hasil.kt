package com.example.post3

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_hasil)

        val fullName = intent.getStringExtra("FULL_NAME")
        val username = intent.getStringExtra("USERNAME")
        val age = intent.getStringExtra("AGE")
        val email = intent.getStringExtra("EMAIL")
        val gender = intent.getStringExtra("GENDER")

        val tvFullNameValue: TextView = findViewById(R.id.tv_result_full_name)
        val tvUsernameValue: TextView = findViewById(R.id.tv_result_username)
        val tvAgeValue: TextView = findViewById(R.id.tv_result_age)
        val tvEmailValue: TextView = findViewById(R.id.tv_result_email)
        val tvGenderValue: TextView = findViewById(R.id.tv_result_gender)

        tvFullNameValue.text = fullName
        tvUsernameValue.text = username
        tvAgeValue.text = age
        tvEmailValue.text = email
        tvGenderValue.text = gender
    }
}