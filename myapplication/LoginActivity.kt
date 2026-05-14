package com.example.myapplication

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.databinding.ActivityLoginBinding // <--- ПОМЕНЯЙТЕ ПАКЕТ

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val sharedPref = getSharedPreferences("FinanceApp", Context.MODE_PRIVATE)

        // Если пользователь уже вошел в систему, сразу кидаем его в главное меню
        if (sharedPref.getBoolean("isLoggedIn", false)) {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
            return
        }

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Кнопка ВХОД
        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString()
            val password = binding.etPassword.text.toString()

            // Достаем сохраненные при регистрации данные
            val savedEmail = sharedPref.getString("email", "")
            val savedPassword = sharedPref.getString("password", "")

            if (email.isNotEmpty() && password.isNotEmpty()) {
                if (email == savedEmail && password == savedPassword) {
                    // Пароль верный! Запоминаем, что мы вошли
                    sharedPref.edit().putBoolean("isLoggedIn", true).apply()
                    startActivity(Intent(this, MainActivity::class.java))
                    finish()
                } else {
                    Toast.makeText(this, "Неверный логин или пароль!", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Введите данные", Toast.LENGTH_SHORT).show()
            }
        }

        // Кнопка перехода на экран регистрации
        binding.tvGoToRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }
}