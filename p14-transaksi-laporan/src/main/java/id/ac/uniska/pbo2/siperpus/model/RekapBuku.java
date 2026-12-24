package id.ac.uniska.pbo2.siperpus.model;

/** Satu baris rekap per buku: jumlah peminjaman dan total denda dalam rentang tanggal. */
public record RekapBuku(String kode, String judul, int jumlahPinjam, long totalDenda) {
}
