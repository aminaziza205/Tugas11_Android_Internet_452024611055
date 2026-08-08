# Tugas 11 — Android Development: Connect to the Internet

## 1. Identitas
- **Nama**: Akhmad Amin Azizaa
- **NIM**: 452024611055
- **Kelas**: A1

## 2. Deskripsi Aplikasi
Aplikasi **Mars Photos** ini menampilkan daftar foto permukaan planet Mars yang diambil
secara *real-time* dari RESTful Web Service (`https://android-kotlin-fun-mars-server.appspot.com/photos`).

Fitur yang diimplementasikan:
- Permission `INTERNET` dan `ACCESS_NETWORK_STATE` di `AndroidManifest.xml`.
- **Retrofit** sebagai HTTP client untuk memanggil endpoint `@GET("photos")` secara `suspend fun`.
- **Moshi** (`@JsonClass(generateAdapter = true)`) untuk parsing JSON response menjadi data class `MarsPhoto` secara otomatis.
- **Kotlin Coroutines** (`viewModelScope.launch`) agar proses request berjalan asinkron tanpa memblokir UI thread.
- **Glide** dengan `@BindingAdapter` kustom (`app:imageUrl`) untuk memuat gambar dari URL, lengkap dengan `placeholder` (saat loading) dan gambar `error` (saat koneksi gagal/gambar tidak bisa dimuat).



## 3. Normal Permission vs Dangerous Permission

Dari sudut pandang interaksi pengguna (runtime prompt), Android membagi izin (permission) menjadi beberapa level proteksi, dua di antaranya yang paling umum adalah:

**Normal Permission** (contoh: `INTERNET`, `ACCESS_NETWORK_STATE`)
- Diberikan secara **otomatis oleh sistem** pada saat aplikasi diinstal, selama izin tersebut sudah dideklarasikan di `AndroidManifest.xml`.
- **Tidak memunculkan dialog/prompt** kepada pengguna saat aplikasi berjalan (runtime), karena dianggap berisiko rendah terhadap privasi dan keamanan pengguna.
- Pengguna tidak perlu menyetujui apa pun secara eksplisit; aplikasi langsung bisa menggunakan izin ini begitu terpasang.

**Dangerous Permission** (contoh: `CAMERA`, `ACCESS_FINE_LOCATION`, `READ_CONTACTS`, `RECORD_AUDIO`)
- Selain dideklarasikan di manifest, aplikasi **wajib meminta izin secara eksplisit saat runtime** (saat fitur terkait pertama kali digunakan), biasanya lewat `ActivityResultContracts.RequestPermission()`.
- Sistem akan **menampilkan dialog prompt** kepada pengguna berisi pilihan *Allow* / *Deny* (dan sejak Android 11 ada opsi *Only this time*), karena izin ini berpotensi mengakses data/sensor sensitif yang menyangkut privasi pengguna.
- Pengguna memiliki kontrol penuh — bisa menolak izin, dan aplikasi harus menangani skenario ketika izin ditolak (misalnya menonaktifkan fitur terkait atau menampilkan penjelasan tambahan).

**Kesimpulan**: perbedaan utamanya terletak pada *tingkat kontrol dan keterlibatan pengguna*. Normal permission bersifat "transparan" bagi pengguna karena risikonya rendah, sedangkan dangerous permission mengharuskan persetujuan eksplisit dari pengguna setiap kali aplikasi hendak mengakses sumber daya yang berisiko terhadap privasi/keamanan.

## 4. Struktur Proyek Singkat
```
app/src/main/java/com/example/marsphotos/
├── MainActivity.kt                  # Activity utama, observe LiveData uiState
├── network/
│   ├── MarsApiService.kt            # Interface Retrofit + Moshi converter
│   └── MarsPhoto.kt                 # Data class (@JsonClass generateAdapter)
└── ui/
    ├── OverviewViewModel.kt         # viewModelScope.launch untuk network call
    └── PhotoGridAdapter.kt          # RecyclerView Adapter + @BindingAdapter Glide
```


