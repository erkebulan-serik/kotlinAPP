package com.example.practice2mvvm.model

/**
 * Состояние экрана.
 * UI должен просто отображать эти поля.
 */
data class UiState(
    val resultText: String = "",
    val historyText: String = "",
    val errorText: String = "",
    val isValid: Boolean = false
)
