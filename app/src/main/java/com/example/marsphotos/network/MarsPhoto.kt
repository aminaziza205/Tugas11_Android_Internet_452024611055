package com.example.marsphotos.network

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * Data class yang merepresentasikan satu item foto dari Mars Web Service.
 * @JsonClass(generateAdapter = true) membuat Moshi meng-generate adapter
 * secara otomatis saat compile time (code generation), sehingga proses
 * parsing JSON -> objek Kotlin berjalan cepat dan aman dari refleksi.
 */
@JsonClass(generateAdapter = true)
data class MarsPhoto(
    val id: String,
    @Json(name = "img_src") val imgSrcUrl: String
)
