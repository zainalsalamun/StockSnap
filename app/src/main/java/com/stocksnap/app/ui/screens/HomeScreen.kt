package com.stocksnap.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Inventory2
import androidx.compose.material.icons.rounded.IosShare
import androidx.compose.material.icons.rounded.QrCodeScanner
import androidx.compose.material.icons.rounded.Warehouse
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.stocksnap.app.ui.components.MetricCard
import com.stocksnap.app.ui.components.PrimaryActionButton
import com.stocksnap.app.ui.components.SecondaryActionButton
import com.stocksnap.app.ui.components.StatusPill
import com.stocksnap.app.ui.theme.StockBackground
import com.stocksnap.app.ui.theme.StockBlue
import com.stocksnap.app.ui.theme.StockGreen
import com.stocksnap.app.ui.theme.StockMuted
import com.stocksnap.app.ui.theme.StockText

@Composable
fun HomeScreen(
    totalItems: Int,
    totalProducts: Int,
    onScanClick: () -> Unit,
    onInventoryClick: () -> Unit,
    onExportClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(StockBackground)
            .padding(18.dp),
        verticalArrangement = Arrangement.Center
    ) {
        StatusPill(text = "Gudang aktif", color = StockGreen)
        Spacer(modifier = Modifier.height(14.dp))
        Text(
            text = "StockSnap",
            style = MaterialTheme.typography.headlineLarge,
            color = StockText
        )
        Text(
            text = "Scan. Simpan. Selesai.",
            style = MaterialTheme.typography.bodyLarge,
            color = StockMuted
        )
        Spacer(modifier = Modifier.height(28.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            MetricCard(
                label = "Total item",
                value = totalItems.toString(),
                icon = Icons.Rounded.Inventory2,
                tint = StockBlue,
                modifier = Modifier.weight(1f)
            )
            MetricCard(
                label = "Total produk",
                value = totalProducts.toString(),
                icon = Icons.Rounded.Warehouse,
                tint = StockGreen,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(28.dp))
        PrimaryActionButton(
            text = "Scan Barang",
            icon = Icons.Rounded.QrCodeScanner,
            onClick = onScanClick
        )
        Spacer(modifier = Modifier.height(12.dp))
        SecondaryActionButton(
            text = "Lihat Inventory",
            icon = Icons.Rounded.Inventory2,
            onClick = onInventoryClick
        )
        Spacer(modifier = Modifier.height(12.dp))
        SecondaryActionButton(
            text = "Export CSV",
            icon = Icons.Rounded.IosShare,
            onClick = onExportClick
        )
    }
}
