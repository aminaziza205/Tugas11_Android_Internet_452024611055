package com.example.marsphotos.ui

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.marsphotos.network.MarsApi
import com.example.marsphotos.network.MarsPhoto
import kotlinx.coroutines.launch

/**
 * Merepresentasikan 3 kemungkinan state UI: Loading, Success, dan Error.
 */
sealed interface MarsUiState {
    object Loading : MarsUiState
    data class Success(val photos: List<MarsPhoto>) : MarsUiState
    data class Error(val message: String) : MarsUiState
}

class OverviewViewModel : ViewModel() {

    private val _uiState = MutableLiveData<MarsUiState>(MarsUiState.Loading)
    val uiState: LiveData<MarsUiState> = _uiState

    init {
        getMarsPhotos()
    }

    /**
     * Mengambil daftar foto Mars dari MarsApi Retrofit service dan
     * memperbarui state UI.
     * Dipanggil di dalam viewModelScope.launch { } agar berjalan secara
     * asinkron menggunakan Kotlin Coroutines dan otomatis dibatalkan
     * saat ViewModel di-clear, sehingga tidak memblokir UI thread.
     */
    private fun getMarsPhotos() {
        viewModelScope.launch {
            _uiState.value = MarsUiState.Loading
            try {
                val listResult = MarsApi.retrofitService.getPhotos()
                _uiState.value = MarsUiState.Success(listResult)
            } catch (e: Exception) {
                Log.e("OverviewViewModel", "Gagal mengambil data: ${e.message}")
                _uiState.value = MarsUiState.Error(e.message ?: "Terjadi kesalahan")
            }
        }
    }
}
