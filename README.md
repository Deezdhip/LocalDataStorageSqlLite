📱 Local Data Storage SQLite + Room dengan Jetpack Compose

Aplikasi Android sederhana ini dibuat untuk memenuhi tugas praktik penyimpanan data lokal menggunakan SQLite melalui Room, dengan arsitektur MVVM, dan UI menggunakan Jetpack Compose.

Aplikasi ini menggunakan contoh Daftar Tugas (Task) yang memiliki 3 field utama:

title

description

isDone (status selesai/belum)

🚀 Fitur Utama

Menyimpan data tugas ke database lokal menggunakan Room

Menampilkan seluruh data dalam bentuk list (LazyColumn)

Form input sederhana untuk menambah data

Data tampil otomatis setelah disimpan (tanpa reload)

Menggunakan arsitektur MVVM

🏗 Struktur Project (Sama dengan Screenshot)
app/
 ├── manifests/
 │   └── AndroidManifest.xml
 ├── kotlin+java/
 │   └── com.example.localdatastoragesqlite/
 │       ├── data/
 │       │   └── local/
 │       │       ├── dao/
 │       │       │   └── TaskDao.kt
 │       │       ├── database/
 │       │       │   └── TaskDatabase.kt
 │       │       └── entity/
 │       │           └── Task.kt
 │       ├── repository/
 │       │   └── TaskRepository.kt
 │       ├── ui/
 │       │   └── MainActivity.kt
 │       └── viewmodel/
 │           └── TaskViewModel.kt
 ├── res/
 │   ├── drawable/
 │   ├── mipmap/
 │   └── values/
 │       ├── colors.xml
 │       ├── strings.xml
 │       └── themes.xml
 └── Gradle Scripts

🗄 1. Entity, Dao, dan Database
Entity – Task.kt

Memuat struktur tabel tasks.

Dao – TaskDao.kt

Berisi:

getAllTasks() → mengambil semua data

insertTask() → menambah data

Database – TaskDatabase.kt

Menghubungkan Entity dan Dao menggunakan Room.

📚 2. Repository

TaskRepository bertugas menjadi penghubung antara ViewModel dan Dao.
Menjamin agar ViewModel tidak berhubungan langsung dengan database.

🧠 3. ViewModel

TaskViewModel berfungsi untuk:

Mengambil list data dari repository

Menyimpan state list menggunakan StateFlow

Menyediakan fungsi addTask() untuk insert data baru

🎨 4. UI Jetpack Compose

Terletak di MainActivity.kt, terdiri dari:

✔ Daftar Task

Menampilkan data menggunakan LazyColumn().

✔ Form Input

TextField title

TextField deskripsi

Tombol Save

Setelah tombol Save ditekan, data akan:

Disimpan via ViewModel → Repository → Dao → Database

Tampil otomatis di LazyColumn tanpa restart

⚙ Teknologi yang Digunakan

Kotlin

Jetpack Compose

Room Database

SQLite

MVVM Architecture

Coroutines

StateFlow

📸 Screenshot

Tambahkan screenshot berikut:

📌 Tampilan list data
<img width="228" height="158" alt="Screenshot 2025-12-02 213753" src="https://github.com/user-attachments/assets/46b861f1-1265-4c1b-9497-1d7412f8669f" />
<img width="221" height="59" alt="Screenshot 2025-12-02 213800" src="https://github.com/user-attachments/assets/e74ab31c-9834-4683-8a7d-872c3d2bcf0b" />



📌 Tampilan form input

(Sisipkan gambar setelah selesai)

🔗 Pengumpulan

Upload project ke GitHub

Submit link GitHub ke Google Classroom

Lampirkan screenshot aplikasi

👥 Anggota Kelompok
 PRADHIPTA WIDYA SATRIA - 23523129
 RAFIE FACHRULLAH MALAH - 23523253
