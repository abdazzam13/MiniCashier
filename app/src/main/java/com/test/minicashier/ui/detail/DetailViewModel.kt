package com.test.minicashier.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.test.minicashier.data.repository.CartRepository
import com.test.minicashier.data.repository.ProductRepository
import com.test.minicashier.model.Product
import com.test.minicashier.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val productRepository: ProductRepository,
    private val cartRepository: CartRepository
) : ViewModel() {

    private val _product = MutableStateFlow<Resource<Product>>(Resource.Loading)
    val product: StateFlow<Resource<Product>> = _product.asStateFlow()

    private val _addedToCart = MutableStateFlow<Boolean?>(null)
    val addedToCart: StateFlow<Boolean?> = _addedToCart.asStateFlow()

    val cartCount: Flow<Int> = cartRepository.getCartCount()

    fun loadProduct(id: Int) {
        viewModelScope.launch {
            _product.value = Resource.Loading
            _product.value = productRepository.getProductById(id)
        }
    }

    fun addToCart(product: Product) {
        viewModelScope.launch {
            cartRepository.addOrUpdate(product)
            _addedToCart.value = true
        }
    }

    fun resetAddedToCart() {
        _addedToCart.value = null
    }
}
