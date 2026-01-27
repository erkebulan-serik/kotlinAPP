package com.example.practice2mvvm.ui

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.practice2mvvm.databinding.ActivityMainBinding
import com.example.practice2mvvm.viewmodel.MainViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Наблюдаем за состоянием и обновляем UI
        viewModel.state.observe(this) { uiState ->
            binding.resultText.text = uiState.resultText
            binding.errorText.text = uiState.errorText
            binding.historyText.text = uiState.historyText
        }

        // Кнопка: передаём ввод во ViewModel
        binding.calcButton.setOnClickListener {
            val amount = binding.amountInput.text?.toString().orEmpty()
            val discount = binding.discountInput.text?.toString().orEmpty()
            viewModel.calculate(amount, discount)
        }
    }
}
