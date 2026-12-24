package id.ac.uniska.pbo2.siperpus.dao;

import id.ac.uniska.pbo2.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.siperpus.model.RekapBuku;
import id.ac.uniska.pbo2.siperpus.model.StatusPeminjaman;
import java.time.LocalDate;
import java.util.List;

/** Kontrak query laporan yang menggabungkan tabel peminjaman, anggota, dan buku. */
public interface LaporanDao {

    /** Peminjaman yang bukunya belum dikembalikan, diurutkan dari jatuh tempo terdekat. */
    List<BarisLaporan> peminjamanAktif();

    /**
     * Peminjaman dengan tanggal pinjam dalam rentang dan status tertentu.
     * Tanggal acuan dipakai untuk menentukan status Terlambat.
     */
    List<BarisLaporan> peminjaman(LocalDate dari, LocalDate sampai,
            StatusPeminjaman status, LocalDate acuan);

    /** Jumlah peminjaman dan total denda per buku dalam rentang tanggal pinjam. */
    List<RekapBuku> rekapBuku(LocalDate dari, LocalDate sampai);
}
