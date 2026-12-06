# P11 — Akses Database dengan JDBC

Praktikum Pemrograman Berbasis Objek 2, Pertemuan 11.
M. Reza Ikhsan Fadila — 2410010279

Proyek ini menghubungkan aplikasi Java ke database MySQL **SiPerpus** (`pbo2_perpustakaan`) memakai JDBC, dengan `PreparedStatement`, `try-with-resources`, dan konfigurasi koneksi di luar kode.

## Isi Proyek

| Kelas | Keterangan |
|---|---|
| `KoneksiDatabase` | Membuka koneksi; alamat, user, dan kata sandi dibaca dari `config.properties` |
| `UjiKoneksi` | Praktikum 4: memastikan koneksi ke MySQL berhasil |
| `CrudBukuKonsol` | Praktikum 5: tambah, tampil, cari, ubah stok, dan hapus buku |
| `DemoSqlInjection` | Praktikum 6: perbandingan query gabungan String dan `PreparedStatement` |
| `CrudAnggotaKonsol` | Latihan mandiri: CRUD tabel anggota |

## Cara Menjalankan

1. Jalankan Laragon (Start All), buka HeidiSQL, lalu jalankan `database/pbo2_perpustakaan.sql`.
2. Salin `config.example.properties` menjadi `config.properties`, lalu sesuaikan user dan kata sandi MySQL.
3. Buka proyek di NetBeans, klik kanan kelas yang ingin dijalankan, pilih **Run File**.

`config.properties` tercantum di `.gitignore`, sehingga kredensial tidak ikut terunggah.

## Latihan Mandiri: CrudAnggotaKonsol

Method yang dibuat (semuanya memakai `PreparedStatement` dan `try-with-resources`):

| Method | Fungsi |
|---|---|
| `tambah` | Menyimpan anggota baru (NPM, nama, prodi, email) dan mengembalikan id dari MySQL |
| `tampilkanSemua` | Menampilkan NPM, nama, dan prodi, diurutkan berdasarkan NPM |
| `cariNama` | Menampilkan anggota yang namanya mengandung kata tertentu |
| `ubahEmail` | Mengubah email berdasarkan NPM dan mencetak jumlah baris terpengaruh |
| `hapusNpm` | Menghapus anggota berdasarkan NPM |
| `main` | Menambah anggota uji NPM 2410099999, mencari, mengubah email, lalu menghapusnya kembali |

### Tangkapan Layar Keluaran

![Keluaran CrudAnggotaKonsol](screenshot/crud-anggota-konsol.png)

### Mengapa anggota 2410010001 tidak bisa dihapus?

MySQL menolak dengan pesan:

```
Cannot delete or update a parent row: a foreign key constraint fails
(`pbo2_perpustakaan`.`peminjaman`, CONSTRAINT `fk_peminjaman_anggota`
FOREIGN KEY (`anggota_id`) REFERENCES `anggota` (`id`))
```

Anggota 2410010001 (Siti Rahmah, id 1) masih tercatat di tabel `peminjaman`. Constraint `fk_peminjaman_anggota` menjaga agar setiap `anggota_id` di tabel peminjaman selalu menunjuk ke anggota yang ada. Jika anggota itu dihapus, data peminjamannya akan menunjuk ke anggota yang sudah tidak ada, jadi MySQL menolak penghapusan tersebut. Agar bisa dihapus, data peminjamannya harus dihapus terlebih dahulu.

## Jawaban Eksperimen Praktikum 6

**1. Laragon di-Stop, lalu `UjiKoneksi` dijalankan.**

```
Koneksi gagal: Communications link failure

The last packet sent successfully to the server was 0 milliseconds ago.
The driver has not received any packets from the server.
```

Driver tidak mendapat balasan karena server MySQL tidak berjalan di port 3306. Exception yang muncul adalah `SQLException`, dan karena `UjiKoneksi` menangkap `SQLException`, program tidak berhenti dengan error tetapi mencetak pesan "Koneksi gagal".

**2. `config.properties` diganti nama menjadi `config.txt`.**

