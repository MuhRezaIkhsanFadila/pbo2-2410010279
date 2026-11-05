/*
 * Nama  : M. Reza Ikhsan Fadila
 * NPM   : 2410010279
 */
package id.ac.uniska.pbo2.uts;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;


public class NilaiMahasiswaTableModel extends AbstractTableModel {

    private static final String[] KOLOM = {
        "NPM", "Nama", "Tugas", "UTS", "UAS", "Akhir", "Huruf"
    };
    private final List<NilaiMahasiswa> daftar = new ArrayList<>();

    @Override
    public int getRowCount() {
        return daftar.size();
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
    public Object getValueAt(int baris, int kolom) {
        NilaiMahasiswa m = daftar.get(baris);
        return switch (kolom) {
            case 0 -> m.getNpm();
            case 1 -> m.getNama();
            case 2 -> m.getNilaiTugas();
            case 3 -> m.getNilaiUts();
            case 4 -> m.getNilaiUas();
            case 5 -> NilaiMahasiswa.formatNilai(m.getNilaiAkhir());
            default -> m.getHurufMutu();
        };
    }

    public NilaiMahasiswa get(int baris) {
        return daftar.get(baris);
    }

   
    public NilaiMahasiswa cariNpm(String npm) {
        for (NilaiMahasiswa m : daftar) {
            if (m.getNpm().equals(npm)) {
                return m;
            }
        }
        return null;
    }

    public void tambah(NilaiMahasiswa mahasiswa) {
        daftar.add(mahasiswa);
        int baris = daftar.size() - 1;
        fireTableRowsInserted(baris, baris);
    }

   
    public double rataRataAkhir() {
        if (daftar.isEmpty()) {
            return 0;
        }
        double jumlah = 0;
        for (NilaiMahasiswa m : daftar) {
            jumlah += m.getNilaiAkhir();
        }
        return jumlah / daftar.size();
    }
}
