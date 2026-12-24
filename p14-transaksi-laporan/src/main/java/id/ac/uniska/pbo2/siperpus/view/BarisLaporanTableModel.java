package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.siperpus.util.Format;
import java.time.LocalDate;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 * Tabel peminjaman untuk halaman Peminjaman dan Laporan. Denda disimpan sebagai angka (Long)
 * agar dapat dijumlahkan saat diekspor; tampilan rupiah diurus RupiahRenderer.
 */
public class BarisLaporanTableModel extends AbstractTableModel {

    private static final String[] KOLOM = {"ID", "NPM", "Nama", "Kode", "Judul",
        "Tanggal Pinjam", "Jatuh Tempo", "Tanggal Kembali", "Status", "Denda"};
    private List<BarisLaporan> data = List.of();
    private LocalDate acuan = LocalDate.now();

    /** Status Terlambat dihitung terhadap tanggal acuan, biasanya hari ini. */
    public void setData(List<BarisLaporan> dataBaru, LocalDate acuanBaru) {
        data = List.copyOf(dataBaru);
        acuan = acuanBaru;
        fireTableDataChanged();
    }

    public BarisLaporan get(int baris) {
        return data.get(baris);
    }

    @Override
    public int getRowCount() {
        return data.size();
    }

    @Override
    public int getColumnCount() {
        return KOLOM.length;
    }

    @Override
    public String getColumnName(int kolom) {
        return KOLOM[kolom];
    }

    @Override
    public Class<?> getColumnClass(int kolom) {
        return switch (kolom) {
            case 0 -> Integer.class;
            case 9 -> Long.class;
            default -> String.class;
        };
    }

    @Override
    public Object getValueAt(int baris, int kolom) {
        BarisLaporan b = data.get(baris);
        return switch (kolom) {
            case 0 -> b.idPeminjaman();
            case 1 -> b.npm();
            case 2 -> b.namaAnggota();
            case 3 -> b.kodeBuku();
            case 4 -> b.judulBuku();
            case 5 -> Format.tanggal(b.tanggalPinjam());
            case 6 -> Format.tanggal(b.jatuhTempo());
            case 7 -> Format.tanggal(b.tanggalKembali());
            case 8 -> b.status(acuan);
            default -> b.denda();
        };
    }
}
