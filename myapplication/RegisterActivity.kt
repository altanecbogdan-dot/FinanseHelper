package com.example.myapplication

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.databinding.ActivityRegisterBinding // <--- ПОМЕНЯЙТЕ ПАКЕТ

class RegisterActivity : AppCompatActivity() {
    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Кнопка РЕГИСТРАЦИИ
        binding.btnRegister.setOnClickListener {
            val name = binding.etRegName.text.toString()
            val email = binding.etRegEmail.text.toString()
            val password = binding.etRegPassword.text.toString()

            if (name.isNotEmpty() && email.isNotEmpty() && password.isNotEmpty()) {
                val sharedPref = getSharedPreferences("FinanceApp", Context.MODE_PRIVATE)

                // Сохраняем данные пользователя
                sharedPref.edit()
                    .putString("firstName", name)
                    .putString("email", email)
                    .putString("password", password)
                    .putBoolean("isLoggedIn", true) // Сразу входим после регистрации
                    .putFloat("balance", 0f) // Даем стартовый баланс 0
                    .apply()

                Toast.makeText(this, "Регистрация успешна!", Toast.LENGTH_SHORT).show()

                // Переходим в главное меню
                val intent = Intent(this, MainActivity::class.java)
                // Очищаем историю экранов, чтобы нельзя было вернуться назад кнопкой "Назад"
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
            } else {
                Toast.makeText(this, "Заполните все поля!", Toast.LENGTH_SHORT).show()
            }
        }

        // Кнопка "Уже есть аккаунт"
        binding.tvGoToLogin.setOnClickListener {
            finish() // Просто закрываем этот экран, и возвращаемся на экран входа
        }
    }
}