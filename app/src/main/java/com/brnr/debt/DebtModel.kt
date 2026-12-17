package com.brnr.debt

import android.R
import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "Debts")
data class DebtModel(
    val id: Int,
    val fullName: String,
    //Men qarizdarman or he is.
    val owesMe: Boolean,
    val amout: Double,
    val note: String? = null,
    val date: String

)
