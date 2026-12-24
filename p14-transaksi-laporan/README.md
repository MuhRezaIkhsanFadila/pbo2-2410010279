# P14 - Transaksi dan Laporan (SiPerpus)

Nama: M. Reza Ikhsan Fadila
NPM: 2410010279
Mata kuliah: Pemrograman Berbasis Objek 2

Proyek ini melanjutkan P12 (data buku di MySQL) dan P13 (`PeminjamanService` dan unit test). Isinya:

- Jendela utama dengan empat tab: Buku, Anggota, Peminjaman, dan Laporan.
- Halaman Peminjaman untuk mencatat peminjaman dan pengembalian melalui `PeminjamanService`.
- Halaman Laporan berisi daftar peminjaman (JOIN tiga tabel, penyaring tanggal dan status) dan rekap per buku (GROUP BY).
- Ekspor laporan ke CSV dan cetak laporan.

## Cara Menjalankan

1. Jalankan `database/pbo2_perpustakaan.sql` di MySQL agar data contoh bersih.
2. Salin `config.example.properties` menjadi `config.properties`, lalu sesuaikan user dan kata sandi MySQL.
3. Buka proyek di NetBeans, lalu Run `AplikasiSiPerpus`.
4. Klik kanan proyek, pilih **Test** untuk menjalankan unit test. Test tidak memerlukan MySQL.

## Isi Proyek

| Bagian | Kelas |
|---|---|
| Model | `Buku`, `Anggota`, `Peminjaman`, `BarisLaporan`, `RekapBuku`, `StatusPeminjaman` |
| DAO JDBC | `BukuDaoJdbc`, `AnggotaDaoJdbc`, `PeminjamanDaoJdbc`, `LaporanDaoJdbc` |
| Service | `PeminjamanService`, `AturanPeminjamanException` |
| Util | `Validator`, `Format`, `EksporCsv` |
| Controller | `BukuController`, `AnggotaController`, `PeminjamanController`, `LaporanController` |
| View (Form) | `JendelaUtama`, `PanelBuku`, `DialogBuku`, `PanelAnggota`, `DialogAnggota`, `PanelPeminjaman`, `PanelLaporan` |
| View (pendukung) | `BukuTableModel`, `AnggotaTableModel`, `BarisLaporanTableModel`, `RekapBukuTableModel`, `RupiahRenderer`, `PenampilPilihan` |

Semua tampilan dibuat sebagai NetBeans Form dan memiliki file `.form`: `JendelaUtama.form` (JFrame Form), `PanelPeminjaman.form` dan `PanelLaporan.form` (JPanel Form), serta form dari pertemuan sebelumnya. `BukuController` mendapat method `segarkan()` agar dapat dipanggil saat tab Buku dibuka.

![Halaman Peminjaman](screenshot/halaman-peminjaman.png)

## Hasil Test

| Kelas test | Jumlah |
|---|---|
| `ValidatorTest` | 17 |
| `PeminjamanServiceTest` | 12 |
| `FormatTest` | 7 |
| `EksporCsvTest` (Tugas 1) | 3 |
| **Total** | **39 lulus** |

![Panel Test Results, 39 test lulus](screenshot/test-results.png)

`PerpanjanganTest` dari latihan mandiri P13 tidak disalin ke proyek ini agar jumlah test sesuai modul (39).

## Catatan Eksperimen Praktikum 6

Data dimuat ulang dari `pbo2_perpustakaan.sql` sebelum eksperimen. Semua eksperimen dilakukan pada 24/12/2026.

**1. `IS NULL` diganti `= NULL` di `LaporanDaoJdbc.peminjamanAktif`.**

Tabel di halaman Peminjaman menjadi kosong, dengan judul "Belum Dikembalikan (0)". Padahal ada 4 buku yang belum dikembalikan. Tidak ada pesan kesalahan apa pun.

![Tabel kosong setelah IS NULL diganti = NULL](screenshot/eksperimen1-is-null-diganti.png)

Di SQL, `NULL` berarti nilainya tidak diketahui. Perbandingan apa pun dengan `NULL` menghasilkan `NULL` (unknown), bukan `TRUE`, sehingga `WHERE` tidak meloloskan satu baris pun. Hal ini terbukti di MySQL:

