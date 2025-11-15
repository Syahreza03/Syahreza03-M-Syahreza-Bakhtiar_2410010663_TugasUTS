package utsbukualamat;

import java.io.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/**
 * FormBukuAlamat - versi perbaikan
 * Nama : M. Syahreza Bakhtiar
 * NPM  : 2410010663
 */

public class FormBukuAlamat extends javax.swing.JFrame {

    ArrayList<Kontak> daftarKontak = new ArrayList<>();
    DefaultTableModel model;

    public FormBukuAlamat() {
        initComponents();
        
        tblKontak.getSelectionModel().addListSelectionListener(event -> {
        int row = tblKontak.getSelectedRow();
        if (row >= 0) {
        txtNama.setText(model.getValueAt(row, 0).toString());
        txtTelepon.setText(model.getValueAt(row, 1).toString());
        txtEmail.setText(model.getValueAt(row, 2).toString());
        txtAlamat.setText(model.getValueAt(row, 3).toString());
        txtTanggalLahir.setText(model.getValueAt(row, 4).toString());
        cbKelamin.setSelectedItem(model.getValueAt(row, 5).toString());
        cbKategori.setSelectedItem(model.getValueAt(row, 6).toString());
        txtCatatan.setText(model.getValueAt(row, 7).toString());
    }
});
        
        // Agar TAB keluar dari JTextArea Alamat
txtAlamat.setFocusTraversalKeys(
        java.awt.KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS, 
        java.util.Collections.emptySet()
);

// Agar SHIFT+TAB juga keluar
txtAlamat.setFocusTraversalKeys(
        java.awt.KeyboardFocusManager.BACKWARD_TRAVERSAL_KEYS, 
        java.util.Collections.emptySet()
);

// Sama untuk textarea Catatan
txtCatatan.setFocusTraversalKeys(
        java.awt.KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS, 
        java.util.Collections.emptySet()
);

txtCatatan.setFocusTraversalKeys(
        java.awt.KeyboardFocusManager.BACKWARD_TRAVERSAL_KEYS, 
        java.util.Collections.emptySet()
);

        
    // Fokus traversal (Tab order)
        setFocusTraversalPolicy(new java.awt.FocusTraversalPolicy() {
             @Override
        public java.awt.Component getComponentAfter(java.awt.Container aContainer, java.awt.Component aComponent) {
        if (aComponent.equals(txtNama)) return txtTelepon;
        if (aComponent.equals(txtTelepon)) return txtEmail;
        if (aComponent.equals(txtEmail)) return txtAlamat;
        if (aComponent.equals(txtAlamat)) return txtTanggalLahir;
        if (aComponent.equals(txtTanggalLahir)) return cbKelamin;
        if (aComponent.equals(cbKelamin)) return cbKategori;
        if (aComponent.equals(cbKategori)) return txtCatatan;
        if (aComponent.equals(txtCatatan)) return btnTambah;
        if (aComponent.equals(btnTambah)) return btnEdit;
        if (aComponent.equals(btnEdit)) return btnHapus;
        if (aComponent.equals(btnHapus)) return btnSimpan;
        if (aComponent.equals(btnSimpan)) return btnMuat;
        if (aComponent.equals(btnMuat)) return btnExit;
        return txtNama;
            }

    @Override
            public java.awt.Component getComponentBefore(java.awt.Container aContainer, java.awt.Component aComponent) {
        if (aComponent.equals(txtTelepon)) return txtNama;
        if (aComponent.equals(txtEmail)) return txtTelepon;
        if (aComponent.equals(txtAlamat)) return txtEmail;
        if (aComponent.equals(txtTanggalLahir)) return txtAlamat;
        if (aComponent.equals(cbKelamin)) return txtTanggalLahir;
        if (aComponent.equals(cbKategori)) return cbKelamin;
        if (aComponent.equals(txtCatatan)) return cbKategori;
        if (aComponent.equals(btnTambah)) return txtCatatan;
        if (aComponent.equals(btnEdit)) return btnTambah;
        if (aComponent.equals(btnHapus)) return btnEdit;
        if (aComponent.equals(btnSimpan)) return btnHapus;
        if (aComponent.equals(btnMuat)) return btnSimpan;
        if (aComponent.equals(btnExit)) return btnMuat;
        return txtNama;
            }

    @Override
    public java.awt.Component getDefaultComponent(java.awt.Container aContainer) {
        return txtNama;
    }

    @Override
    public java.awt.Component getFirstComponent(java.awt.Container aContainer) {
        return txtNama;
    }

    @Override
    public java.awt.Component getLastComponent(java.awt.Container aContainer) {
        return btnExit;
    }
});
        
     // Inisialisasi model tabel dengan kolom baru (8 kolom)
        model = new DefaultTableModel(
            new String[]{"Nama", "Telepon", "Email", "Alamat", "Tanggal Lahir", "Kelamin", "Kategori", "Catatan"}, 0
        );
         // PENTING: pasangkan model ke JTable agar data muncul
        tblKontak.setModel(model);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblJudul = new javax.swing.JLabel();
        lblNama = new javax.swing.JLabel();
        txtNama = new javax.swing.JTextField();
        lblTelepon = new javax.swing.JLabel();
        txtTelepon = new javax.swing.JTextField();
        lblEmail = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        lblAlamat = new javax.swing.JLabel();
        JScrollPane = new javax.swing.JScrollPane();
        txtAlamat = new javax.swing.JTextArea();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblKontak = new javax.swing.JTable();
        btnTambah = new javax.swing.JButton();
        btnEdit = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnSimpan = new javax.swing.JButton();
        btnMuat = new javax.swing.JButton();
        btnExit = new javax.swing.JButton();
        lbTanggalLahir = new javax.swing.JLabel();
        txtTanggalLahir = new javax.swing.JTextField();
        lbJenisKelamin = new javax.swing.JLabel();
        cbKelamin = new javax.swing.JComboBox<>();
        lbKategori = new javax.swing.JLabel();
        cbKategori = new javax.swing.JComboBox<>();
        lbCatatan = new javax.swing.JLabel();
        jScrollCatatan = new javax.swing.JScrollPane();
        txtCatatan = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblJudul.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        lblJudul.setText("Aplikasi Buku Alamat – M. Syahreza Bakhtiar (2410010663)");

        lblNama.setText("Nama");

        lblTelepon.setText("Telepon");

        lblEmail.setText("Email");

        lblAlamat.setText("Alamat");

        JScrollPane.setName("scrollAlamat"); // NOI18N

        txtAlamat.setColumns(20);
        txtAlamat.setRows(5);
        JScrollPane.setViewportView(txtAlamat);

        tblKontak.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Nama", "Telepon", "Email", "Alamat", "Tanggal Lahir", "Jenis Kelamin", "Kategori", "Catatan"
            }
        ));
        jScrollPane1.setViewportView(tblKontak);

        btnTambah.setText("Tambah");
        btnTambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahActionPerformed(evt);
            }
        });

        btnEdit.setText("Ubah");
        btnEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditActionPerformed(evt);
            }
        });

        btnHapus.setText("Hapus");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        btnSimpan.setText("Simpan ke CSV");
        btnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanActionPerformed(evt);
            }
        });

        btnMuat.setText("Muat dari CSV");
        btnMuat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMuatActionPerformed(evt);
            }
        });

        btnExit.setText("Keluar");
        btnExit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExitActionPerformed(evt);
            }
        });

        lbTanggalLahir.setText("Tanggal Lahir");

        txtTanggalLahir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTanggalLahirActionPerformed(evt);
            }
        });

        lbJenisKelamin.setText("Jenis Kelamin");

        cbKelamin.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Laki-Laki", "Perempuan" }));

        lbKategori.setText("Kategori");

        cbKategori.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Keluarga", "Teman", "Kerja", "Lainnya" }));

        lbCatatan.setText("Catatan");

        txtCatatan.setColumns(20);
        txtCatatan.setRows(5);
        jScrollCatatan.setViewportView(txtCatatan);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(65, 65, 65)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblTelepon)
                            .addComponent(lblEmail)
                            .addComponent(lblAlamat)
                            .addComponent(lblNama, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(txtEmail, javax.swing.GroupLayout.DEFAULT_SIZE, 158, Short.MAX_VALUE)
                                            .addComponent(txtTelepon, javax.swing.GroupLayout.DEFAULT_SIZE, 158, Short.MAX_VALUE)
                                            .addComponent(txtNama))
                                        .addGap(11, 11, 11))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addGap(37, 37, 37)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                            .addComponent(cbKelamin, javax.swing.GroupLayout.Alignment.LEADING, 0, 88, Short.MAX_VALUE)
                                            .addComponent(cbKategori, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                        .addGap(30, 30, 30)))
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(JScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 8, Short.MAX_VALUE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(btnTambah)
                                .addGroup(layout.createSequentialGroup()
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addComponent(btnHapus, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(btnEdit, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGap(18, 18, 18)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(btnMuat, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(btnSimpan))))
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(lbTanggalLahir)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(txtTanggalLahir, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addComponent(lbJenisKelamin)
                                .addComponent(lbKategori)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(lbCatatan)
                                    .addGap(18, 18, 18)
                                    .addComponent(jScrollCatatan, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(196, 196, 196)
                        .addComponent(btnExit, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(329, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(163, Short.MAX_VALUE))))
            .addGroup(layout.createSequentialGroup()
                .addGap(230, 230, 230)
                .addComponent(lblJudul)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(4, 4, 4)
                .addComponent(lblJudul)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 314, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 111, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblNama)
                            .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblTelepon)
                            .addComponent(txtTelepon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblEmail)
                            .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblAlamat)
                            .addComponent(JScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 23, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbTanggalLahir)
                            .addComponent(txtTanggalLahir, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbJenisKelamin)
                            .addComponent(cbKelamin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbKategori)
                            .addComponent(cbKategori, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbCatatan)
                            .addComponent(jScrollCatatan, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 24, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 20, Short.MAX_VALUE)
                .addComponent(btnTambah)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(38, 38, 38)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnEdit)
                            .addComponent(btnExit))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnMuat)
                        .addGap(9, 9, 9)
                        .addComponent(btnHapus))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(btnSimpan)))
                .addGap(69, 69, 69))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahActionPerformed
        String nama = txtNama.getText().trim();
        String telepon = txtTelepon.getText().trim();
        String email = txtEmail.getText().trim();
        String alamat = txtAlamat.getText().trim();
        String tanggal = txtTanggalLahir.getText().trim();
        String kelamin = cbKelamin.getSelectedItem() != null ? cbKelamin.getSelectedItem().toString() : "";
        String kategori = cbKategori.getSelectedItem() != null ? cbKategori.getSelectedItem().toString() : "";
        String catatan = txtCatatan.getText().trim();

        if (nama.isEmpty() || telepon.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama dan Telepon wajib diisi!");
            return;
        }
        
        Kontak k = new Kontak(nama, telepon, email, alamat,
                      tanggal, kelamin, kategori, catatan);

        daftarKontak.add(k);

        model.addRow(new Object[]{
        nama, telepon, email, alamat, tanggal, kelamin, kategori, catatan
});
         resetForm();
        txtNama.requestFocus();
    }//GEN-LAST:event_btnTambahActionPerformed

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditActionPerformed
        int row = tblKontak.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data yang ingin diubah!");
            return;
        }

        Kontak k = daftarKontak.get(row);
        k.setNama(txtNama.getText());
        k.setTelepon(txtTelepon.getText());
        k.setEmail(txtEmail.getText());
        k.setAlamat(txtAlamat.getText());
        k.setTanggalLahir(txtTanggalLahir.getText());
        k.setKelamin(cbKelamin.getSelectedItem() != null ? cbKelamin.getSelectedItem().toString() : "");
        k.setKategori(cbKategori.getSelectedItem() != null ? cbKategori.getSelectedItem().toString() : "");
        k.setCatatan(txtCatatan.getText());

        model.setValueAt(k.getNama(), row, 0);
        model.setValueAt(k.getTelepon(), row, 1);
        model.setValueAt(k.getEmail(), row, 2);
        model.setValueAt(k.getAlamat(), row, 3);
        model.setValueAt(k.getTanggalLahir(), row, 4);
        model.setValueAt(k.getKelamin(), row, 5);
        model.setValueAt(k.getKategori(), row, 6);
        model.setValueAt(k.getCatatan(), row, 7);
        resetForm();
    }//GEN-LAST:event_btnEditActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        int row = tblKontak.getSelectedRow();
        if (row != -1) {
            daftarKontak.remove(row);
            model.removeRow(row);
        } else {
            JOptionPane.showMessageDialog(this, "Pilih data yang ingin dihapus!");
        }
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        try (PrintWriter pw = new PrintWriter(new FileWriter("buku_alamat.csv"))) {
            for (Kontak k : daftarKontak) {
                // simple CSV (tidak escape koma di field)
                pw.println(k.getNama() + "," + k.getTelepon() + "," + k.getEmail() + "," + k.getAlamat() + "," +
                        k.getTanggalLahir() + "," + k.getKelamin() + "," + k.getKategori() + "," + k.getCatatan());
            }
            JOptionPane.showMessageDialog(this, "Data berhasil disimpan ke CSV!");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnMuatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMuatActionPerformed
        File f = new File("buku_alamat.csv");
        if (!f.exists()) {
            JOptionPane.showMessageDialog(this, "File buku_alamat.csv tidak ditemukan.");
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            daftarKontak.clear();
            model.setRowCount(0);
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",", -1);
                if (data.length >= 8) {
                    Kontak k = new Kontak(data[0], data[1], data[2], data[3],
                            data[4], data[5], data[6], data[7]);
                    daftarKontak.add(k);
                    model.addRow(new Object[]{data[0], data[1], data[2], data[3],
                            data[4], data[5], data[6], data[7]});
                }
            }
            JOptionPane.showMessageDialog(this, "Data berhasil dimuat dari CSV!");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Gagal memuat: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnMuatActionPerformed

    private void btnExitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExitActionPerformed
    int pilihan = JOptionPane.showConfirmDialog(
            this,
            "Anda yakin ingin keluar?",
            "Konfirmasi Keluar",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
    );

    if (pilihan == JOptionPane.YES_OPTION) {
        System.exit(0);
    }        // TODO add your handling code here:
    }//GEN-LAST:event_btnExitActionPerformed

    private void txtTanggalLahirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTanggalLahirActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTanggalLahirActionPerformed
   
    

    private void resetForm() {
        txtNama.setText("");
        txtTelepon.setText("");
        txtEmail.setText("");
        txtAlamat.setText("");
        txtTanggalLahir.setText("");
        cbKelamin.setSelectedIndex(0);
        cbKategori.setSelectedIndex(0);
        txtCatatan.setText("");
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new FormBukuAlamat().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane JScrollPane;
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnExit;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnMuat;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnTambah;
    private javax.swing.JComboBox<String> cbKategori;
    private javax.swing.JComboBox<String> cbKelamin;
    private javax.swing.JScrollPane jScrollCatatan;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lbCatatan;
    private javax.swing.JLabel lbJenisKelamin;
    private javax.swing.JLabel lbKategori;
    private javax.swing.JLabel lbTanggalLahir;
    private javax.swing.JLabel lblAlamat;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblNama;
    private javax.swing.JLabel lblTelepon;
    private javax.swing.JTable tblKontak;
    private javax.swing.JTextArea txtAlamat;
    private javax.swing.JTextArea txtCatatan;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtNama;
    private javax.swing.JTextField txtTanggalLahir;
    private javax.swing.JTextField txtTelepon;
    // End of variables declaration//GEN-END:variables
  
}
