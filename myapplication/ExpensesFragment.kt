package com.example.myapplication

import android.content.Context
import android.os.Bundle
import android.text.InputType
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import com.example.myapplication.databinding.FragmentExpensesBinding // ИЗМЕНИТЕ ПАКЕТ

class ExpensesFragment : Fragment() {
    private var _binding: FragmentExpensesBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentExpensesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        updateUI()

        binding.btnFood.setOnClickListener { showAddExpenseDialog("Еда", "food") }
        binding.btnWater.setOnClickListener { showAddExpenseDialog("Вода", "water") }
        binding.btnClothes.setOnClickListener { showAddExpenseDialog("Одежда", "clothes") }
        binding.btnTransport.setOnClickListener { showAddExpenseDialog("Транспорт", "transport") }
        binding.btnMobile.setOnClickListener { showAddExpenseDialog("Сотовая связь", "mobile") }
    }

    private fun showAddExpenseDialog(categoryName: String, categoryKey: String) {
        val builder = AlertDialog.Builder(requireContext())
        builder.setTitle("Трата: $categoryName")
        val input = EditText(requireContext())
        input.inputType = InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_FLAG_DECIMAL
        input.hint = "Сумма в ₽"
        builder.setView(input)

        builder.setPositiveButton("Списать") { _, _ ->
            val amountStr = input.text.toString()
            if (amountStr.isNotEmpty()) {
                val amount = amountStr.toFloat()
                val sharedPref = requireActivity().getSharedPreferences("FinanceApp", Context.MODE_PRIVATE)
                val currentBalance = sharedPref.getFloat("balance", 0f)

                if (currentBalance >= amount) {
                    // Списываем деньги
                    val currentCategoryTotal = sharedPref.getFloat(categoryKey, 0f)
                    sharedPref.edit()
                        .putFloat("balance", currentBalance - amount)
                        .putFloat(categoryKey, currentCategoryTotal + amount)
                        .apply()
                    updateUI()
                } else {
                    Toast.makeText(requireContext(), "Недостаточно средств на балансе!", Toast.LENGTH_LONG).show()
                }
            }
        }
        builder.setNegativeButton("Отмена", null)
        builder.show()
    }

    private fun updateUI() {
        val sharedPref = requireActivity().getSharedPreferences("FinanceApp", Context.MODE_PRIVATE)
        val balance = sharedPref.getFloat("balance", 0f)
        val food = sharedPref.getFloat("food", 0f)
        val water = sharedPref.getFloat("water", 0f)
        val clothes = sharedPref.getFloat("clothes", 0f)
        val transport = sharedPref.getFloat("transport", 0f)
        val mobile = sharedPref.getFloat("mobile", 0f)

        val totalSpent = food + water + clothes + transport + mobile

        binding.tvBalance.text = "Доступно: $balance ₽"
        binding.tvTotalSpent.text = "Всего потрачено: $totalSpent ₽"

        binding.btnFood.text = "Еда: $food ₽"
        binding.btnWater.text = "Вода: $water ₽"
        binding.btnClothes.text = "Одежда: $clothes ₽"
        binding.btnTransport.text = "Транспорт: $transport ₽"
        binding.btnMobile.text = "Сотовая связь: $mobile ₽"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}