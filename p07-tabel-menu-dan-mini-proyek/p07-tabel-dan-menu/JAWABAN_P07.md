# Jawaban Eksperimen P07

M. Reza Ikhsan Fadila / 2410010279
Proyek: `p07-tabel-dan-menu`



## 1. `fireTableRowsInserted(baris, baris);` dikomentari, lalu tambah kontak baru

Kontak barunya tidak muncul di tabel. Datanya tetap masuk ke `List` jadi jumlah di model 6, tapi
tabel masih menampilkan 5 baris.

Tabel tidak menyimpan data. Dia baru tahu ada perubahan kalau model memanggil `fireTable...`.
Tanpa panggilan itu, tampilan ketinggalan dari data yang sebenarnya.

## 2. `barisTerpilih()` diganti jadi `return kontakTable.getSelectedRow();`, cari "ah", pilih Ahmad Fauzi, Hapus, lalu No

Dialog konfirmasinya bunyinya "Hapus kontak Budi Santoso?", bukan Ahmad Fauzi.

Setelah dicari "ah", Ahmad Fauzi ada di baris tampilan 1 tapi di model baris 2. Angka 1 tadi
langsung dipakai, jadi `model.get(1)` keluar Budi Santoso. Saya pilih No, jadi tidak ada yang
terhapus. Kalau tadi pilih Yes, orang yang salah yang hilang.

## 3. `super(pemilik, judul, true)` diubah jadi `false`, lalu jendela utama diklik saat dialog terbuka

Dialognya jadi tidak modal, jendela utama masih bisa dipakai. Kontak yang diisi di dialog tidak
muncul di tabel.

Karena tidak modal, `setVisible(true)` langsung kembali tanpa menunggu dialog ditutup.
`tampilkan()` mengembalikan `hasil` yang masih `null`, jadi `if (baru != null)` tidak pernah jalan
dan `model.tambah(baru)` tidak dipanggil.

## 4. Menekan Ctrl+N, Ctrl+E, dan Ctrl+D

Ctrl+N selalu membuka dialog Tambah. Ctrl+E dan Ctrl+D diam saja kalau belum ada baris yang dipilih.

`perbaruiTombol()` mematikan `ubahItem` dan `hapusItem` saat tidak ada baris terpilih, dan item menu
yang mati tidak menjalankan acceleratornya. `tambahItem` tidak pernah dimatikan, makanya Ctrl+N
selalu jalan.

## 5. Accelerator `hapusItem` diubah jadi tombol Delete tanpa Ctrl

Yang berubah di `initComponents()` cuma baris ini:

```java
// sebelum
hapusItem.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_D, java.awt.event.InputEvent.CTRL_DOWN_MASK));
// sesudah
hapusItem.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_DELETE, 0));
```

Dua bagian yang berubah: `VK_D` jadi `VK_DELETE`, dan `CTRL_DOWN_MASK` jadi `0`. Di berkas
`AplikasiKontak.form` nilainya ikut berubah juga.

## 6. Atribut diubah jadi `private KontakTableModel model;` dan diisi setelah `initComponents()`

Yang muncul: `java.lang.IllegalArgumentException: Cannot set a null TableModel`, dari
`kontakTable.setModel(model)` di dalam `initComponents()`.

`initComponents()` dijalankan di awal konstruktor, dan saat itu `model` masih `null` karena
`model = new KontakTableModel();` baru dieksekusi sesudahnya. Makanya model harus dibuat langsung
di deklarasinya.
