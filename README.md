# MixiFile

MixiFile adalah aplikasi Android native untuk membaca, membuat, mengedit, dan mengelola dokumen dengan pendekatan **offline-first**.

## Status
Tahap awal: dokumentasi produk dan kerangka proyek Android.

## Target teknis
- Kotlin + Jetpack Compose
- MVVM
- Room untuk metadata dan data lokal
- DataStore untuk preferensi
- Android Storage Access Framework untuk akses dokumen
- WorkManager untuk pekerjaan latar belakang
- GitHub Actions untuk build APK

## Dokumen
- [Product Requirements Document (PRD) v1.0](docs/PRD-MixiFile-v1.0.md)

## Prinsip utama
1. Fitur inti harus tetap berguna tanpa internet.
2. Dokumen pengguna disimpan dan dikelola secara lokal.
3. Sinkronisasi cloud dan fitur AI bersifat opsional serta memerlukan internet.
4. Kunci rahasia server tidak boleh ditanam di dalam APK.

## Rencana tahap awal
1. Fondasi aplikasi dan navigasi.
2. Manajemen file lokal dan daftar dokumen terbaru.
3. Pembaca dokumen.
4. Editor dan pembuatan dokumen.
5. Ekspor PDF/DOCX, template, serta pemulihan otomatis.
6. Sinkronisasi cloud dan fitur AI setelah fondasi offline stabil.

Build APK direncanakan melalui GitHub Actions.
