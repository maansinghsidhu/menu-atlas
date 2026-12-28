# MenuAtlas — Dekoder Hidangan & Atlas Alergen Parah

**Dekode menu restoran asing, temukan alergen kuliner tersembunyi, dan tampilkan kartu darurat berbahasa asli yang siap untuk koki — 100% offline.**

MenuAtlas (`com.northfield.menuatlas`) dikembangkan oleh **Northfield Software LTD** untuk pelancong internasional, keluarga, dan pengunjung dengan penyakit celiac atau alergi makanan parah. Tidak seperti pemindai yang menyembunyikan peringatan keselamatan penting di balik paywall, MenuAtlas menjaga semua 14 peringatan alergen utama, deteksi dasar tersembunyi, dan Kartu Koki dalam 26 bahasa **100% gratis dan offline**.

## Kapabilitas Utama

- **Kartu Alergen Asli Flip-to-Chef Layar Penuh**: Kartu Compose `Canvas` interaktif dengan pembalikan 3D antara ringkasan bahasa Inggris Pelancong dan Peringatan Dapur kontras tinggi dalam 26 bahasa (`ja`, `es`, `fr`, `it`, `de`, `pt`, `zh`, `ko`, `th`, `vi`, `hi`, `id`, `tr`, `ar`, dan lainnya), lengkap dengan ikon persiapan kontaminasi silang khusus (penggorengan bersama, grill/wok bersama, kaldu/saus tersembunyi, peralatan bersih).
- **Pemindai Menu OCR Multi-Skrip + CameraX Offline**: Pindai menu kertas dalam skrip Latin, Jepang, Korea, Cina, atau Devanagari, atau tempel teks hidangan untuk menandai 14 alergen utama dan 45+ dasar kuliner tersembunyi (`dashi`/bonito, `roux`/gandum, `satay`/kacang, `ghee`/susu, `kecap ikan`, `kecap tiram`, `tahini`) dengan kesadaran negosiasi deterministik (`tanpa`, `sans`, `sin`, `抜き`).
- **Widget Darurat Glance Layar Beranda & Pintasan Aplikasi**: Luncurkan Kartu Koki layar penuh Anda dalam satu ketukan dari layar beranda atau pintasan peluncur (`Tampilkan Kartu Koki`).
- **MenuAtlas Pro (Peningkatan Opsional via Google Play Billing v8)**:
  - Dekoder foto menu multimodal **Gemini 2.5 Flash** yang menjelaskan metode memasak, profil rasa, dan risiko tersembunyi halus pada menu yang bergaya atau remang-remang.
  - **Matriks Alergen Grup Gabungan** multi-pelancong dan profil pendamping.
  - **Paket Kartu Alergen Perjalanan PDF** ukuran dompet yang dapat dicetak dan cadangan CSV yang disanitasi.
  - Sinkronisasi cloud multi-perangkat terenkripsi opsional via Google Sign-In & Cloud Firestore.

## Privasi & Arsitektur Terbuka

- Nol iklan, nol pelacak iklan pihak ketiga, nol dinding pendaftaran wajib.
- OCR inti, analisis alergen, database Room, dan buku frasa 26 bahasa berfungsi offline.
- Baca [PRIVACY_POLICY.md](PRIVACY_POLICY.md) untuk detail lengkap.

## Membangun dari Sumber

```bash
./gradlew spotlessCheck detekt lintDebug testDebugUnitTest
./gradlew assembleDebug
```