package com.geeks.rickmortyapp.data.base

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

open class BaseViewModel<T> : ViewModel() {

    protected val _data = MutableStateFlow<T?>(null)
    val data: StateFlow<T?> = _data

    protected val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    protected val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    protected fun safeLaunch(block: suspend () -> T) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                _data.value = block()
            } catch (e: Exception) {
                _error.value = e.message ?: "Ошибка"
            } finally {
                _isLoading.value = false
            }
        }
    }
}
