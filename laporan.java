/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package tokosembako;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author ASUS UX430UN
 */
public class laporan extends javax.swing.JPanel {

    /**
     * Creates new form laporan
     */
    public laporan() {
        initComponents();
    }

    private void tampilBarang() {

        DefaultTableModel model = new DefaultTableModel();

        model.addColumn("Kode");
        model.addColumn("Nama Barang");
        model.addColumn("Kategori");
        model.addColumn("Harga");
        model.addColumn("Stok");
        model.addColumn("Satuan");

        try {

            Connection conn = Tokosembako.getKoneksi();

            PreparedStatement pst = conn.prepareStatement(
                    "SELECT * FROM barang");

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                model.addRow(new Object[]{
                    rs.getString("kode_barang"),
                    rs.getString("nama_barang"),
                    rs.getString("kategori"),
                    rs.getInt("harga_satuan"),
                    rs.getInt("stok"),
                    rs.getString("satuan")
                });

            }

            jTable1.setModel(model);

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e.getMessage());

        }

    }

    private void tampilBarangMasuk() {

        DefaultTableModel model = new DefaultTableModel();

        model.addColumn("ID Masuk");
        model.addColumn("Tanggal");
        model.addColumn("Nama Barang");
        model.addColumn("Stok");
        model.addColumn("Jumlah Masuk");

        try {

            Connection conn = Tokosembako.getKoneksi();

            PreparedStatement pst = conn.prepareStatement(
                    "SELECT * FROM barang_masuk");

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                model.addRow(new Object[]{
                    rs.getString("id_masuk"),
                    rs.getDate("tanggal_masuk"),
                    rs.getString("nama_barang"),
                    rs.getInt("stok"),
                    rs.getInt("jumlah_masuk")
                });

            }

            jTable1.setModel(model);

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e.getMessage());

        }

    }

    private void tampilPenjualan() {

        DefaultTableModel model = new DefaultTableModel();

        model.addColumn("No Transaksi");
        model.addColumn("Tanggal");
        model.addColumn("Pelanggan");
        model.addColumn("Total");
        model.addColumn("Bayaran");
        model.addColumn("Kembalian");

        try {

            Connection conn = Tokosembako.getKoneksi();

            PreparedStatement pst = conn.prepareStatement(
                    "SELECT * FROM penjualan");

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                model.addRow(new Object[]{
                    rs.getString("no_transaksi"),
                    rs.getDate("tanggal_transaksi"),
                    rs.getString("nama_pelanggan"),
                    rs.getInt("total_transaksi"),
                    rs.getInt("bayaran"),
                    rs.getInt("kembalian")
                });

            }

            jTable1.setModel(model);

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e.getMessage());

        }

    }

    private void tampilStokBarang() {

        DefaultTableModel model = new DefaultTableModel();

        model.addColumn("Kode");
        model.addColumn("Nama Barang");
        model.addColumn("Kategori");
        model.addColumn("Stok");
        model.addColumn("Satuan");

        try {

            Connection conn = Tokosembako.getKoneksi();

            PreparedStatement pst = conn.prepareStatement(
                    "SELECT kode_barang,nama_barang,kategori,stok,satuan FROM barang");

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                model.addRow(new Object[]{
                    rs.getString("kode_barang"),
                    rs.getString("nama_barang"),
                    rs.getString("kategori"),
                    rs.getInt("stok"),
                    rs.getString("satuan")
                });

            }

            jTable1.setModel(model);

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e.getMessage());

        }

    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jToggleLaporanBarang = new javax.swing.JToggleButton();
        jToggleButtonLaporanTrokBarang = new javax.swing.JToggleButton();
        jToggleButtonLaporanBarangMasuk = new javax.swing.JToggleButton();
        jToggleButtonLaporanPenjualan = new javax.swing.JToggleButton();

        setBackground(new java.awt.Color(220, 155, 155));
        setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Laporan", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 3, 18), new java.awt.Color(255, 235, 204))); // NOI18N

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jToggleLaporanBarang.setBackground(new java.awt.Color(207, 236, 243));
        jToggleLaporanBarang.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jToggleLaporanBarang.setText("Laporan Barang");
        jToggleLaporanBarang.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jToggleLaporanBarangMouseClicked(evt);
            }
        });

        jToggleButtonLaporanTrokBarang.setBackground(new java.awt.Color(207, 236, 243));
        jToggleButtonLaporanTrokBarang.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jToggleButtonLaporanTrokBarang.setText("Laporan Stok Barang");
        jToggleButtonLaporanTrokBarang.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jToggleButtonLaporanTrokBarangMouseClicked(evt);
            }
        });

        jToggleButtonLaporanBarangMasuk.setBackground(new java.awt.Color(207, 236, 243));
        jToggleButtonLaporanBarangMasuk.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jToggleButtonLaporanBarangMasuk.setText("Laporan Barang Masuk");
        jToggleButtonLaporanBarangMasuk.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jToggleButtonLaporanBarangMasukMouseClicked(evt);
            }
        });

        jToggleButtonLaporanPenjualan.setBackground(new java.awt.Color(207, 236, 243));
        jToggleButtonLaporanPenjualan.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jToggleButtonLaporanPenjualan.setText("Laporan Penjualan");
        jToggleButtonLaporanPenjualan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jToggleButtonLaporanPenjualanMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jToggleButtonLaporanBarangMasuk, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jToggleLaporanBarang, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jToggleButtonLaporanPenjualan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jToggleButtonLaporanTrokBarang, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 44, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 679, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(jToggleLaporanBarang, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(40, 40, 40)
                .addComponent(jToggleButtonLaporanBarangMasuk, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(40, 40, 40)
                .addComponent(jToggleButtonLaporanPenjualan, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(38, 38, 38)
                .addComponent(jToggleButtonLaporanTrokBarang, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 468, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jToggleLaporanBarangMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jToggleLaporanBarangMouseClicked
        // TODO add your handling code here:
        tampilBarang();
    }//GEN-LAST:event_jToggleLaporanBarangMouseClicked

    private void jToggleButtonLaporanBarangMasukMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jToggleButtonLaporanBarangMasukMouseClicked
        // TODO add your handling code here:
        tampilBarangMasuk();
    }//GEN-LAST:event_jToggleButtonLaporanBarangMasukMouseClicked

    private void jToggleButtonLaporanPenjualanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jToggleButtonLaporanPenjualanMouseClicked
        // TODO add your handling code here:
        tampilPenjualan();
    }//GEN-LAST:event_jToggleButtonLaporanPenjualanMouseClicked

    private void jToggleButtonLaporanTrokBarangMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jToggleButtonLaporanTrokBarangMouseClicked
        // TODO add your handling code here:
        tampilStokBarang();
    }//GEN-LAST:event_jToggleButtonLaporanTrokBarangMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JToggleButton jToggleButtonLaporanBarangMasuk;
    private javax.swing.JToggleButton jToggleButtonLaporanPenjualan;
    private javax.swing.JToggleButton jToggleButtonLaporanTrokBarang;
    private javax.swing.JToggleButton jToggleLaporanBarang;
    // End of variables declaration//GEN-END:variables
}
