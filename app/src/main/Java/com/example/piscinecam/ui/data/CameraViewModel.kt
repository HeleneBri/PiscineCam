package com.example.piscinecam.data

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CameraViewModel(
    private val cameraDao: CameraDao
) : ViewModel() {

    val cameras = cameraDao.getAllCameras()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(), emptyList())

    fun addCamera(camera: Camera) {
        viewModelScope.launch {
            cameraDao.insertCamera(camera)
        }
    }

    fun deleteCamera(camera: Camera) {
        viewModelScope.launch {
            cameraDao.deleteCamera(camera)
        }
    }

    // 🔥 NETTOYAGE DES CAMÉRAS VIDES
    fun cleanEmptyCameras() {
        viewModelScope.launch {
            cameraDao.deleteEmptyCameras()
        }
    }
}
