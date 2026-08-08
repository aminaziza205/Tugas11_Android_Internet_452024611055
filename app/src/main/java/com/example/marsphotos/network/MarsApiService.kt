package com.example.marsphotos.network

import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.GET

private const val BASE_URL =
    "https://android-kotlin-fun-mars-server.appspot.com/"

/**
 * Moshi builder untuk konversi JSON <-> objek Kotlin.
 */
private val moshi = Moshi.Builder()
    .add(KotlinJsonAdapterFactory())
    .build()

/**
 * Instance Retrofit yang menggunakan MoshiConverterFactory untuk
 * melakukan parsing JSON secara otomatis.
 */
private val retrofit = Retrofit.Builder()
    .addConverterFactory(MoshiConverterFactory.create(moshi))
    .baseUrl(BASE_URL)
    .build()

/**
 * Interface yang mendefinisikan bagaimana Retrofit berkomunikasi dengan
 * web service menggunakan HTTP request.
 * Semua fungsi bersifat `suspend` agar bisa dipanggil di dalam Coroutine
 * (viewModelScope) tanpa memblokir UI thread.
 */
interface MarsApiService {
    @GET("photos")
    suspend fun getPhotos(): List<MarsPhoto>
}

/**
 * Singleton object untuk mengakses object Retrofit service.
 */
object MarsApi {
    val retrofitService: MarsApiService by lazy {
        retrofit.create(MarsApiService::class.java)
    }
}
