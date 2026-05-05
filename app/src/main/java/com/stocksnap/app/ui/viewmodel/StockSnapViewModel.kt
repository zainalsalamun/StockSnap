package com.stocksnap.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.stocksnap.app.data.local.ProductEntity
import com.stocksnap.app.data.local.ScanHistoryEntity
import com.stocksnap.app.data.repository.InventoryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.ExperimentalCoroutinesApi

data class HomeUiState(
    val totalItems: Int = 0,
    val totalProducts: Int = 0
)

data class InventoryUiState(
    val products: List<ProductEntity> = emptyList(),
    val searchQuery: String = "",
    val sortByName: Boolean = false
) {
    val filteredProducts: List<ProductEntity>
        get() {
            val query = searchQuery.trim()
            if (query.isBlank()) return products
            return products.filter { product ->
                product.name.contains(query, ignoreCase = true) ||
                    product.barcode.contains(query, ignoreCase = true)
            }
        }
}

@OptIn(ExperimentalCoroutinesApi::class)
class StockSnapViewModel(
    private val repository: InventoryRepository
) : ViewModel() {
    private val searchQuery = MutableStateFlow("")
    private val sortByName = MutableStateFlow(false)
    private val selectedProductId = MutableStateFlow<Long?>(null)

    val homeUiState: StateFlow<HomeUiState> = combine(
        repository.observeTotalItems(),
        repository.observeTotalProducts()
    ) { totalItems, totalProducts ->
        HomeUiState(totalItems = totalItems, totalProducts = totalProducts)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = HomeUiState()
    )

    val inventoryUiState: StateFlow<InventoryUiState> = sortByName
        .flatMapLatest { sortByName ->
            repository.observeProducts(sortByName)
        }
        .combine(searchQuery) { products, query ->
            InventoryUiState(
                products = products,
                searchQuery = query,
                sortByName = sortByName.value
            )
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = InventoryUiState()
        )

    val selectedProduct: StateFlow<ProductEntity?> = selectedProductId
        .flatMapLatest { productId ->
            if (productId == null) {
                flowOf(null)
            } else {
                repository.observeProduct(productId)
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = null
        )

    val selectedHistory: StateFlow<List<ScanHistoryEntity>> = selectedProductId
        .flatMapLatest { productId ->
            if (productId == null) {
                flowOf(emptyList())
            } else {
                repository.observeHistory(productId)
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    fun setSearchQuery(query: String) {
        searchQuery.value = query
    }

    fun setSortByName(enabled: Boolean) {
        sortByName.value = enabled
    }

    fun selectProduct(productId: Long) {
        selectedProductId.value = productId
    }

    fun saveScan(
        barcode: String,
        name: String,
        quantity: Int,
        onSaved: () -> Unit
    ) {
        viewModelScope.launch {
            repository.saveScan(
                barcode = barcode,
                name = name,
                quantityAdded = quantity.coerceAtLeast(1)
            )
            onSaved()
        }
    }

    fun updateSelectedProduct(name: String, quantity: Int, onSaved: () -> Unit) {
        val product = selectedProduct.value ?: return
        viewModelScope.launch {
            repository.updateProduct(
                product = product,
                name = name,
                quantity = quantity.coerceAtLeast(0)
            )
            onSaved()
        }
    }

    fun deleteSelectedProduct(onDeleted: () -> Unit) {
        val product = selectedProduct.value ?: return
        viewModelScope.launch {
            repository.deleteProduct(product)
            onDeleted()
        }
    }

    class Factory(
        private val repository: InventoryRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(StockSnapViewModel::class.java)) {
                return StockSnapViewModel(repository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
