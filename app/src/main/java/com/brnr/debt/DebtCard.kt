package com.brnr.debt

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.BiasAlignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


@Composable
fun debtCard(debt: DebtModel){
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(Icons.Default.AccountCircle, contentDescription = null)
        Spacer(modifier = Modifier.width(10.dp))
        Column() {
            Text(debt.fullName)
            Text("${debt.amout} uzs")
        }
    }
    HorizontalDivider()
}
@Preview(showBackground = true)
@Composable
fun PreviewDebtCard(){
    debtCard(debt = DebtModel(

    ))
}