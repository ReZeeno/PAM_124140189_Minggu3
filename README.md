# My First Profile App

Tugas Praktikum Pertemuan 3 - Pengembangan Aplikasi Mobile (Compose Multiplatform).

Aplikasi profile sederhana dibuat pakai Kotlin Multiplatform + Compose Multiplatform.

## Fitur

- Header dengan foto profil (avatar berupa inisial nama dalam lingkaran) dan nama
- Bio/deskripsi singkat
- List informasi: Email, Phone, Location
- Tombol "Hubungi Saya"

## Composable Functions yang dibuat

- `ProfileHeader` — menampilkan avatar dan nama
- `InfoItem` — menampilkan satu baris info (icon, label, value), dipakai ulang untuk Email/Phone/Location
- `ProfileCard` — membungkus semuanya dalam satu Card

## Bagian yang bisa diedit

Semua data profil ada di satu tempat, di dalam fungsi `App()` pas manggil `ProfileCard(...)`
(file `shared/src/commonMain/kotlin/org/example/myfirstprofileapp/App.kt`):

```kotlin
ProfileCard(
    name = "Radheets",
    bio = "Mahasiswa Teknik Informatika, ...",
    email = "radheets@example.com",
    phone = "0812-3456-7890",
    location = "Bandar Lampung, Indonesia"
)
```

Ganti nilai `name`, `bio`, `email`, `phone`, `location` sesuai data sendiri.
Warna lingkaran avatar bisa diganti di `ProfileHeader` (baris `Color(0xFF6650A4)`),
dan emoji di tiap `InfoItem` juga bebas diganti.

## Screenshot

![Screenshot My Profile App](screenshot.png)

*(ganti/tambahkan file `screenshot.png` di root folder ini setelah run di emulator)*

## Cara menjalankan

1. Buka project ini di Android Studio, tunggu Gradle sync selesai
2. Pilih run configuration **androidApp**, pilih emulator/device
3. Klik Run
