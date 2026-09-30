# My First Profile App

Tugas Praktikum Pertemuan 3: Pengembangan Aplikasi Mobile (Compose Multiplatform).

Aplikasi profile sederhana dibuat pakai Kotlin Multiplatform + Compose Multiplatform dan dapat dijalankan pada Android, Desktop, serta iOS.

## Fitur

* Header dengan foto profil dan nama
* Bio/deskripsi singkat
* List informasi: Email, Phone, Location
* Tombol "Ayo Hubungi Saya!"

## Composable Functions yang dibuat

* `ProfileHeader`  menampilkan foto profil, nama, dan bio
* `InfoItem`  menampilkan satu baris info (icon dan value), dipakai ulang untuk Email/Phone/Location
* `ProfileCard`  membungkus seluruh komponen profile dalam satu Card

## Bagian yang bisa diedit

Semua data profil ada di satu tempat, di dalam fungsi `App()` pas manggil `ProfileCard(...)`
(file `shared/src/commonMain/kotlin/org/example/myfirstprofileapp/App.kt`):

```kotlin
ProfileCard(
    name = "Radheets",
    bio = "Mahasiswa Teknik Informatika ITERA yang cita citanya slow living di Swiss",
    email = "radheets@gmail.com",
    phone = "082181107840",
    location = "Bandar Lampung, Indonesia"
)
```

Ganti nilai `name`, `bio`, `email`, `phone`, `location` sesuai data sendiri.

Foto profil dapat diganti pada file:
`shared/src/commonMain/composeResources/drawable/foto_profil.png`

Warna hijau yang digunakan untuk icon dan tombol bisa diganti pada variabel `GreenColor` di `App.kt`:

```kotlin
val GreenColor = Color(0xFF25d366)
```

Icon pada setiap `InfoItem` juga dapat diganti melalui resource `ic_email`, `ic_phone`, dan `ic_location`.

## Screenshot

### Android

<img width="360" height="800" alt="SS_Android" src="https://github.com/user-attachments/assets/4ecfab8c-4cb5-42f0-9767-0ca9f7466c57" />


### Desktop

<img width="588" height="441" alt="SS_Desktop" src="https://github.com/user-attachments/assets/d2c1f68c-f283-45e5-8404-7d2eb5aa4e55" />


## Cara menjalankan

1. Buka project ini di Android Studio, lalu tunggu Gradle sync selesai.
2. Untuk menjalankan versi Android, pilih run configuration **androidApp**, kemudian pilih emulator/device.
3. Klik **Run**.
4. Untuk menjalankan versi Desktop, pilih run configuration **desktopApp**, kemudian klik **Run**.
5. Project juga memiliki target iOS melalui modul `shared`, sehingga dapat dijalankan melalui project iOS menggunakan Xcode.

## Struktur Project

```text
MyFirstProfileApp/
├── androidApp/                    # Aplikasi Android
├── desktopApp/                    # Aplikasi Desktop
├── shared/                        # Kode utama Compose Multiplatform
│   └── src/
│       └── commonMain/
│           ├── kotlin/
│           │   └── org/example/myfirstprofileapp/
│           │       ├── App.kt
│           │       ├── Greeting.kt
│           │       ├── GreetingUtil.kt
│           │       └── Platform.kt
│           └── composeResources/
│               └── drawable/
│                   ├── foto_profil.png
│                   ├── ic_email.xml
│                   ├── ic_location.xml
│                   └── ic_phone.xml
├── SS_Android.png
├── SS_Desktop.png
├── build.gradle.kts
└── settings.gradle.kts
```

Tombol **"Ayo Hubungi Saya!"** saat ini hanya berupa tampilan tombol dan belum memiliki aksi ketika ditekan. Tombol tersebut dapat dikembangkan lebih lanjut, misalnya untuk membuka WhatsApp, email, atau aplikasi komunikasi lainnya.
