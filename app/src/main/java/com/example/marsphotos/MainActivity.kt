package com.example.marsphotos

import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.GridLayoutManager
import com.example.marsphotos.databinding.ActivityMainBinding
import com.example.marsphotos.ui.MarsUiState
import com.example.marsphotos.ui.OverviewViewModel
import com.example.marsphotos.ui.PhotoGridAdapter

class MainActivity : AppCompatActivity() {

    // ViewModel dibuat menggunakan delegate `by viewModels()` bawaan AndroidX,
    // sehingga selamat dari perubahan konfigurasi (rotasi layar, dll).
    private val viewModel: OverviewViewModel by viewModels()

    private lateinit var binding: ActivityMainBinding
    private val adapter = PhotoGridAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_main)

        binding.photosGrid.layoutManager = GridLayoutManager(this, 2)
        binding.photosGrid.adapter = adapter

        // Mengamati perubahan state dari ViewModel (hasil network request
        // yang dijalankan secara asinkron via viewModelScope.launch).
        viewModel.uiState.observe(this) { state ->
            when (state) {
                is MarsUiState.Loading -> showLoading()
                is MarsUiState.Success -> showSuccess(state)
                is MarsUiState.Error -> showError()
            }
        }
    }

    private fun showLoading() {
        binding.statusLoadingWheel.visibility = View.VISIBLE
        binding.statusImage.visibility = View.GONE
        binding.photosGrid.visibility = View.GONE
    }

    private fun showSuccess(state: MarsUiState.Success) {
        binding.statusLoadingWheel.visibility = View.GONE
        binding.statusImage.visibility = View.GONE
        binding.photosGrid.visibility = View.VISIBLE
        adapter.submitList(state.photos)
    }

    private fun showError() {
        binding.statusLoadingWheel.visibility = View.GONE
        binding.photosGrid.visibility = View.GONE
        binding.statusImage.visibility = View.VISIBLE
    }
}
