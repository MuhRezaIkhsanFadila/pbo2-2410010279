/*
 * Nama  : M. Reza Ikhsan Fadila
 * NPM   : 2410010279
 */
package id.ac.uniska.pbo2.uts;

import java.util.Locale;


public class NilaiMahasiswa {

   
    private static final int BOBOT_TUGAS = 30;
    private static final int BOBOT_UTS = 30;
    private static final int BOBOT_UAS = 40;

    private final String npm;
    private final String nama;
    private final int nilaiTugas;
    private final int nilaiUts;
    private final int nilaiUas;

    public NilaiMahasiswa(String npm, String nama, int nilaiTugas, int nilaiUts, int nilaiUas) {
        this.npm = npm;
        this.nama = nama;
        this.nilaiTugas = nilaiTugas;
        this.nilaiUts = nilaiUts;
        this.nilaiUas = nilaiUas;
    }

    public String getNpm() {
        return npm;
    }

    public String getNama() {
        return nama;
    }

    public int getNilaiTugas() {
        return nilaiTugas;
    }

    public int getNilaiUts() {
        return nilaiUts;
    }

    public int getNilaiUas() {
        return nilaiUas;
    }


    
    public double getNilaiAkhir() {
        return (BOBOT_TUGAS * nilaiTugas + BOBOT_UTS * nilaiUts + BOBOT_UAS * nilaiUas) / 100.0;
    }

    
    public String getHurufMutu() {
        double akhir = getNilaiAkhir();
        if (akhir >= 80) {
            return "A";
        }
        if (akhir >= 75) {
            return "B+";
        }
        if (akhir >= 70) {
            return "B";
        }
        if (akhir >= 65) {
            return "C+";
        }
        if (akhir >= 60) {
            return "C";
        }
        if (akhir >= 40) {
            return "D";
        }
        return "E";
    }

    
    public static String formatNilai(double nilai) {
        return String.format(Locale.of("id", "ID"), "%.2f", nilai);
    }

    @Override
    public String toString() {
        return npm + " - " + nama + " (" + formatNilai(getNilaiAkhir()) + ", " + getHurufMutu() + ")";
    }
}
