package com.example.myshop.ui.data

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class AuthViewModel : ViewModel() {
    var email by mutableStateOf("")
    var password by mutableStateOf("")
    var phoneNumber by mutableStateOf("")
    var isLoading by mutableStateOf(false)
    var errorMessage by mutableStateOf<String?>(null)
    var isSuccess by mutableStateOf(false)

    fun login() {
        if (email.isBlank() || password.isBlank() || phoneNumber.isBlank()) {
            errorMessage = "All fields are required"
            return
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            errorMessage = "Please enter a valid email address"
            return
        }

        if (phoneNumber.length < 10) {
            errorMessage = "Please enter a valid phone number"
            return
        }

        isLoading = true
        errorMessage = null

        // Simulate a login delay
        // In a real app, you would call an API or Firebase here
        android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({
            // For demo purposes, we accept any login that passes validation
            // Or you can keep the specific admin check:
            // if (email == "admin@example.com" && password == "admin123")
            
            isSuccess = true
            isLoading = false
        }, 1500)
    }

    fun logout() {
        email = ""
        password = ""
        isSuccess = false
    }

    fun clearError() {
        errorMessage = null
    }
}
