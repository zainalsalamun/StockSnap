package com.stocksnap.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.CenterFocusStrong
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.stocksnap.app.data.local.ProductEntity
import com.stocksnap.app.ui.components.PrimaryActionButton
import com.stocksnap.app.ui.components.StatusPill
import com.stocksnap.app.ui.components.StockTopBar
import com.stocksnap.app.ui.theme.StockBackground
import com.stocksnap.app.ui.theme.StockBlue
import com.stocksnap.app.ui.theme.StockGreen
import com.stocksnap.app.ui.theme.StockLine
import com.stocksnap.app.ui.theme.StockMuted
import com.stocksnap.app.ui.theme.StockSurface
import com.stocksnap.app.ui.theme.StockText

@Composable
fun ScanScreen(
    existingProduct: ProductEntity?,
    onBackClick: () -> Unit,
    onSaveClick: (name: String, quantity: Int) -> Unit
) {
    var productName by remember(existingProduct) {
        mutableStateOf(existingProduct?.name ?: "")
    }
    var quantity by remember { mutableIntStateOf(1) }
    val barcode = existingProduct?.barcode ?: "8992772199124"
    val duplicateMessage = if (existingProduct == null) {
        "Produk baru akan ditambahkan"
    } else {
        "Duplikat ditemukan, qty akan ditambah"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(StockText)
    ) {
        StockTopBar(title = "Scan Barang", onBackClick = onBackClick)

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(18.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    modifier = Modifier
                        .size(230.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .border(2.dp, StockGreen, RoundedCornerShape(8.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.CenterFocusStrong,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(92.dp)
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
                StatusPill(text = "Barcode terdeteksi", color = StockGreen)
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(topStart = 18.dp, topEnd = 18.dp))
                .background(StockSurface)
                .padding(18.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Rounded.CheckCircle,
                    contentDescription = null,
                    tint = StockGreen
                )
                Spacer(modifier = Modifier.size(10.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = barcode,
                        style = MaterialTheme.typography.titleLarge,
                        color = StockText
                    )
                    Text(
                        text = duplicateMessage,
                        style = MaterialTheme.typography.bodyMedium,
                        color = StockMuted
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = productName,
                onValueChange = { productName = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Nama produk") },
                singleLine = true
            )
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(StockBackground)
                    .border(1.dp, StockLine, RoundedCornerShape(8.dp))
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Qty", color = StockText, fontWeight = FontWeight.SemiBold)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { if (quantity > 1) quantity-- }) {
                        Icon(Icons.Rounded.Remove, contentDescription = "Kurangi")
                    }
                    Text(
                        text = quantity.toString(),
                        style = MaterialTheme.typography.titleLarge,
                        color = StockBlue
                    )
                    IconButton(onClick = { quantity++ }) {
                        Icon(Icons.Rounded.Add, contentDescription = "Tambah")
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            PrimaryActionButton(
                text = "Simpan",
                icon = Icons.Rounded.CheckCircle,
                onClick = { onSaveClick(productName, quantity) }
            )
        }
    }
}
