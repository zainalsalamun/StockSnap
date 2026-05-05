package com.stocksnap.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.stocksnap.app.data.local.StockSnapDatabase
import com.stocksnap.app.data.repository.InventoryRepository
import com.stocksnap.app.ui.screens.DetailScreen
import com.stocksnap.app.ui.screens.ExportScreen
import com.stocksnap.app.ui.screens.HomeScreen
import com.stocksnap.app.ui.screens.InventoryScreen
import com.stocksnap.app.ui.screens.ScanScreen
import com.stocksnap.app.ui.theme.StockSnapTheme
import com.stocksnap.app.ui.viewmodel.StockSnapViewModel

class MainActivity : ComponentActivity() {
    private val repository by lazy {
        InventoryRepository(
            StockSnapDatabase.getInstance(applicationContext).inventoryDao()
        )
    }

    private val stockSnapViewModel: StockSnapViewModel by viewModels {
        StockSnapViewModel.Factory(repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            StockSnapTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    StockSnapApp(viewModel = stockSnapViewModel)
                }
            }
        }
    }
}

private enum class AppScreen {
    Home,
    Scan,
    Inventory,
    Detail,
    Export
}

@Composable
private fun StockSnapApp(viewModel: StockSnapViewModel) {
    var currentScreen by rememberSaveable { mutableStateOf(AppScreen.Home) }
    val homeUiState by viewModel.homeUiState.collectAsState()
    val inventoryUiState by viewModel.inventoryUiState.collectAsState()
    val selectedProduct by viewModel.selectedProduct.collectAsState()
    val selectedHistory by viewModel.selectedHistory.collectAsState()

    when (currentScreen) {
        AppScreen.Home -> HomeScreen(
            totalItems = homeUiState.totalItems,
            totalProducts = homeUiState.totalProducts,
            onScanClick = { currentScreen = AppScreen.Scan },
            onInventoryClick = { currentScreen = AppScreen.Inventory },
            onExportClick = { currentScreen = AppScreen.Export }
        )

        AppScreen.Scan -> ScanScreen(
            existingProduct = inventoryUiState.products.firstOrNull { it.barcode == ScanScreenDefaultBarcode },
            onBackClick = { currentScreen = AppScreen.Home },
            onSaveClick = { name, quantity ->
                viewModel.saveScan(
                    barcode = ScanScreenDefaultBarcode,
                    name = name,
                    quantity = quantity,
                    onSaved = { currentScreen = AppScreen.Inventory }
                )
            }
        )

        AppScreen.Inventory -> InventoryScreen(
            uiState = inventoryUiState,
            onBackClick = { currentScreen = AppScreen.Home },
            onSearchChange = viewModel::setSearchQuery,
            onSortChange = viewModel::setSortByName,
            onItemClick = { product ->
                viewModel.selectProduct(product.id)
                currentScreen = AppScreen.Detail
            },
            onExportClick = { currentScreen = AppScreen.Export }
        )

        AppScreen.Detail -> DetailScreen(
            product = selectedProduct,
            history = selectedHistory,
            onBackClick = { currentScreen = AppScreen.Inventory },
            onSaveClick = { name, quantity ->
                viewModel.updateSelectedProduct(
                    name = name,
                    quantity = quantity,
                    onSaved = { currentScreen = AppScreen.Inventory }
                )
            },
            onDeleteClick = {
                viewModel.deleteSelectedProduct(
                    onDeleted = { currentScreen = AppScreen.Inventory }
                )
            }
        )

        AppScreen.Export -> ExportScreen(
            totalItems = homeUiState.totalItems,
            totalProducts = homeUiState.totalProducts,
            onBackClick = { currentScreen = AppScreen.Home }
        )
    }
}

private const val ScanScreenDefaultBarcode = "8992772199124"
