package com.example.piscinecam.ui.data

import com.example.piscinecam.ui.model.Camera

object CameraRepository {

    private val cameras = mutableListOf<Camera>()

    fun addCamera(camera: Camera) {
        cameras.add(camera)
    }

    fun getCameras(): List<Camera> {
        return cameras
    }
}


