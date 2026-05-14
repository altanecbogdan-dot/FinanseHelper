package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.myapplication.databinding.FragmentSavingsBinding // <--- ВАШ ПАКЕТ
import kotlin.math.ceil

class SavingsFragment : Fragment() {
    private var _binding: FragmentSavingsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentSavingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.btnCalculate.setOnClickListener {
            val goalStr = binding.etGoalAmount.text.toString()
            val monthlyStr = binding.etMonthlySave.text.toString()

            if (goalStr.isNotEmpty() && monthlyStr.isNotEmpty()) {
                val goal = goalStr.toFloat()
                val monthly = monthlyStr.toFloat()

                if (monthly > 0) {
                    // Считаем количество месяцев (округляем в большую сторону)
                    val months = ceil(goal / monthly).toInt()

                    // Вычисляем годы и месяцы для красивого вывода
                    val years = months / 12
                    val remainMonths = months % 12

                    var resultText = "Вы накопите эту сумму через:\n"
                    if (years > 0) resultText += "$years лет "
                    if (remainMonths > 0) resultText += "$remainMonths мес."
                    if (years == 0 && remainMonths == 0) resultText += "меньше месяца!"

                    binding.tvResult.text = resultText
                } else {
                    Toast.makeText(requireContext(), "Сумма в месяц должна быть больше 0", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(requireContext(), "Заполните оба поля", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}