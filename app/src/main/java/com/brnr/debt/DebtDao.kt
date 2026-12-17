package com.brnr.debt

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface DebtDao {
    @Query("SELECT * FROM Debts")
    fun getAllDebts(): Flow<List<DebtModel>>

    @Insert
    suspend fun addDebt(debt: DebtModel)
}