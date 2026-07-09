package com.example.piscinecam.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface CameraDao {

    @Query("SELECT * FROM cameras")
    fun getAllCameras(): Flow<List<Camera>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCamera(camera: Camera)

    @Delete
    suspend fun deleteCamera(camera: Camera)

    // 🔥 SUPPRIME TOUTES LES CAMÉRAS VIDES
    @Query("DELETE FROM cameras WHERE name = '' OR ip = ''")
    suspend fun deleteEmptyCameras()
}
