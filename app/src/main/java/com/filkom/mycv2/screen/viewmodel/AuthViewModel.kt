package com.filkom.mycv2.screen.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.filkom.mycv2.data.UserRepository
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {

    fun daftar(
        nim: String,
        nama: String,
        email: String,
        alamat: String,
        password: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        viewModelScope.launch {
            if (nim.isBlank() || nama.isBlank() || email.isBlank() || password.isBlank()) {
                onError("Semua field wajib diisi")
                return@launch
            }

            UserRepository.saveUser(nim, nama, email, alamat, password)
            onSuccess()
        }
    }

    fun login(
        email: String,
        password: String,
        onSuccess: (Map<String, String>) -> Unit,
        onError: (String) -> Unit
    ) {
        viewModelScope.launch {
            if (UserRepository.validateLogin(email, password)) {
                val user = UserRepository.getUser()
                onSuccess(user)
            } else {
                onError("Email atau password salah")
            }
        }
    }
}
