# Product Requirements Document (PRD)
# MixiFile v1.0

## 1. Ringkasan Produk
MixiFile adalah aplikasi Android native untuk membaca, membuat, mengedit, dan mengelola dokumen. Aplikasi dirancang dengan pendekatan **Offline-First**, sehingga pekerjaan inti tetap dapat dilakukan tanpa koneksi internet.

## 2. Tujuan
- Menyediakan satu aplikasi untuk membaca, membuat, mengedit, dan mengelola dokumen.
- Mendukung alur kerja mobile dan desktop dalam satu mesin dokumen.
- Menjaga dokumen tetap dapat diakses dan diedit secara lokal.
- Menyediakan kompatibilitas ekspor PDF dan DOCX.

## 3. Target Platform dan Teknologi
- Platform: Android native APK.
- Bahasa: Kotlin.
- UI: Jetpack Compose.
- Arsitektur: MVVM.
- Database lokal: Room.
- Preferensi: DataStore.
- Akses berkas: Android Storage Access Framework.
- Pekerjaan latar belakang: WorkManager.
- Sinkronisasi dan layanan online: Supabase, bersifat opsional.
- Identitas aplikasi yang direncanakan: `com.mixifile.app`.
- Minimum Android yang direncanakan: API 26 (Android 8.0).

## 4. Fitur Utama

### 4.1 Reader
Format yang ditargetkan: PDF, DOC/DOCX, TXT, RTF, dan ODT.

Kemampuan:
- Tampilan halaman dan navigasi dokumen.
- Zoom dan pencarian teks.
- Bookmark.
- Highlight dan anotasi.
- Mode gelap.
- Daftar dokumen terbaru.

### 4.2 Creator
- Membuat dokumen secara manual.
- Membuat dokumen dari template.
- Membuat draf dengan bantuan AI sebagai fitur online.
- Draf AI harus dapat ditinjau dan diedit pengguna.
- AI tidak boleh mengarang referensi akademik atau sumber kutipan.

### 4.3 Editor
- Pemformatan teks kaya.
- Pengaturan paragraf, tata letak, dan halaman.
- Penyisipan gambar, tabel, bentuk, tautan, dan simbol.
- Header, footer, dan nomor halaman.
- Persamaan, footnote, dan endnote.
- Daftar isi, sitasi, dan bibliografi.
- Find and replace.
- Penghitung kata.
- Komentar dan track changes.
- Undo dan redo.
- Autosave dan pemulihan dokumen.

### 4.4 Mobile Mode dan Desktop Mode
- Mobile Mode menyediakan antarmuka yang sesuai layar ponsel.
- Desktop Mode menyediakan antarmuka bergaya ribbon seperti aplikasi pengolah kata desktop.
- Keduanya menggunakan mesin dokumen yang sama.
- Perpindahan mode tidak boleh menghilangkan isi atau status dokumen.

### 4.5 Manajemen Dokumen
- Membuka dokumen.
- Daftar dokumen terbaru.
- Mengatur dan mencari dokumen.
- Save dan Save As.
- Autosave.
- Ekspor, cetak, dan berbagi dokumen.
- Pemulihan dokumen.

### 4.6 Template
- Perpustakaan template.
- Template makalah, skripsi, proposal, dan PKL.
- Preset format akademik APA, MLA, dan IEEE.

## 5. Offline-First dan Online

### Dapat digunakan offline
- Penyimpanan dan pengelolaan dokumen lokal.
- Membaca dokumen yang tersedia di perangkat.
- Membuat dan mengedit dokumen.
- Template yang sudah tersedia lokal.
- Ekspor PDF/DOCX dan pencetakan melalui dukungan perangkat.

### Memerlukan internet
- Sinkronisasi dan backup cloud.
- Pembuatan draf dengan AI.
- Mengunduh template atau dokumen.
- Pembaruan aplikasi.
- Berbagi melalui layanan online.

## 6. Kompatibilitas dan Kualitas
- DOCX harus kompatibel dengan Microsoft Word sejauh kemampuan implementasi.
- Struktur dan pemformatan dokumen harus dipertahankan semaksimal mungkin.
- Hasil PDF harus konsisten dengan tata letak dokumen.
- Perpindahan Mobile Mode/Desktop Mode tidak boleh menyebabkan kehilangan data.

## 7. Prioritas V1
1. Reader.
2. Creator.
3. Editor.
4. Penyimpanan offline lokal.
5. Template.
6. Manajemen dokumen.
7. Ekspor, cetak, dan berbagi.

## 8. Kriteria Penerimaan V1
- Pengguna dapat membuka dan membaca format dokumen yang ditargetkan sesuai dukungan parser/rendering.
- Pengguna dapat membuat dan mengedit dokumen tanpa internet.
- Dokumen dapat disimpan dan dibuka kembali dari penyimpanan lokal.
- Autosave dan pemulihan dasar berfungsi.
- Pengguna dapat berpindah antara Mobile Mode dan Desktop Mode tanpa kehilangan isi.
- Ekspor PDF dan DOCX tersedia dengan hasil yang dapat diuji.
- Fitur online tidak menghalangi penggunaan fitur inti offline.

## 9. Batasan dan Catatan
- Dukungan format kompleks dapat berbeda bergantung pada parser dan library yang dipilih.
- Kompatibilitas DOCX tingkat lanjut perlu diuji dengan dokumen nyata.
- Fitur AI dan cloud tidak menjadi prasyarat penggunaan inti.
- Kunci Supabase dengan hak istimewa server tidak boleh dimasukkan ke APK. Akses klien harus menggunakan kunci publik yang sesuai dan kebijakan Row Level Security.

## 10. Roadmap Implementasi
- Tahap 1: fondasi proyek, tema, navigasi, dan penyimpanan lokal.
- Tahap 2: manajemen file dan Reader.
- Tahap 3: Creator, editor dasar, autosave, dan pemulihan.
- Tahap 4: fitur editor lanjutan dan template akademik.
- Tahap 5: ekspor, cetak, kompatibilitas, dan pengujian.
- Tahap 6: sinkronisasi cloud serta AI opsional.

## 11. Di Luar Cakupan Awal
Fitur kolaborasi real-time kompleks dan kompatibilitas sempurna seluruh fitur Microsoft Word tidak dijanjikan pada rilis awal. Fitur tersebut memerlukan evaluasi dan tahapan tersendiri.
