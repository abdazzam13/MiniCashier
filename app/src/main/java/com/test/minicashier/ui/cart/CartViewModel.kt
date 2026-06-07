package com.test.minicashier.ui.cart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.test.minicashier.data.local.CartEntity
import com.test.minicashier.data.repository.CartRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CartViewModel @Inject constructor(
    private val cartRepository: CartRepository
) : ViewModel() {

    val cartItems: StateFlow<List<CartEntity>> = cartRepository.getAllItems()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val totalPrice: StateFlow<Double> = cartItems
        .map { items -> items.sumOf { it.price * it.quantity } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), 0.0)

    val totalItems: StateFlow<Int> = cartItems
        .map { items -> items.sumOf { it.quantity } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), 0)

    private val _checkoutSnapshot = MutableStateFlow<List<CartEntity>>(emptyList())
    val checkoutSnapshot: StateFlow<List<CartEntity>> = _checkoutSnapshot.asStateFlow()

    fun increase(item: CartEntity) {
        viewModelScope.launch {
            cartRepository.updateQuantity(item, item.quantity + 1)
        }
    }

    fun decrease(item: CartEntity) {
        viewModelScope.launch {
            cartRepository.updateQuantity(item, item.quantity - 1)
        }
    }

    fun delete(item: CartEntity) {
        viewModelScope.launch {
            cartRepository.delete(item)
        }
    }

    fun prepareCheckout(onReady: (snapshot: List<CartEntity>, total: Double) -> Unit) {
        viewModelScope.launch {
            val snapshot = cartRepository.getSnapshot()
            val total = snapshot.sumOf { it.price * it.quantity }
            _checkoutSnapshot.value = snapshot
            onReady(snapshot, total)
        }
    }

    fun clearCart() {
        viewModelScope.launch {
            cartRepository.clearAll()
        }
    }
}
