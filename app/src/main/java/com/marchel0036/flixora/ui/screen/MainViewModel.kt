package com.marchel0036.flixora.ui.screen

import android.graphics.Bitmap
import android.util.Base64
import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.marchel0036.flixora.model.Movie
import com.marchel0036.flixora.network.ApiStatus
import com.marchel0036.flixora.network.MovieApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import java.io.ByteArrayOutputStream

class MainViewModel : ViewModel() {

    var data = mutableStateOf(emptyList<Movie>())
        private set

    var status = MutableStateFlow(ApiStatus.LOADING)
        private set

    var errorMessage = mutableStateOf<String?>(null)
        private set

    fun retrieveData(userId: String) {
        viewModelScope.launch(Dispatchers.IO) {
            status.value = ApiStatus.LOADING
            try {
                val allData = MovieApi.service.getmovie()
                data.value = allData.filter {
                    it.userId == userId
                }
                status.value = ApiStatus.SUCCESS
            } catch (e: Exception) {

                Log.e("API_ERROR", "Error", e)

                status.value = ApiStatus.FAILED

            }
        }
    }

    fun saveData(userId: String, nama: String, genre: String, bitmap: Bitmap) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val base64Image = bitmap.toBase64()
                val movie = Movie (
                    nama = nama,
                    genre = genre,
                    imageId = base64Image,
                    userId = userId
                )
                MovieApi.service.postmovie(movie)
                retrieveData(userId)
            } catch (e: Exception) {
                errorMessage.value = e.message
            }
        }
    }

    fun updateData(
        userId: String,
        id: String,
        nama: String,
        genre: String,
        imageId: String
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            try {

                val movie = Movie(
                    id = id,
                    nama = nama,
                    genre = genre,
                    imageId = imageId,
                    userId = userId
                )

                MovieApi.service.updateMovie(
                    id,
                    movie
                )

                retrieveData(userId)

            } catch (e: Exception) {
                errorMessage.value = e.message
            }
        }
    }

    fun deleteData(userId: String, id: String) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                MovieApi.service.deleteMovie(id)
                retrieveData(userId)
            } catch (e: Exception) {
                errorMessage.value = e.message
            }
        }
    }

    private fun Bitmap.toBase64(): String {
        val resizedBitmap = scaleDown(360)
        val stream = ByteArrayOutputStream()
        resizedBitmap.compress(
            Bitmap.CompressFormat.JPEG,
            30,
            stream
        )
        val bytes = stream.toByteArray()

        return Base64.encodeToString(
            bytes,
            Base64.NO_WRAP
        )
    }

    private fun Bitmap.scaleDown(maxDimension: Int): Bitmap {
        val ratio = Math.min(
            maxDimension.toFloat() / width,
            maxDimension.toFloat() / height
        )
        if (ratio >= 1.0f) return this

        val newWidth = Math.round(ratio * width)
        val newHeight = Math.round(ratio * height)

        return Bitmap.createScaledBitmap(this, newWidth, newHeight, true)
    }

    fun clearMessage() { errorMessage.value = null }
}