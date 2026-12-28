# Kebijakan Privasi — MenuAtlas

**Tanggal Efektif:** 27 Desember 2026  
**Pengembang:** Northfield Software LTD (Maani Singh)  
**Alamat:** 89 Queens Head Road, Birmingham, UK  
**Kontak:** maanindersinghsidhu@gmail.com  
**URL Online:** https://maansinghsidhu.github.io/northfield-software-ltd/privacy-policy.html#menu-atlas

## 1. Mengutamakan Offline & Pengumpulan Data Minimal
MenuAtlas direkayasa untuk bekerja 100% offline untuk keselamatan alergi makanan inti. Profil alergen, analisis hidangan yang dipindai, dan jurnal restoran yang disimpan disimpan secara lokal di perangkat Anda menggunakan Android Room dan DataStore.

- **Tanpa Iklan atau Pelacak Analitik:** MenuAtlas tidak berisi SDK iklan pihak ketiga atau pelacak perilaku.
- **Tanpa Akun Paksa:** Anda tidak pernah diwajibkan untuk membuat akun atau masuk untuk menggunakan Kartu Koki offline atau pemindaian menu offline.

## 2. Kamera & OCR Pada Perangkat
Saat Anda memberikan izin `CAMERA`, MenuAtlas menggunakan CameraX dan pengenalan teks ML Kit pada perangkat untuk mengekstrak teks dari menu restoran. Bingkai kamera diproses dalam memori dan tidak dikirim atau disimpan di server eksternal selama pemindaian offline.

## 3. Fitur Pro Opsional (Gemini AI & Sinkronisasi Cloud)
- **Dekoder Menu Gemini 2.5 Flash (Pro):** Hanya ketika Anda secara eksplisit mengetuk *Dekode dengan Gemini 2.5 Flash*, foto atau teks menu yang dipilih dikirim dengan aman melalui TLS ke Google Firebase AI Logic untuk mengembalikan penjelasan hidangan dan bendera alergen.
- **Sinkronisasi Cloud Opsional:** Hanya ketika Anda secara eksplisit masuk dengan Google Credential Manager di Pengaturan, profil alergen, pemindaian terbaru, dan jurnal hidangan Anda disinkronkan ke akun Cloud Firestore privat yang terisolasi dari penyewa Anda (`users/{uid}/records/...`). Anda dapat keluar atau menghapus data yang disinkronkan kapan saja.
- **Google Play Billing:** Langganan dan buka kunci seumur hidup diproses langsung oleh Google Play. Northfield Software LTD tidak pernah menerima atau menyimpan detail kartu pembayaran Anda.

## 4. Ekspor & Penghapusan Data
Anda dapat mengekspor atau mengimpor profil Anda melalui cadangan CSV yang disanitasi atau menghapus entri jurnal secara langsung di aplikasi. Untuk meminta penghapusan catatan sinkronisasi cloud opsional, hubungi `maanindersinghsidhu@gmail.com`.

## 5. Penafian Medis
MenuAtlas adalah alat bantu komunikasi dan pembacaan menu. Selalu konfirmasikan bahan-bahan secara langsung dengan staf dapur restoran sebelum makan jika Anda memiliki alergi parah atau mengancam jiwa.