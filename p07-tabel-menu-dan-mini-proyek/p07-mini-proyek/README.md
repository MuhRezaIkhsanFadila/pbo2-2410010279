# Katalog Buku Perpustakaan (Mini Proyek P07)

M. Reza Ikhsan Fadila / 2410010279
Pemrograman Berbasis Objek 2 (TIF1508), Pertemuan 7: Tabel, Menu, dan Mini Proyek GUI.

Aplikasi Swing untuk mengelola daftar buku: tambah, ubah, hapus, cari, dan urutkan lewat tabel.

## Cara menjalankan

Butuh JDK 21 dan Apache NetBeans.

1. Buka folder `p07-mini-proyek` di NetBeans, klik kanan proyek, pilih Build (FlatLaf diunduh di sini).
2. Klik kanan `KatalogBuku.java`, pilih Run File.

## Fitur

| No | Fitur | Isi |
|----|-------|-----|
| 1 | Tabel buku | Kolom kode, judul, penulis, tahun terbit, status. Modelnya `BukuTableModel` turunan `AbstractTableModel` |
| 2 | Data contoh | 6 buku sudah ada waktu aplikasi dibuka |
| 3 | Tambah dan ubah | Lewat `DialogBuku` (JDialog modal). Kode dan judul wajib diisi, tahun harus angka 1900 sampai tahun sekarang |
| 4 | Hapus | Pakai konfirmasi, nomor baris dikonversi dulu dengan `convertRowIndexToModel` di `barisTerpilih()` |
| 5 | Menu | Menu File dan Buku dari GUI Builder, mnemonic Alt+F dan Alt+B, accelerator Ctrl+N, Ctrl+E, Ctrl+D |
| 6 | Pencarian | Menyaring kolom kode, judul, dan penulis. Huruf besar dan kecil dianggap sama |
| 7 | Status | Label di bawah tabel: berapa buku yang sedang tampil dari seluruh katalog, dan berapa yang masih tersedia |
| 8 | Tampilan | `KatalogBuku.form` dan `DialogBuku.form`, FlatLaf, tombol dan item menu Ubah/Hapus baru aktif kalau ada baris dipilih |
| 9 | Dokumentasi | README ini berisi peta event dan tautan video demo (`DEMO KATALOG BUKU.mkv` di folder ini) |

## Isi kelas

| Kelas | Jenis | Tugas |
|-------|-------|-------|
| `StatusBuku` | enum | Tersedia atau Dipinjam |
| `Buku` | record | Data satu buku: kode, judul, penulis, tahunTerbit, status |
| `BukuTableModel` | `AbstractTableModel` | Menyimpan `List<Buku>`, memberi tahu tabel lewat `fireTable...`, punya `jumlahTersedia()` |
| `DialogBuku` | JDialog Form | Form tambah dan ubah beserta validasinya |
| `KatalogBuku` | JFrame Form | Jendela utama: tabel, tombol, pencarian, menu, label status |

## Peta event

| Komponen | Event | Method |
|----------|-------|--------|
| `tambahButton`, `tambahItem` | Action | `tambahButtonActionPerformed`, `tambahItemActionPerformed` -> `tambah()` |
| `ubahButton`, `ubahItem` | Action | `ubahButtonActionPerformed`, `ubahItemActionPerformed` -> `ubah()` |
| `hapusButton`, `hapusItem` | Action | `hapusButtonActionPerformed`, `hapusItemActionPerformed` -> `hapus()` |
| `keluarItem` | Action | `keluarItemActionPerformed`, isinya `dispose()` |
| `cariField` | Key: keyReleased | `cariFieldKeyReleased` -> `saring()` |
| `bukuTable` | Mouse: mouseClicked | `bukuTableMouseClicked`, klik dua kali memanggil `ubah()` |
| `bukuTable` | pemilihan baris | lambda di konstruktor (tidak ada di menu Events) -> `perbaruiTombol()` |
| `batalButton` (dialog) | Action | `batalButtonActionPerformed`, isinya `dispose()` |
| `simpanButton` (dialog) | Action | `simpanButtonActionPerformed` -> `simpan()` |

## Validasi di dialog

| Isian | Aturan | Pesan |
|-------|--------|-------|
| Kode | wajib | Kode wajib diisi |
| Judul | wajib | Judul wajib diisi |
| Penulis | boleh kosong | - |
| Tahun Terbit | angka 1900 sampai tahun sekarang | Tahun terbit berupa angka 1900 sampai (tahun sekarang) |

Pesannya tampil di `pesanLabel` dalam dialog, dan dialog tetap terbuka sampai isiannya benar atau
dibatalkan.

## Video demo

[DEMO KATALOG BUKU.mkv](DEMO%20KATALOG%20BUKU.mkv) - 1 menit 44 detik, 1920x1080. Berkasnya ada di
folder proyek ini, jadi tautannya langsung bisa dibuka di GitHub setelah repo di-push.

Isi rekamannya: tab Design dan panel komponen sekilas, data contoh 6 buku beserta label status,
tambah buku lewat dialog (BK-007), label status berubah jadi 7 buku, hapus dengan dialog konfirmasi,
pencarian sampai tersisa 1 dari 6, lalu ubah data yang sedang tersaring.

## Deklarasi penggunaan AI

alat hermes agent
fungsi nya mengecek apakah tugas udah sesuai mmodul dan isinya dikerjakan sang.
