package com.test.minicashier.ui.payment

import androidx.lifecycle.ViewModel
import com.test.minicashier.data.local.CartEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class PaymentSuccessViewModel @Inject constructor() : ViewModel() {

    private val _items = MutableStateFlow<List<CartEntity>>(emptyList())
    val items: StateFlow<List<CartEntity>> = _items.asStateFlow()

    private val _totalPrice = MutableStateFlow(0.0)
    val totalPrice: StateFlow<Double> = _totalPrice.asStateFlow()

    private val _orderId = MutableStateFlow("")
    val orderId: StateFlow<String> = _orderId.asStateFlow()

    fun init(items: List<CartEntity>, total: Double) {
        _items.value = items
        _totalPrice.value = total
        _orderId.value = "ORD-${System.currentTimeMillis()}"
    }
}
