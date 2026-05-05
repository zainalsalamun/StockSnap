package com.stocksnap.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.IosShare
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.stocksnap.app.ui.components.MetricCard
import com.stocksnap.app.ui.components.PrimaryActionButton
import com.stocksnap.app.ui.components.SecondaryActionButton
import com.stocksnap.app.ui.components.StockTopBar
import com.stocksnap.app.ui.theme.StockBackground
import com.stocksnap.app.ui.theme.StockBlue
import com.stocksnap.app.ui.theme.StockGreen
import com.stocksnap.app.ui.theme.StockMuted
import com.stocksnap.app.ui.theme.StockText

@Composable
fun ExportScreen(
    totalItems: Int,
    totalProducts: Int,
    onBackClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(StockBackground)
    ) {
        StockTopBar(title = "Export", onBackClick = onBackClick)
        Column(modifier = Modifier.padding(18.dp)) {
            Text(
                text = "Inventory siap diexport",
                style = MaterialTheme.typography.headlineSmall,
                color = StockText
            )
            Text(
                text = "CSV berisi nama produk, barcode, qty, dan timestamp update.",
                style = MaterialTheme.typography.bodyLarge,
                color = StockMuted
            )

            Spacer(modifier = Modifier.height(18.dp))
            MetricCard(
                label = "$totalProducts produk, $totalItems item",
                value = ".CSV",
                icon = Icons.Rounded.Description,
                tint = StockGreen
            )
            Spacer(modifier = Modifier.height(18.dp))
            PrimaryActionButton(
                text = "Export CSV",
                icon = Icons.Rounded.Description,
                onClick = {}
            )
            Spacer(modifier = Modifier.height(12.dp))
            SecondaryActionButton(
                text = "Share File",
                icon = Icons.Rounded.IosShare,
                onClick = {}
            )
        }
    }
}
