package com.example.myshop.ui.data

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.myshop.ui.models.Patient

class PatientViewModel : ViewModel() {
    var patients by mutableStateOf(listOf<Patient>())
        private set

    var isLoading by mutableStateOf(false)
        private set

    fun addPatient(patient: Patient) {
        patients = patients + patient
    }

    fun removePatient(patient: Patient) {
        patients = patients.filter { it.id != patient.id }
    }
}
