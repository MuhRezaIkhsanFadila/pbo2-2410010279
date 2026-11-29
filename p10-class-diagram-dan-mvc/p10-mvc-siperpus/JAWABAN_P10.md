# Jawaban Eksperimen P10

M. Reza Ikhsan Fadila / 2410010279
Proyek: `p10-mvc-siperpus`

## 1. `denganContoh()` diganti `new BukuDaoMemori()`

Tabel kosong, label status berbunyi "Menampilkan 0 buku", tombol Ubah dan Hapus mati karena belum
ada baris. Yang diubah hanya satu baris di `AplikasiBuku`: `BukuDaoMemori.denganContoh()` jadi
`new BukuDaoMemori()`.

Kelas lain tidak perlu disentuh karena data contoh memang hanya urusan DAO. View dan controller
tidak tahu isi awal database.

## 2. Menambah buku berkode PBO-001

Pesan yang muncul: "Kode PBO-001 sudah dipakai buku lain." Setelah pesan ditutup, dialog Tambah
terbuka lagi dengan isian yang tadi, bukan form kosong, jadi kode bisa langsung diperbaiki.
Jumlah buku tetap 5.

Dialog kedua itu `tampilkanDialog("Tambah Buku", isian)` di dalam `while (true)`, dan `isian` masih
berisi buku yang gagal disimpan. Kalau tombol Batal ditekan, `tampilkan()` mengembalikan `null` dan
controller langsung `return`.

## 3. `dao.hapus` dipindah ke dalam `PanelBuku`

`PanelBuku` harus menambah import `id.ac.uniska.pbo2.siperpus.dao.BukuDao`, karena kelas itu ada di
paket lain. Tanpa baris import itu kompilasi gagal: `cannot find symbol: class BukuDao`.

Yang dilanggar: view jadi bergantung pada cara data disimpan. Aturan modul "view tidak memanggil DAO
secara langsung" dibuat supaya tampilan bisa dipakai ulang, dan mengganti DAO ke MySQL tidak
menyentuh kode tampilan. Kalau `PanelBuku` yang menghapus, setiap perubahan penyimpanan ikut
memaksa form diubah, dan `PanelBuku` tidak bisa diuji tanpa DAO.

## 4. Menambah `List<Buku> stokHabis();` pada interface `BukuDao`

`BukuDaoMemori` langsung gagal dikompilasi:

```
BukuDaoMemori is not abstract and does not override abstract method stokHabis() in BukuDao
```

Interface hanya menulis kontrak. Semua kelas yang `implements BukuDao` wajib mengisi method itu,
dan `BukuDaoMemori` adalah satu-satunya implementasi di proyek ini. Selama method belum ditulis,
kelasnya dianggap belum memenuhi kontrak.

## 5. Tombol Cetak di `tombolPanel` tanpa event

Yang perlu diubah agar tombol itu bekerja: `BukuController`, ditambah getter `getCetakButton()` di
`PanelBuku` sebagai jalan masuk. Controller yang memasang `addActionListener` dan memanggil DAO.

Bukan `PanelBuku`, karena cetak butuh data dari DAO, dan view tidak boleh mengenal DAO. Kalau
logika cetak ditaruh di `PanelBuku`, aturan MVC yang baru saja dipakai di praktikum ini langsung
dilanggar, sama seperti eksperimen 3.
