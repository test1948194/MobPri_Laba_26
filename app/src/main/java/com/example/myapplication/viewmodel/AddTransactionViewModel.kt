package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.model.Transaction
import com.example.myapplication.data.model.TransactionType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AddTransactionViewModel : ViewModel() {

    private val _isSaving = MutableStateFlow(false)
    val isSaving: StateFlow<Boolean> = _isSaving

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun saveTransaction(
        title: String,
        amount: Double,
        type: TransactionType,
        category: String,
        description: String,
        onSuccess: () -> Unit
    ) {
        viewModelScope.launch {
            _isSaving.value = true
            if (title.isBlank()) {
                _error.value = "Введите название"
                _isSaving.value = false
                return@launch
            }

            if (amount <= 0) {
                _error.value = "Введите корректную сумму"
                _isSaving.value = false
                return@launch
            }

            kotlinx.coroutines.delay(500)
            _isSaving.value = false
            onSuccess()
        }
    }

    fun clearError() {
        _error.value = null
    }
}