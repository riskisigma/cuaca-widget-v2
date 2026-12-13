# Changelog (Android)

## v2.1.0
Tampilan
- Angka suhu jauh lebih besar dan tebal (bold), posisinya diturunkan ke sekitar 28% layar seperti ColorOS; derajat kecil di pojok atas angka
- Header baru: nama kota besar + "Diperbarui X menit lalu" (ketuk untuk menyegarkan), tombol titik tiga bulat
- Kondisi + tertinggi/terendah satu baris di bawah angka ("Hujan sedang 25° / 31°")
- Awan depan diturunkan sedikit supaya masih menutupi angka (efek depth tetap), awan tidak lagi menimpa teks kondisi
- Font mengikuti font sistem HP (di ColorOS otomatis OPPO Sans)
- Kartu kaca lebih gelap tipis supaya teks terbaca di atas awan putih
- Bar bawah: titik kota + tombol tambah kota (seperti ColorOS)

Fitur baru
- Geser kiri/kanan untuk pindah kota
- Prakiraan per jam 24 jam (bisa digeser)
- Prakiraan 7 hari dengan tampilan Garis (grafik suhu) atau Daftar
- Ringkasan hujan ("Hujan diperkirakan reda sekitar 19:00")
- Saran hari ini (payung, tabir surya, minum air, jaket, masker, petir)
- Kartu baru: kualitas udara (AQI, PM2.5, PM10), jarak pandang, titik embun, tutupan awan, curah hujan, lintasan matahari, fase bulan
- Pengaturan: satuan angin (km/j, m/s, mph), pilih kartu yang tampil, mode performa
- Data terakhir disimpan, jadi app langsung tampil walau sinyal lambat

Performa
- Kanvas efek tidak lagi menggambar 120 fps di HP 120Hz (dibatasi 60/45/30 fps)
- Resolusi kanvas diturunkan, blur kaca mati secara bawaan
- Mode Otomatis menurunkan kualitas sendiri kalau frame lambat; ada mode Tinggi dan Hemat
- Efek berhenti saat pengaturan dibuka atau app di latar belakang
- Animasi masuk tidak berulang tiap data disegarkan

## v2.0.0
- Rilis pertama untuk Android: aplikasi WebView memakai tampilan yang sama dengan versi Windows
- Layar penuh dengan area aman untuk status bar, poni, dan bar navigasi
- Tombol "Gunakan lokasi saya" (izin lokasi diminta saat dipakai)
- Tombol Back menutup pengaturan dulu sebelum keluar
- Animasi buka diputar ulang dan data disegarkan setiap aplikasi dibuka kembali
- Widget layar utama 4x2 (emoji cuaca, suhu, kondisi, kota, tertinggi/terendah)
- Workflow GitHub Actions untuk membuat APK otomatis
