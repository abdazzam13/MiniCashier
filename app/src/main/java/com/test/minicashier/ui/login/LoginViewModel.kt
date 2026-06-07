package com.test.minicashier.ui.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.test.minicashier.data.repository.ProductRepository
import com.test.minicashier.utils.Resource
import com.test.minicashier.utils.SharedPrefsManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val repository: ProductRepository,
    private val prefsManager: SharedPrefsManager
) : ViewModel() {

    private val _loginState = MutableStateFlow<Resource<String>?>(null)
    val loginState: StateFlow<Resource<String>?> = _loginState.asStateFlow()

    fun login(username: String, password: String) {
        if (username.isBlank()) {
            _loginState.value = Resource.Error("Username tidak boleh kosong")
            return
        }
        if (password.isBlank()) {
            _loginState.value = Resource.Error("Password tidak boleh kosong")
            return
        }

        viewModelScope.launch {
            _loginState.value = Resource.Loading
            
            val result = repository.login(username.trim(), password.trim())
            when (result) {
                is Resource.Success -> {
                    prefsManager.saveToken(result.data.token)
                    prefsManager.saveUsername(username.trim())
                    _loginState.value = Resource.Success(result.data.token)
                }
                is Resource.Error -> {
                    _loginState.value = Resource.Error(result.message)
                }
                else -> {}
            }
        }
    }

    fun resetState() {
        _loginState.value = null
    }
}