```
Exception in thread "main" java.lang.IllegalStateException: File config.properties tidak ditemukan.
Salin config.example.properties menjadi config.properties.
    at id.ac.uniska.pbo2.p11.KoneksiDatabase.bacaKonfigurasi(KoneksiDatabase.java:35)
    at id.ac.uniska.pbo2.p11.KoneksiDatabase.buka(KoneksiDatabase.java:26)
    at id.ac.uniska.pbo2.p11.UjiKoneksi.main(UjiKoneksi.java:11)
```

Terjadi `IllegalStateException` yang dilempar dari method `bacaKonfigurasi()` di kelas `KoneksiDatabase` (dipanggil oleh `buka()`). Exception ini tidak tertangkap oleh `catch (SQLException e)` di `UjiKoneksi` karena jenisnya berbeda, sehingga program berhenti dan menampilkan stack trace.

**3. Kode `PBO-101` diganti menjadi `PBO-001` di `CrudBukuKonsol`.**

```
java.sql.SQLIntegrityConstraintViolationException: Duplicate entry 'PBO-001' for key 'buku.kode'
```

INSERT ditolak karena kode `PBO-001` sudah dipakai buku "Core Java Fundamentals". Constraint yang bekerja adalah **UNIQUE** pada kolom `kode` (`kode VARCHAR(10) NOT NULL UNIQUE`), sehingga tidak boleh ada dua buku dengan kode yang sama.

**4. Baris `ps.setString(1, "%" + kata + "%")` di `cariJudul` dihapus.**

```
java.sql.SQLException: No value specified for parameter 1
    at id.ac.uniska.pbo2.p11.CrudBukuKonsol.cariJudul(CrudBukuKonsol.java:68)
```

Query `... WHERE judul LIKE ?` punya satu tanda tanya, tetapi nilainya tidak pernah diisi, sehingga `executeQuery()` gagal dengan `SQLException`. Akibat lainnya, program berhenti sebelum method `hapus(id)` dijalankan, sehingga buku uji `PBO-101` tertinggal di database. Saat dicoba, buku itu memang masih ada, lalu database dikembalikan dengan menjalankan ulang skrip SQL.

## Pertanyaan Refleksi

1. **executeQuery vs executeUpdate:** `executeQuery()` untuk SELECT dan mengembalikan `ResultSet` berisi baris hasil; `executeUpdate()` untuk INSERT, UPDATE, dan DELETE dan mengembalikan jumlah baris yang terpengaruh.
2. **Nomor parameter mulai dari 1:** nomor itu menunjuk urutan tanda tanya di teks SQL, bukan urutan kolom di tabel. Tanda tanya pertama adalah parameter 1, kedua parameter 2, dan seterusnya (JDBC memang dirancang mulai dari 1, bukan 0).
3. **Mengapa `admin' -- ` membuat login tembus:** tanda petik menutup teks username lebih awal, lalu `-- ` membuat sisa query (pengecekan kata sandi) menjadi komentar. Query yang tersisa hanya memeriksa apakah username `admin` ada, sehingga login berhasil tanpa kata sandi yang benar.
4. **Connection tidak ditutup:** koneksi menumpuk dan tetap memakai sumber daya di MySQL. Lama-kelamaan batas jumlah koneksi tercapai dan MySQL menolak koneksi baru, sehingga aplikasi tidak bisa mengakses database.
5. **Kredensial tidak boleh di dalam kode:** kode diunggah ke GitHub sehingga kata sandi bisa dibaca orang lain. Selain itu, setiap komputer punya pengaturan MySQL berbeda; dengan file konfigurasi, cukup file itu yang diubah tanpa mengubah kode.

## Deklarasi Penggunaan AI

Alat: Claude (Anthropic) melalui Claude Code.

Keperluan: membantu menyiapkan proyek Maven dan file konfigurasi, menyalin kode praktikum dari modul, membuat kelas `CrudAnggotaKonsol`, menjalankan eksperimen Praktikum 6, dan menyusun draf README ini (jawaban eksperimen dan refleksi). Seluruh kode telah dijalankan dan hasilnya diperiksa sendiri sebelum dikumpulkan. Kata sandi atau kredensial database tidak dimasukkan ke layanan AI.
