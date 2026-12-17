package com.brnr.debt

import androidx.compose.runtime.State
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.WhileSubscribed
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class DebtViewModel(private val dao: DebtDao) : ViewModel() {
    val debtList: StateFlow<List<DebtModel>> = dao.getAllDebts().stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000), emptyList()
    )
    fun addDebt(debt: DebtModel) {
        viewModelScope.launch {
            dao.addDebt(debt)
        }
    }
}