```
SELECT COUNT(*) ... WHERE tanggal_kembali = NULL   -> 0
SELECT COUNT(*) ... WHERE tanggal_kembali IS NULL  -> 4
SELECT NULL = NULL                                 -> NULL
```

Karena query tetap berjalan tanpa error, kesalahan seperti ini mudah lolos. Kode sudah dikembalikan ke `IS NULL`.

**2. Meminjamkan buku kepada anggota yang sama sampai empat kali.**

Siti Rahmah dipilih karena belum punya pinjaman aktif. Pada percobaan pertama, buku yang dipakai selalu sama, yaitu Sistem Basis Data dengan stok 3. Tiga peminjaman berhasil, lalu percobaan keempat ditolak dengan pesan:

> Stok buku "Sistem Basis Data" sedang habis.

![Percobaan keempat dengan buku yang sama ditolak karena stok habis](screenshot/eksperimen2-stok-habis.png)

Pesan ini muncul karena `PeminjamanService.pinjam` memeriksa stok sebelum batas pinjaman. Setelah buku diganti dengan Pro Git (stok 3), percobaan keempat ditolak dengan pesan:

> Siti Rahmah sudah meminjam 3 buku. Kembalikan salah satu buku terlebih dahulu.

![Percobaan keempat ditolak karena batas pinjaman](screenshot/eksperimen2-batas-pinjam.png)

Pesan dibuat oleh kelas `PeminjamanService` (method `pinjam`). Method tersebut melempar `AturanPeminjamanException` ketika `PeminjamanDao.jumlahAktif` sudah mencapai `BATAS_PINJAM = 3`. `PeminjamanController` hanya menangkap exception itu dan menampilkannya lewat `tampilkanPeringatan` di `PanelPeminjaman`, dalam dialog "Periksa Kembali". Aturan bisnis tetap berada di service, bukan di view.

**3. Pengembalian setelah jatuh tempo, lalu membuka tab Buku.**

Peminjaman Nur Aisyah (Core Java Fundamentals, jatuh tempo 12/09/2026) dikembalikan pada 24/12/2026. Hasilnya "Core Java Fundamentals" dikembalikan dengan denda Rp103.000, yaitu 103 hari terlambat × Rp1.000.

![Pengembalian terlambat dengan denda](screenshot/eksperimen3-pengembalian-terlambat.png)

Saat tab Buku dibuka, stok PBO-001 langsung berubah dari 2 menjadi 3 tanpa menekan tombol apa pun. Stok BD-001 juga menjadi 0 karena tiga peminjaman di eksperimen 2.

![Stok buku setelah pengembalian](screenshot/eksperimen3-stok-buku.png)

Penyebabnya ada di dua bagian:

1. `PeminjamanService.kembalikan` menyimpan tanggal kembali dan denda, lalu menambah stok buku di database melalui `BukuDao`.
2. `JendelaUtama` memiliki event `stateChanged` pada `halamanTab`. Setiap kali tab berganti, event ini menjalankan aksi yang didaftarkan lewat `tambahHalaman`. Untuk tab Buku, aksinya `bukuController::segarkan`, yang membaca ulang data buku dari MySQL. Karena itu tabel Buku selalu menampilkan stok terbaru setiap kali tab dibuka.

## Tugas 1: Ekspor CSV

`util/EksporCsv.java` dan `EksporCsvTest.java` disalin dari modul. Konstanta `BOM` diisi `"\uFEFF"`, yaitu penanda UTF-8 agar Excel membaca huruf dengan benar. Ketiga test `EksporCsvTest` lulus.

## Tugas 2: Halaman Laporan

`PanelLaporan` dibuat sebagai JPanel Form sesuai modul: penyaring di atas, Tabbed Pane berisi Daftar Peminjaman dan Rekap per Buku, lalu ringkasan serta tombol Ekspor CSV dan Cetak di bawah.

![Rekap per buku September 2026](screenshot/laporan-rekap-per-buku.png)

### Catatan Eksperimen Tugas 2

