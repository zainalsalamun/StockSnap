package com.stocksnap.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Save
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.text.KeyboardOptions
import com.stocksnap.app.data.local.ProductEntity
import com.stocksnap.app.data.local.ScanHistoryEntity
import com.stocksnap.app.ui.components.PrimaryActionButton
import com.stocksnap.app.ui.components.SecondaryActionButton
import com.stocksnap.app.ui.components.StockTopBar
import com.stocksnap.app.ui.theme.StockBackground
import com.stocksnap.app.ui.theme.StockLine
import com.stocksnap.app.ui.theme.StockMuted
import com.stocksnap.app.ui.theme.StockSurface
import com.stocksnap.app.ui.theme.StockText
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun DetailScreen(
    product: ProductEntity?,
    history: List<ScanHistoryEntity>,
    onBackClick: () -> Unit,
    onSaveClick: (name: String, quantity: Int) -> Unit,
    onDeleteClick: () -> Unit
) {
    var name by remember { mutableStateOf("") }
    var quantity by remember { mutableStateOf("") }

    LaunchedEffect(product?.id) {
        name = product?.name.orEmpty()
        quantity = product?.quantity?.toString().orEmpty()
    }

    if (product == null) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(StockBackground)
        ) {
            StockTopBar(title = "Detail Produk", onBackClick = onBackClick)
            Column(modifier = Modifier.padding(horizontal = 18.dp)) {
                EmptyProductDetail()
            }
        }
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(StockBackground)
    ) {
        StockTopBar(title = "Detail Produk", onBackClick = onBackClick)

        Column(modifier = Modifier.padding(horizontal = 18.dp)) {
            Text(text = product.barcode, style = MaterialTheme.typography.titleLarge, color = StockText)
            Text(
                text = "Terakhir diupdate ${formatTimestamp(product.updatedAt)}",
                style = MaterialTheme.typography.bodyMedium,
                color = StockMuted
            )

            Spacer(modifier = Modifier.height(18.dp))
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Nama produk") },
                singleLine = true
            )
            Spacer(modifier = Modifier.height(12.dp))
            OutlinedTextField(
                value = quantity,
                onValueChange = { quantity = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Qty") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            Spacer(modifier = Modifier.height(16.dp))
            PrimaryActionButton(
                text = "Simpan Perubahan",
                icon = Icons.Rounded.Save,
                onClick = {
                    onSaveClick(name, quantity.toIntOrNull() ?: product.quantity)
                }
            )
            Spacer(modifier = Modifier.height(10.dp))
            SecondaryActionButton(
                text = "Delete Produk",
                icon = Icons.Rounded.Delete,
                onClick = onDeleteClick
            )

            Spacer(modifier = Modifier.height(22.dp))
            Text(
                text = "History Scan",
                style = MaterialTheme.typography.titleMedium,
                color = StockText
            )
            Spacer(modifier = Modifier.height(10.dp))
            if (history.isEmpty()) {
                Text(
                    text = "Belum ada history scan.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = StockMuted
                )
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(history.size) { index ->
                        val historyItem = history[index]
                        HistoryRow(
                            time = formatTimestamp(historyItem.scannedAt),
                            qty = "+${historyItem.quantityAdded}"
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun EmptyProductDetail() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(StockSurface)
            .border(1.dp, StockLine, RoundedCornerShape(8.dp))
            .padding(18.dp)
    ) {
        Text(
            text = "Produk tidak ditemukan",
            style = MaterialTheme.typography.titleMedium,
            color = StockText
        )
        Text(
            text = "Produk mungkin sudah dihapus dari database lokal.",
            style = MaterialTheme.typography.bodyMedium,
            color = StockMuted
        )
    }
}

private fun formatTimestamp(timestamp: Long): String {
    val formatter = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale("id", "ID"))
    return formatter.format(Date(timestamp))
}

@Composable
private fun HistoryRow(time: String, qty: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(StockSurface)
            .border(1.dp, StockLine, RoundedCornerShape(8.dp))
            .padding(14.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = time, color = StockText)
        Text(text = qty, color = StockText, fontWeight = FontWeight.Bold)
    }
}
