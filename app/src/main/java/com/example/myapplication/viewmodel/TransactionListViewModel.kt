package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.model.Transaction
import com.example.myapplication.data.model.TransactionType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class TransactionListViewModel : ViewModel() {

    private val _transactions = MutableStateFlow<List<Transaction>>(emptyList())
    val transactions: StateFlow<List<Transaction>> = _transactions

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    fun loadTransactions() {
        viewModelScope.launch {
            _isLoading.value = true
            kotlinx.coroutines.delay(500)
            _transactions.value = listOf(
                Transaction(id = "1", title = "Зарплата", amount = 50000.0, type = TransactionType.INCOME, category = "Работа", date = "15.03.2024"),
                Transaction(id = "2", title = "Продукты", amount = 3500.0, type = TransactionType.EXPENSE, category = "Еда", date = "16.03.2024"),
                Transaction(id = "3", title = "Кафе", amount = 1200.0, type = TransactionType.EXPENSE, category = "Развлечения", date = "17.03.2024"),
            )

            _isLoading.value = false
        }
    }

    fun deleteTransaction(transactionId: String, onSuccess: () -> Unit) {
        viewModelScope.launch {
            _isLoading.value = true
            kotlinx.coroutines.delay(500)
            // TODO: удаление будет в 27 работе
            _isLoading.value = false
            onSuccess()
        }
    }

    fun logout(onSuccess: () -> Unit) {
        viewModelScope.launch {
            kotlinx.coroutines.delay(300)
            onSuccess()
        }
    }
}