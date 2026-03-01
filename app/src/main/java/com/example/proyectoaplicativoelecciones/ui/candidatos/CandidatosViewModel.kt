package com.example.proyectoaplicativoelecciones.ui.candidatos

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyectoaplicativoelecciones.data.api.RetrofitClient
import com.example.proyectoaplicativoelecciones.data.model.CandidatoResponse
import kotlinx.coroutines.launch

class CandidatosViewModel : ViewModel() {

    private val _candidatos = MutableLiveData<List<CandidatoResponse>>()
    val candidatos: LiveData<List<CandidatoResponse>> get() = _candidatos

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> get() = _isLoading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> get() = _error

    fun fetchCandidatos() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val response = RetrofitClient.candidatosApi.getCandidatos()
                _candidatos.value = response
            } catch (e: Exception) {
                _error.value = "Error al cargar candidatos: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }
}