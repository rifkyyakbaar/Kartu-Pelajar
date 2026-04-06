# 🎓 Aplikasi Kartu Pelajar

Aplikasi Android sederhana berbasis Kotlin yang dirancang untuk mensimulasikan proses pendaftaran dan pencetakan Kartu Tanda Mahasiswa (KTM) secara digital. Project ini dibuat untuk mendemonstrasikan pemahaman dasar mengenai navigasi antar layar (Activities) dan pengiriman data di Android.

## ✨ Fitur Utama
* **Form Registrasi Interaktif:** Mendukung berbagai tipe input data seperti teks (Nama), angka (NIM), *dropdown/spinner* (Program Studi), pilihan tunggal (Gender), dan pilihan ganda (Hobi).
* **Validasi Input:** Memastikan pengguna tidak mengosongkan kolom penting sebelum memproses data.
* **Native Data Transfer:** Menggunakan **Intent Eksplisit** dan implementasi **Parcelable secara manual (native)** untuk mengirim kumpulan data kompleks antar halaman dengan efisien.
* **Modern UI Design:** Halaman profil dicetak dalam bentuk ID Card digital yang estetis menggunakan komponen `CardView` dari Material Design (dilengkapi *rounded corners* dan *elevation shadow*).

## 🛠️ Teknologi yang Digunakan
* **Bahasa Pemrograman:** Kotlin
* **Desain Antarmuka:** XML Layouts (LinearLayout, CardView)
* **Arsitektur:** Pemisahan file logika (.kt) dan file desain (.xml) sesuai *best practice* Android.

---
*Dibuat untuk memenuhi Tugas Mobile Programming.*
