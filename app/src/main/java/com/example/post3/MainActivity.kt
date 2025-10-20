
package com.example.post3

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

//private val Unit.btn_submit: Int
//private val Unit.et_email: Int
//private val Unit.et_age: Int
//private val Unit.et_username: Int
//private val Unit.et_full_name: Int

class MainActivity : AppCompatActivity() {

    @SuppressLint("WrongViewCast", "MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etFullName: EditText = findViewById(R.id.et_full_name)
        val etUsername: EditText = findViewById(R.id.username)
        val etAge: EditText = findViewById(R.id.age)
        val etEmail: EditText = findViewById(R.id.email)
        val rgGender: RadioGroup = findViewById(R.id.tv_result_gender)
        val etPassword: EditText = findViewById(R.id.password)
        val etConfirmPassword: EditText = findViewById(R.id.confirm_password)
        val btnSubmit: Button = findViewById(R.id.btn_submit)

        btnSubmit.setOnClickListener {

            val fullName = etFullName.text.toString().trim()
            val username = etUsername.text.toString().trim()
            val age = etAge.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString()
            val confirmPassword = etConfirmPassword.text.toString()

            val selectedGenderId = rgGender.checkedRadioButtonId
            val gender: String = if (selectedGenderId != -1) {
                findViewById<RadioButton>(selectedGenderId).text.toString()
            } else {
                ""
            }
            if (fullName.isEmpty() || username.isEmpty() || age.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty() || gender.isEmpty()) {
                Toast.makeText(this, "Semua kolom harus diisi!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (password != confirmPassword) {
                Toast.makeText(this, "Password dan Konfirmasi Password tidak cocok!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val intent = Intent(this, ResultActivity::class.java).apply {
                putExtra("FULL_NAME", fullName)
                putExtra("USERNAME", username)
                putExtra("AGE", age)
                putExtra("EMAIL", email)
                putExtra("GENDER", gender)
            }
            startActivity(intent)
        }
    }
}