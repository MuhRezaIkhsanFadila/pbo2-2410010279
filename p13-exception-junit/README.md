d# P13 - Exception Handling dan Unit Test (SiPerpus)

Nama: M. Reza Ikhsan Fadila
NPM: 2410010279
Mata kuliah: Pemrograman Berbasis Objek 2

Proyek ini berisi aturan peminjaman buku (`PeminjamanService`) yang melempar custom exception `AturanPeminjamanException`, validasi isian (`Validator`), dan unit test JUnit 5. Service diuji memakai DAO di memori, sehingga test tidak memerlukan MySQL.

## Cara Menjalankan

1. Buka proyek di NetBeans. Koneksi internet diperlukan saat pertama kali menjalankan test karena Maven mengunduh JUnit.
2. Klik kanan proyek, pilih **Test** untuk menjalankan semua unit test.
3. Run `DemoPeminjaman` untuk melihat contoh exception dan log.

## Hasil Test

| Kelas test | Jumlah |
|---|---|
| `PeminjamanServiceTest` | 12 |
| `PerpanjanganTest` (latihan mandiri) | 4 |
| `ValidatorTest` | 17 |
| **Total** | **33 lulus** |

![Panel Test Results, 33 test lulus](screenshot/test-results.png)

## Latihan Mandiri: Method `perpanjang`

`perpanjang(int peminjamanId, LocalDate tanggal)` di `PeminjamanService` menambah 7 hari pada jatuh tempo, menyimpannya lewat `PeminjamanDao`, lalu mengembalikan data yang baru. Permintaan ditolak dengan `AturanPeminjamanException` pada kondisi berikut:

| Kondisi | Pesan |
|---|---|
| Id peminjaman tidak ada | Data peminjaman tidak ditemukan. |
| Buku sudah dikembalikan | Peminjaman tidak dapat diperpanjang karena buku sudah dikembalikan. |
| Tanggal melewati jatuh tempo | Peminjaman tidak dapat diperpanjang karena sudah melewati jatuh tempo (tanggal). |
| Selisih tanggal pinjam dan jatuh tempo lebih dari 7 hari | Peminjaman ini sudah pernah diperpanjang. Perpanjangan hanya boleh satu kali. |

Record `Peminjaman` ditambah method `denganJatuhTempo` untuk membuat salinan dengan jatuh tempo baru. Sebelum `perpanjang` ditulis, proyek gagal dikompilasi dengan pesan `cannot find symbol` di `PerpanjanganTest`. File test tidak diubah.

## Catatan Eksperimen Praktikum 6

Setiap eksperimen dijalankan satu per satu pada 29 test bawaan (sebelum latihan mandiri), lalu kode dikembalikan.

**1. `DENDA_PER_HARI` diubah menjadi 2000: 3 test gagal.**

```
hitungDendaSesuaiHariTerlambat  expected: <1000> but was: <2000>
hitungDendaSesuaiHariTerlambat  expected: <5000> but was: <10000>
kembaliTerlambatDikenaiDenda    expected: <3000> but was: <6000>
```

Test menyimpan nilai denda yang diharapkan sebagai angka tetap (Rp1.000 per hari), sehingga perubahan tarif langsung terdeteksi. Baris dengan denda 0 tetap lulus karena 0 dikali berapa pun hasilnya 0.

**2. `Math.max(0, hariTerlambat)` diganti `hariTerlambat`: 1 test gagal.**

```
hitungDendaSesuaiHariTerlambat  expected: <0> but was: <-2000>
```

Yang gagal adalah baris data `-2, 0`, yaitu buku dikembalikan 2 hari sebelum jatuh tempo. Tanpa `Math.max`, hari terlambat bernilai -2 sehingga dendanya menjadi minus Rp2.000, seolah-olah perpustakaan berutang kepada anggota. Test `kembaliTepatWaktu` tetap lulus karena buku dikembalikan tepat pada jatuh tempo (selisih 0). Jadi kesalahan ini hanya tertangkap karena ada data uji untuk pengembalian lebih awal.

**3. Pemeriksaan `sudahKembali()` pada `kembalikan` dijadikan komentar: 1 test gagal.**

```
kembalikanDuaKaliDitolak  Expected AturanPeminjamanException to be thrown, but nothing was thrown.
```

Tanpa pemeriksaan itu, pengembalian kedua diterima tanpa exception. Akibatnya stok buku akan bertambah dua kali untuk satu peminjaman.

**4. Anotasi `@BeforeEach` dihapus: 8 test gagal (1 failure, 7 error).**

```
pinjamDitolakJikaAnggotaTidakAda  Unexpected exception type thrown, expected: <AturanPeminjamanException>
                                  but was: <NullPointerException>
kembaliTepatWaktu                 NullPointer Cannot invoke "Anggota.id()" because "this.anggota" is null
pinjamDitolakJikaMencapaiBatas    NullPointer Cannot invoke "BukuDaoMemori.tambah(Buku)" because "this.bukuDao" is null
pinjamDitolakJikaStokHabis        NullPointer Cannot invoke "Buku.denganStok(int)" because "this.buku" is null
```

Empat error lainnya (`kembaliTerlambatDikenaiDenda`, `kembalikanDuaKaliDitolak`, `pinjamMengurangiStokDanMenetapkanJatuhTempo`, `tanggalKembaliSebelumPinjamDitolak`) pesannya sama dengan `kembaliTepatWaktu`. Method `siapkanData()` tidak lagi dipanggil JUnit, sehingga semua field masih `null`. `pinjamDitolakJikaAnggotaTidakAda` tercatat sebagai failure, bukan error, karena `assertThrows` menangkap exception tetapi jenisnya salah. Empat data `hitungDendaSesuaiHariTerlambat` tetap lulus karena `hitungDenda` adalah method static yang tidak memakai field tersebut.

## Deklarasi Penggunaan AI

Alat: Claude (Anthropic) melalui Claude Code.

Keperluan: membantu membuat code sesuai instruksi modul