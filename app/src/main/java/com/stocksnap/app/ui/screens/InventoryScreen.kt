package com.stocksnap.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.IosShare
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.stocksnap.app.data.local.ProductEntity
import com.stocksnap.app.ui.components.StockTopBar
import com.stocksnap.app.ui.theme.StockBackground
import com.stocksnap.app.ui.theme.StockBlue
import com.stocksnap.app.ui.theme.StockLine
import com.stocksnap.app.ui.theme.StockMuted
import com.stocksnap.app.ui.theme.StockSurface
import com.stocksnap.app.ui.theme.StockText
import com.stocksnap.app.ui.viewmodel.InventoryUiState

@Composable
fun InventoryScreen(
    uiState: InventoryUiState,
    onBackClick: () -> Unit,
    onSearchChange: (String) -> Unit,
    onSortChange: (Boolean) -> Unit,
    onItemClick: (ProductEntity) -> Unit,
    onExportClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(StockBackground)
    ) {
        StockTopBar(
            title = "Inventory",
            onBackClick = onBackClick,
            action = {
                IconButton(onClick = onExportClick) {
                    Icon(
                        imageVector = Icons.Rounded.IosShare,
                        contentDescription = "Export CSV",
                        tint = StockText
                    )
                }
            }
        )

        Column(modifier = Modifier.padding(horizontal = 18.dp)) {
            OutlinedTextField(
                value = uiState.searchQuery,
                onValueChange = onSearchChange,
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = {
                    Icon(Icons.Rounded.Search, contentDescription = null)
                },
                label = { Text("Cari produk atau barcode") },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = !uiState.sortByName,
                    onClick = { onSortChange(false) },
                    label = { Text("Terbaru") }
                )
                FilterChip(
                    selected = uiState.sortByName,
                    onClick = { onSortChange(true) },
                    label = { Text("Nama") }
                )
            }

            Spacer(modifier = Modifier.height(10.dp))
            if (uiState.filteredProducts.isEmpty()) {
                EmptyInventoryMessage()
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(
                        items = uiState.filteredProducts,
                        key = { product -> product.id }
                    ) { product ->
                        InventoryItem(
                            product = product,
                            onClick = { onItemClick(product) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun InventoryItem(
    product: ProductEntity,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(StockSurface)
            .border(1.dp, StockLine, RoundedCornerShape(8.dp))
            .clickable(onClick = onClick)
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = product.name,
                style = MaterialTheme.typography.titleMedium,
                color = StockText
            )
            Text(
                text = "Barcode: ${product.barcode}",
                style = MaterialTheme.typography.bodyMedium,
                color = StockMuted
            )
        }
        Text(
            text = "Qty: ${product.quantity}",
            color = StockBlue,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun EmptyInventoryMessage() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(StockSurface)
            .border(1.dp, StockLine, RoundedCornerShape(8.dp))
            .padding(18.dp)
    ) {
        Text(
            text = "Inventory masih kosong",
            style = MaterialTheme.typography.titleMedium,
            color = StockText
        )
        Text(
            text = "Scan barang pertama untuk menyimpan produk ke database lokal.",
            style = MaterialTheme.typography.bodyMedium,
            color = StockMuted
        )
    }
}
