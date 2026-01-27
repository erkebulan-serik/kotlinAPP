package com.example.practice2mvvm.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.practice2mvvm.model.UiState

class MainViewModel : ViewModel() {

    private val history = mutableListOf<String>()

    private val _state = MutableLiveData(UiState())
    val state: LiveData<UiState> = _state

    fun calculate(amountStr: String, discountStr: String) {
        val amountRaw = amountStr.trim()
        val discountRaw = discountStr.trim()

        // 1) Пустые поля
        if (amountRaw.isEmpty() || discountRaw.isEmpty()) {
            _state.value = UiState(
                resultText = "",
                historyText = buildHistoryText(),
                errorText = "Заполните оба поля.",
                isValid = false
            )
            return
        }

        // 2) Парсинг
        val amount = amountRaw.toDoubleOrNull()
        val discount = discountRaw.toDoubleOrNull()

        if (amount == null || discount == null) {
            _state.value = UiState(
                resultText = "",
                historyText = buildHistoryText(),
                errorText = "Введите корректные числа.",
                isValid = false
            )
            return
        }

        // 3) Отрицательные
        if (amount < 0.0 || discount < 0.0) {
            _state.value = UiState(
                resultText = "",
                historyText = buildHistoryText(),
                errorText = "Числа не могут быть отрицательными.",
                isValid = false
            )
            return
        }

        // 4) Диапазон скидки
        if (discount > 90.0) {
            _state.value = UiState(
                resultText = "",
                historyText = buildHistoryText(),
                errorText = "Скидка должна быть в диапазоне 0–90%.",
                isValid = false
            )
            return
        }

        // 5) Расчёт
        val result = amount - (amount * discount / 100.0)

        // 6) История (последние 5)
        val record =
            "${"%.2f".format(amount)} тг, скидка ${"%.0f".format(discount)}% → ${"%.2f".format(result)} тг"
        history.add(0, record)
        if (history.size > 5) {
            history.removeAt(history.size - 1)
        }

        // 7) Обновляем состояние
        _state.value = UiState(
            resultText = "Итоговая сумма: ${"%.2f".format(result)}",
            historyText = buildHistoryText(),
            errorText = "",
            isValid = true
        )
    }

    private fun buildHistoryText(): String {
        return if (history.isEmpty()) {
            "История: (пока пусто)"
        } else {
            "История:\n" + history.joinToString("\n")
        }
    }
}
