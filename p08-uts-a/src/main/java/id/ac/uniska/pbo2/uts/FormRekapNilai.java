/*
 * Nama  : M. Reza Ikhsan Fadila
 * NPM   : 2410010279
 */
package id.ac.uniska.pbo2.uts;

import com.formdev.flatlaf.FlatLaf;
import com.formdev.flatlaf.FlatLightLaf;
import java.awt.Color;


public class FormRekapNilai extends javax.swing.JFrame {

   
    private final NilaiMahasiswaTableModel model = new NilaiMahasiswaTableModel();

    public FormRekapNilai() {
        initComponents();
    
        judulLabel.putClientProperty("FlatLaf.styleClass", "h2");
        pesanLabel.setForeground(warnaKesalahan());
        pesanLabel.putClientProperty("FlatLaf.styleClass", "small");
        npmField.putClientProperty("JTextField.placeholderText", "Contoh: 2410010001");
        namaField.putClientProperty("JTextField.placeholderText", "Nama lengkap");
        tugasField.putClientProperty("JTextField.placeholderText", "0 - 100");
        utsField.putClientProperty("JTextField.placeholderText", "0 - 100");
        uasField.putClientProperty("JTextField.placeholderText", "0 - 100");
        getRootPane().setDefaultButton(simpanButton);
        nilaiTable.getColumnModel().getColumn(1).setPreferredWidth(180);
        perbaruiRingkasan();
        setSize(720, 520);
        setMinimumSize(new java.awt.Dimension(620, 440));
        setLocationRelativeTo(null);
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        headerPanel = new javax.swing.JPanel();
        judulLabel = new javax.swing.JLabel();
        isiPanel = new javax.swing.JPanel();
        formPanel = new javax.swing.JPanel();
        npmLabel = new javax.swing.JLabel();
        npmField = new javax.swing.JTextField();
        namaLabel = new javax.swing.JLabel();
        namaField = new javax.swing.JTextField();
        tugasLabel = new javax.swing.JLabel();
        tugasField = new javax.swing.JTextField();
        utsLabel = new javax.swing.JLabel();
        utsField = new javax.swing.JTextField();
        uasLabel = new javax.swing.JLabel();
        uasField = new javax.swing.JTextField();
        tombolPanel = new javax.swing.JPanel();
        bersihkanButton = new javax.swing.JButton();
        pesanLabel = new javax.swing.JLabel();
        tabelScroll = new javax.swing.JScrollPane();
        nilaiTable = new javax.swing.JTable();
        simpanButton = new javax.swing.JButton();
        ringkasanLabel = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Rekap Nilai Mahasiswa");

        headerPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 16, 4, 16));
        headerPanel.setLayout(new java.awt.BorderLayout());

        judulLabel.setText("Rekap Nilai Mahasiswa");
        headerPanel.add(judulLabel, java.awt.BorderLayout.WEST);

        getContentPane().add(headerPanel, java.awt.BorderLayout.NORTH);

        isiPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 16, 0, 16));
        isiPanel.setLayout(new java.awt.BorderLayout(0, 10));

        formPanel.setLayout(new java.awt.GridBagLayout());

        npmLabel.setLabelFor(npmField);
        npmLabel.setText("NPM");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 0, 0, 12);
        formPanel.add(npmLabel, gridBagConstraints);

        npmField.setColumns(20);
        npmField.setToolTipText("Tepat 10 digit angka");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 0, 0, 0);
        formPanel.add(npmField, gridBagConstraints);

        namaLabel.setLabelFor(namaField);
        namaLabel.setText("Nama");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 0, 0, 12);
        formPanel.add(namaLabel, gridBagConstraints);

        namaField.setColumns(20);
        namaField.setToolTipText("Wajib diisi");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.gridwidth = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 0, 0, 0);
        formPanel.add(namaField, gridBagConstraints);

        tugasLabel.setLabelFor(tugasField);
        tugasLabel.setText("Nilai Tugas");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 0, 0, 12);
        formPanel.add(tugasLabel, gridBagConstraints);

        tugasField.setColumns(8);
        tugasField.setToolTipText("Angka bulat 0 sampai 100");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 0, 0, 0);
        formPanel.add(tugasField, gridBagConstraints);

        utsLabel.setLabelFor(utsField);
        utsLabel.setText("Nilai UTS");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 12, 0, 12);
        formPanel.add(utsLabel, gridBagConstraints);

        utsField.setColumns(8);
        utsField.setToolTipText("Angka bulat 0 sampai 100");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 0, 0, 0);
        formPanel.add(utsField, gridBagConstraints);

        uasLabel.setLabelFor(uasField);
        uasLabel.setText("Nilai UAS");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 0, 0, 12);
        formPanel.add(uasLabel, gridBagConstraints);

        uasField.setColumns(8);
        uasField.setToolTipText("Angka bulat 0 sampai 100");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 0, 0, 0);
        formPanel.add(uasField, gridBagConstraints);

        tombolPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 0));

        bersihkanButton.setText("Bersihkan");
        bersihkanButton.addActionListener(this::bersihkanButtonActionPerformed);
        tombolPanel.add(bersihkanButton);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.gridwidth = 4;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(12, 0, 0, 0);
        formPanel.add(tombolPanel, gridBagConstraints);

        pesanLabel.setText(" ");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.gridwidth = 4;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 0, 0, 0);
        formPanel.add(pesanLabel, gridBagConstraints);

        isiPanel.add(formPanel, java.awt.BorderLayout.PAGE_START);

        nilaiTable.setModel(model);
        tabelScroll.setViewportView(nilaiTable);

        isiPanel.add(tabelScroll, java.awt.BorderLayout.CENTER);

        simpanButton.setText("Simpan");
        simpanButton.addActionListener(this::simpanButtonActionPerformed);
        isiPanel.add(simpanButton, java.awt.BorderLayout.PAGE_END);

        getContentPane().add(isiPanel, java.awt.BorderLayout.CENTER);

        ringkasanLabel.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 16, 12, 16));
        ringkasanLabel.setText("Jumlah mahasiswa: 0, rata-rata nilai akhir: 0,00");
        getContentPane().add(ringkasanLabel, java.awt.BorderLayout.SOUTH);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void simpanButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_simpanButtonActionPerformed
        simpan();
    }//GEN-LAST:event_simpanButtonActionPerformed

    private void bersihkanButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bersihkanButtonActionPerformed
        bersihkan();
    }//GEN-LAST:event_bersihkanButtonActionPerformed

   
    private void simpan() {
        String npm = npmField.getText().trim();
        String nama = namaField.getText().trim();

        if (!npm.matches("\\d{10}")) {
            tampilkanKesalahan(npmField, "NPM harus 10 digit angka");
            return;
        }
        if (nama.isEmpty()) {
            tampilkanKesalahan(namaField, "Nama wajib diisi");
            return;
        }

        Integer tugas = bacaNilai(tugasField, "Nilai Tugas");
        if (tugas == null) {
            return;
        }
        Integer uts = bacaNilai(utsField, "Nilai UTS");
        if (uts == null) {
            return;
        }
        Integer uas = bacaNilai(uasField, "Nilai UAS");
        if (uas == null) {
            return;
        }

        model.tambah(new NilaiMahasiswa(npm, nama, tugas, uts, uas));
        perbaruiRingkasan();
        bersihkan();
    }

    private Integer bacaNilai(javax.swing.JTextField field, String namaNilai) {
        try {
            int nilai = Integer.parseInt(field.getText().trim());
            if (nilai < 0 || nilai > 100) {
                tampilkanKesalahan(field, namaNilai + " harus angka bulat 0 sampai 100");
                return null;
            }
            return nilai;
        } catch (NumberFormatException e) {
            tampilkanKesalahan(field, namaNilai + " harus angka bulat 0 sampai 100");
            return null;
        }
    }

    private void tampilkanKesalahan(javax.swing.JTextField field, String pesan) {
        pesanLabel.setText(pesan);
        field.requestFocusInWindow();
    }

    private void bersihkan() {
        npmField.setText("");
        namaField.setText("");
        tugasField.setText("");
        utsField.setText("");
        uasField.setText("");
        pesanLabel.setText(" ");
        npmField.requestFocusInWindow();
    }

    private void perbaruiRingkasan() {
        ringkasanLabel.setText("Jumlah mahasiswa: " + model.getRowCount()
                + ", rata-rata nilai akhir: "
                + NilaiMahasiswa.formatNilai(model.rataRataAkhir()));
    }

    private static Color warnaKesalahan() {
        return FlatLaf.isLafDark() ? new Color(0xFF8A80) : new Color(0xC62828);
    }

    public static void main(String[] args) {
        FlatLightLaf.setup();
        java.awt.EventQueue.invokeLater(() -> new FormRekapNilai().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bersihkanButton;
    private javax.swing.JPanel formPanel;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JPanel isiPanel;
    private javax.swing.JLabel judulLabel;
    private javax.swing.JTextField namaField;
    private javax.swing.JLabel namaLabel;
    private javax.swing.JTable nilaiTable;
    private javax.swing.JTextField npmField;
    private javax.swing.JLabel npmLabel;
    private javax.swing.JLabel pesanLabel;
    private javax.swing.JLabel ringkasanLabel;
    private javax.swing.JButton simpanButton;
    private javax.swing.JScrollPane tabelScroll;
    private javax.swing.JPanel tombolPanel;
    private javax.swing.JTextField tugasField;
    private javax.swing.JLabel tugasLabel;
    private javax.swing.JTextField uasField;
    private javax.swing.JLabel uasLabel;
    private javax.swing.JTextField utsField;
    private javax.swing.JLabel utsLabel;
    // End of variables declaration//GEN-END:variables
}
