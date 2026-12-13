# Cuaca Widget untuk Android (v2.1.0)

Isi proyek ini: aplikasi cuaca dengan tampilan yang sama seperti versi Windows
(awan berlapis, hujan, depth, animasi fluid), ditambah widget layar utama.
Butuh Android 8.0 atau lebih baru.

## Cara 1: tanpa Android Studio (lewat GitHub, gratis)

1. Buat akun di github.com, lalu buat repository baru (boleh private).
2. Unggah SEMUA isi folder ini ke repository, termasuk folder `.github`
   (folder berawalan titik sering tidak ikut kalau diseret lewat browser;
   kalau begitu pakai GitHub Desktop atau perintah git).
3. Buka tab **Actions**, pilih workflow **Build APK**, klik **Run workflow**.
4. Tunggu sekitar 5 menit sampai hijau. Buka run-nya, lalu unduh
   **cuaca-widget-apk** di bagian Artifacts. Ekstrak zip-nya untuk mendapat `app-debug.apk`.

## Cara 2: Android Studio

1. Pasang Android Studio dari developer.android.com/studio.
2. File > Open, pilih folder ini, tunggu Gradle sync selesai (butuh internet).
3. Build > Build Bundle(s) / APK(s) > Build APK(s). Hasilnya ada di
   `app/build/outputs/apk/debug/app-debug.apk`.
   Atau sambungkan HP (USB debugging aktif) lalu tekan Run.

## Memasang di HP

1. Kirim `app-debug.apk` ke HP (kabel USB, Google Drive, atau Telegram).
2. Buka file-nya. Kalau diminta, izinkan "Pasang dari sumber ini".
3. Buka aplikasi **Cuaca**. Tambah kota lewat ikon pengaturan di kanan atas,
   atau tekan **Gunakan lokasi saya**.

## Memasang widget layar utama

Tekan lama di layar utama > Widget > **Cuaca** > seret ke layar.
Widget menampilkan kota pertama di daftar kota aplikasi, suhu, kondisi,
dan suhu tertinggi/terendah. Ia diperbarui sekitar tiap 30 menit dan langsung
disegarkan saat kota atau satuan suhu diubah. Ketuk widget untuk membuka aplikasi.

## Catatan

- Ikon di widget memakai emoji cuaca bawaan HP, bukan ikon gambar seperti di aplikasi.
- Ini APK debug yang ditandatangani kunci debug: aman dipasang sendiri,
  tapi tidak untuk diunggah ke Play Store.
- Data cuaca dari Open-Meteo (gratis, tanpa API key).