**1. Laporan 01/09/2026 sampai 30/09/2026 dengan status Terlambat.**

Hasil pada 24/12/2026 adalah 4 transaksi: Nur Aisyah, Ahmad Fauzi, Rizky Pratama, dan Budi Santoso.

![Laporan status Terlambat September 2026](screenshot/laporan-terlambat-september.png)

Hasilnya dapat berbeda pada hari lain karena status Terlambat tidak disimpan di database. Status ini dihitung saat query dijalankan dengan membandingkan jatuh tempo dengan tanggal acuan, yaitu hari ini (`LocalDate.now()`): `p.tanggal_kembali IS NULL AND p.jatuh_tempo < ?`. Data yang sama memberi hasil berbeda untuk tanggal acuan yang berbeda:

| Tanggal acuan | Hasil |
|---|---|
| 15/09/2026 | 1 transaksi (Nur Aisyah, jatuh tempo 12/09) |
| 25/09/2026 | 3 transaksi (Nur Aisyah, Ahmad Fauzi, Rizky Pratama) |
| 24/12/2026 | 4 transaksi (ditambah Budi Santoso, jatuh tempo 02/10) |

Hasil juga berubah jika ada buku yang dikembalikan, karena peminjaman itu tidak lagi memenuhi `tanggal_kembali IS NULL`.

**2. Ekspor CSV lalu dibuka di Excel.**

Ya, kolom Denda dapat dijumlahkan. File daftar peminjaman September 2026 dibuka di Microsoft Excel, dan kolom-kolomnya terpisah dengan benar. Nilai Denda rata kanan, artinya dibaca sebagai angka. Saat sel J2:J9 dipilih, baris status Excel menampilkan **Sum: 6000**, sama dengan ringkasan aplikasi "8 transaksi, total denda Rp6.000".

![CSV dibuka di Excel, jumlah kolom Denda 6000](screenshot/csv-di-excel.png)

Kolom Denda dapat dihitung karena `BarisLaporanTableModel` menyimpan denda sebagai `Long`, bukan teks "Rp3.000". Tampilan rupiah hanya dibuat oleh `RupiahRenderer` di tabel. `EksporCsv` membaca nilai dari TableModel, sehingga yang tertulis di file adalah angka polos `3000`.

Catatan:

- Excel di laptop ini sedang dalam mode tanpa lisensi sehingga sel tidak dapat diedit. Karena itu rumus `=SUM(J2:J9)` tidak dapat diketik, dan penjumlahan ditunjukkan melalui baris status yang menghitung hal yang sama.
- Kolom NPM tampil sebagai `2,41E+09` karena dibaca sebagai angka. Kolom tanggal tampil `########` karena kolomnya terlalu sempit, dan akan tampil normal jika kolom dilebarkan.

**3. Cetak ke Microsoft Print to PDF.**

Hasilnya ada di [laporan-peminjaman-september-2026.pdf](screenshot/laporan-peminjaman-september-2026.pdf).

![Hasil cetak PDF](screenshot/cetak-pdf.png)

- Judul tercetak tebal di bagian atas: "SiPerpus, Daftar Peminjaman 01/09/2026 sampai 30/09/2026". Judul ini berasal dari `MessageFormat` yang dibuat `LaporanController.cetak`.
- Nomor halaman tercetak di bawah sebagai "Halaman 1", karena `{0}` pada `MessageFormat("Halaman {0}")` diganti nomor halaman oleh `JTable.print`. Laporan hanya 1 halaman karena isinya 8 baris.
- Mode `FIT_WIDTH` mengecilkan tabel agar semua kolom muat selebar kertas, sehingga hurufnya kecil. Header kolom ikut tercetak.
- Pada kertas portrait, judul terpotong menjadi "...sampai 30/09" karena judul tidak ikut dikecilkan. Saat dicoba dengan orientasi landscape, judul tercetak utuh.

## Deklarasi Penggunaan AI

Alat: Claude (Anthropic) melalui Claude Code.

Keperluan: membantu membuat code sesuai instruksi modul (termasuk file `.form`), menjalankan eksperimen dan test, mengambil tangkapan layar, serta menyusun README ini.
