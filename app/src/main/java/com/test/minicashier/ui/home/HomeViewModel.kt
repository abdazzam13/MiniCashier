package com.test.minicashier.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.test.minicashier.data.repository.CartRepository
import com.test.minicashier.data.repository.ProductRepository
import com.test.minicashier.model.Product
import com.test.minicashier.model.User
import com.test.minicashier.utils.Resource
import com.test.minicashier.utils.SharedPrefsManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val productRepository: ProductRepository,
    private val cartRepository: CartRepository,
    private val prefsManager: SharedPrefsManager
) : ViewModel() {

    val username: String get() = prefsManager.getUsername() ?: ""

    private val _products = MutableStateFlow<Resource<List<Product>>>(Resource.Loading)
    val products: StateFlow<Resource<List<Product>>> = _products.asStateFlow()

    private val _categories = MutableStateFlow<Resource<List<String>>>(Resource.Loading)
    val categories: StateFlow<Resource<List<String>>> = _categories.asStateFlow()

    private val _selectedCategory = MutableStateFlow("All")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    private val _userProfile = MutableStateFlow<Resource<User>>(Resource.Loading)
    val userProfile: StateFlow<Resource<User>> = _userProfile.asStateFlow()

    val cartCount: Flow<Int> = cartRepository.getCartCount()

    init {
        loadInitialData()
        loadUserProfile()
    }

    fun logout() {
        prefsManager.clearAll()
    }

    fun loadUserProfile() {
        val username = prefsManager.getUsername()
        if (username != null) {
            viewModelScope.launch {
                _userProfile.value = Resource.Loading
                _userProfile.value = productRepository.getUserProfile(username)
            }
        }
    }

    fun loadInitialData() {
        viewModelScope.launch {
            _products.value = Resource.Loading
            _products.value = productRepository.getProducts()
        }
        viewModelScope.launch {
            _categories.value = Resource.Loading
            _categories.value = productRepository.getCategories()
        }
    }

    fun selectCategory(category: String) {
        _selectedCategory.value = category
        viewModelScope.launch {
            _products.value = Resource.Loading
            _products.value = if (category == "All") {
                productRepository.getProducts()
            } else {
                productRepository.getProductsByCategory(category)
            }
        }
    }
}
