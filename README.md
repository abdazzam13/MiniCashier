# MiniCashier 🛒

MiniCashier adalah aplikasi simulasi kasir modern yang dirancang untuk mengelola daftar produk dan transaksi belanja secara efisien. Aplikasi ini terintegrasi dengan **FakeStoreAPI** untuk mensimulasikan data riil seperti katalog produk, kategori, autentikasi pengguna, dan profil.

## ✨ Fitur Utama

-   **Autentikasi Real-time**: Login terintegrasi langsung dengan API server menggunakan token JWT.
-   **Katalog Produk**: Tampilan grid produk yang menarik dengan informasi harga, rating, dan gambar.
-   **Filter Kategori**: Memudahkan pencarian produk berdasarkan kategori (electronics, jewelery, dll).
-   **Detail Produk**: Informasi mendalam tentang produk beserta deskripsi lengkap.
-   **Manajemen Keranjang (Room)**: Penyimpanan item belanja secara lokal sehingga data tidak hilang saat aplikasi ditutup.
-   **Ringkasan Pesanan (Checkout)**: Bottom sheet interaktif untuk meninjau pesanan sebelum konfirmasi akhir.
-   **Profil Pengguna Dinamis**: Mengambil data pengguna asli dari server (nama lengkap, email, telepon).

## 🛠️ Tech Stack

Aplikasi ini dibangun menggunakan teknologi Android modern:

-   **Bahasa**: [Kotlin](https://kotlinlang.org/)
-   **UI**: [Jetpack Compose](https://developer.android.com/jetpack/compose) (Material 3)
-   **Architecture**: MVVM (Model-View-ViewModel) dengan Clean Architecture principles.
-   **Dependency Injection**: [Hilt](https://developer.android.com/training/dependency-injection/hilt-android)
-   **Networking**: [Retrofit](https://square.github.io/retrofit/) & [OkHttp](https://square.github.io/okhttp/) (dengan User-Agent Interceptor).
-   **Local Database**: [Room Persistence Library](https://developer.android.com/training/data-storage/room)
-   **Image Loading**: [Coil](https://coil-kt.github.io/coil/) (dengan custom ImageLoader caching).
-   **Navigation**: [Compose Navigation](https://developer.android.com/jetpack/compose/navigation)
-   **State Management**: Kotlin Flow & StateFlow.

## 🚀 Alur Aplikasi

1.  **Login**: Pengguna memasukkan kredensial yang valid. Aplikasi melakukan hit API ke `/auth/login`.
2.  **Home**: Setelah login, pengguna diarahkan ke dashboard produk. Data produk dan profil di-fetch secara asynchronous.
3.  **Browse & Filter**: Pengguna dapat memfilter produk berdasarkan kategori melalui *Chips* di bagian atas.
4.  **Detail**: Mengklik kartu produk akan membuka halaman detail untuk melihat deskripsi lengkap.
5.  **Cart**: Item yang ditambahkan akan masuk ke database Room. Pengguna dapat menambah/mengurangi jumlah item atau menghapusnya.
6.  **Checkout**: Menampilkan ringkasan total belanja. Setelah konfirmasi, keranjang akan dikosongkan.
7.  **Profile**: Menampilkan identitas user yang sedang aktif sesuai data dari server.

## ⚙️ Cara Build & Run

### Prasyarat
-   Android Studio (versi terbaru disarankan: Ladybug atau lebih baru).
-   JDK 17 atau yang lebih tinggi.
-   Koneksi Internet (untuk fetch data dari API).

### Langkah-langkah
1.  **Clone Repositori**:
    ```bash
    git clone https://github.com/username/MiniCashier.git
    ```
2.  **Buka Project**: Buka Android Studio, pilih `Open` dan arahkan ke folder `MiniCashier`.
3.  **Sync Gradle**: Tunggu hingga proses Gradle Sync selesai. Pastikan tidak ada error pada tab `Build`.
4.  **Konfigurasi SDK**: Pastikan Anda memiliki Android SDK 35 (atau minimal 24 untuk menjalankan).
5.  **Run**: Klik tombol `Run` (Segitiga Hijau) di toolbar atau tekan `Shift + F10`.

---

> **Catatan**: Informasi akun demo (username/password) tidak disertakan dalam file ini demi alasan keamanan. Harap hubungi pengembang untuk mendapatkan akses kredensial testing.
