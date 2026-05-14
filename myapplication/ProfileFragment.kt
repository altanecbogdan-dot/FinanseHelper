package com.example.myapplication


import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import com.example.myapplication.databinding.FragmentProfileBinding // ИЗМЕНИТЕ ПАКЕТ

class ProfileFragment : Fragment() {
    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        updateUI()

        binding.btnTopUp.setOnClickListener {
            showTopUpDialog()
        }
        binding.btnLogout.setOnClickListener {
            val sharedPref = requireActivity().getSharedPreferences("FinanceApp", Context.MODE_PRIVATE)
            // Меняем статус на "не в сети"
            sharedPref.edit().putBoolean("isLoggedIn", false).apply()

            // Переходим на экран входа и очищаем историю
            val intent = Intent(requireContext(), LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }
    }

    private fun updateUI() {
        val sharedPref = requireActivity().getSharedPreferences("FinanceApp", Context.MODE_PRIVATE)
        val name = sharedPref.getString("firstName", "")
        val surname = sharedPref.getString("lastName", "")
        val balance = sharedPref.getFloat("balance", 0f)

        binding.tvFullName.text = "$name $surname"
        binding.tvBalance.text = "$balance ₽"
    }

    private fun showTopUpDialog() {
        val builder = AlertDialog.Builder(requireContext())
        builder.setTitle("Пополнение счета")
        val input = EditText(requireContext())
        input.inputType = InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_FLAG_DECIMAL
        input.hint = "Сумма в ₽"
        builder.setView(input)

        builder.setPositiveButton("Пополнить") { _, _ ->
            val amountStr = input.text.toString()
            if (amountStr.isNotEmpty()) {
                val sharedPref = requireActivity().getSharedPreferences("FinanceApp", Context.MODE_PRIVATE)
                val currentBalance = sharedPref.getFloat("balance", 0f)
                sharedPref.edit().putFloat("balance", currentBalance + amountStr.toFloat()).apply()
                updateUI()
            }
        }
        builder.setNegativeButton("Отмена", null)
        builder.show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}