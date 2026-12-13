# P12 - Integrasi GUI dan Database dengan DAO (SiPerpus)

Nama: M. Reza Ikhsan Fadila
NPM: 2410010279
Mata kuliah: Pemrograman Berbasis Objek 2

Proyek ini adalah salinan `p10-mvc-siperpus` yang data bukunya sekarang disimpan di MySQL melalui `BukuDaoJdbc`. View dan controller tetap memakai interface `BukuDao`, jadi perpindahan dari memori ke database cukup dengan mengganti satu baris di `AplikasiBuku`.

## Cara Menjalankan

1. Aktifkan MySQL di Laragon (Start All).
2. Jalankan `database/pbo2_perpustakaan.sql` di HeidiSQL bila database `pbo2_perpustakaan` belum ada.
3. Salin `config.example.properties` menjadi `config.properties`, lalu sesuaikan user dan kata sandi. File ini tercantum di `.gitignore` sehingga tidak ikut di-commit.
4. Buka proyek di NetBeans, lalu Run `AplikasiBuku`.

## Perubahan dari Pertemuan 10

| File | Perubahan |
|------|-----------|
| `pom.xml` | artifactId menjadi `p12-dao-jdbc-siperpus`, tambah dependency MySQL Connector/J 8.4.0 |
| `config/Database.java` | Baru: satu-satunya tempat yang membuka koneksi, membaca `config.properties` |
| `dao/DataAksesException.java` | Baru: exception unchecked pembungkus `SQLException` |
| `dao/jdbc/BukuDaoJdbc.java` | Baru: implementasi `BukuDao` dengan `PreparedStatement` |
| `controller/BukuController.java` | Setiap aksi dibungkus `jalankan()` agar kegagalan database tampil sebagai pesan |
| `AplikasiBuku.java` | `BukuDaoMemori.denganContoh()` diganti `new BukuDaoJdbc()`, judul jendela diberi keterangan MySQL |
| `Buku`, `BukuDao`, `PanelBuku`, `DialogBuku`, `JendelaBuku` (beserta `.form`), `BukuTableModel` | Tidak berubah |

## Jawaban Eksperimen Praktikum 6

**1. Tambah satu buku, tutup aplikasi, lalu jalankan lagi.**
Buku yang ditambahkan masih ada setelah aplikasi dijalankan ulang, karena `BukuDaoJdbc` menyimpannya ke tabel `buku` di MySQL (pada percobaan, buku `UJI-001` mendapat id 9 dan tetap terbaca dari proses Java yang baru). Pada Pertemuan 10, `BukuDaoMemori` menyimpan data di `List` dalam memori, sehingga buku baru hilang begitu aplikasi ditutup.

**2. Pilih PBO-001 lalu klik Hapus.**
Penghapusan ditolak karena PBO-001 masih dipakai di tabel `peminjaman` (ada tiga riwayat peminjaman). MySQL menolaknya lewat foreign key `fk_peminjaman_buku` dan JDBC melempar `SQLIntegrityConstraintViolationException`. Exception itu ditangkap di method `hapus()` pada `BukuDaoJdbc`, diubah menjadi `DataAksesException` dengan pesan "Buku tidak dapat dihapus karena sudah memiliki riwayat peminjaman.", lalu ditangkap `jalankan()` di `BukuController` dan ditampilkan oleh `view.tampilkanKesalahan()`. Jadi teks pesannya berasal dari `BukuDaoJdbc`, sedangkan penyebab aslinya dari constraint MySQL.

**3. Stop MySQL di Laragon, lalu klik Cari.**
Muncul pesan kesalahan "Data buku gagal dibaca." dengan detail "Communications link failure ... The driver has not received any packets from the server." Aplikasi tidak berhenti, karena `SQLException` dibungkus `DataAksesException` dan ditangkap `jalankan()`. Setelah MySQL dijalankan lagi, klik Cari kembali menampilkan data.

**4. Jalankan `UPDATE buku SET judul = 'Pro Git Edisi 2' WHERE kode = 'GIT-001'` di HeidiSQL, lalu klik Cari.**
Judul GIT-001 di tabel langsung berubah menjadi "Pro Git Edisi 2". Aplikasi tidak menyimpan salinan data; setiap klik Cari memanggil `muatData()`, yang menjalankan `SELECT` baru ke MySQL, sehingga perubahan dari luar aplikasi ikut terbaca. Setelah percobaan, judul dikembalikan menjadi "Pro Git".

**5. Ganti kembali `new BukuDaoJdbc()` menjadi `BukuDaoMemori.denganContoh()`. Apakah aplikasi masih berjalan saat MySQL mati?**
Ya. `BukuDaoMemori` tidak membuka koneksi database sama sekali, sehingga aplikasi tetap berjalan dengan 5 buku contoh walaupun MySQL mati. Konsekuensinya, data kembali hilang saat aplikasi ditutup. Ini juga menunjukkan bahwa controller dan view tidak bergantung pada jenis penyimpanan, cukup pada interface `BukuDao`.

## Deklarasi Penggunaan AI

Alat: Claude (Anthropic) melalui Claude Code.

Keperluan: membantu menyalin proyek Pertemuan 10, menulis kode `Database`, `DataAksesException`, `BukuDaoJdbc`, dan perubahan `BukuController` sesuai modul, menjalankan eksperimen Praktikum 6, serta menyusun draf README ini. Seluruh kode telah dijalankan dan hasilnya diperiksa sendiri sebelum dikumpulkan. Kata sandi atau kredensial database tidak dimasukkan ke layanan AI.
