package com.minova.presentation.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.minova.presentation.screens.home.components.CategoryGrid
import com.minova.presentation.screens.home.components.SectionTitle
import com.minova.presentation.screens.home.components.SummaryCard
import com.minova.presentation.screens.home.components.TransactionItem

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
            .verticalScroll(scrollState),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        SummaryCard(income = 1200, expense = 500, modifier = Modifier.fillMaxWidth())

        CategoryGrid(items = remember { List(15) { "Cat ${it + 1}" } }, modifier = Modifier.fillMaxWidth())

        SectionTitle(title = "Recent Transactions", actionText = "See all", onActionClick = {})

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            TransactionItem(title = "Grocery", subtitle = "Walmart", amount = -54.25, modifier = Modifier.fillMaxWidth())
            TransactionItem(title = "Salary", subtitle = "Company Inc.", amount = 1200.00, modifier = Modifier.fillMaxWidth())
            TransactionItem(title = "Electricity Bill", subtitle = "Monthly bill", amount = -75.0, modifier = Modifier.fillMaxWidth())
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            HomeScreen()
        }
    }
}
