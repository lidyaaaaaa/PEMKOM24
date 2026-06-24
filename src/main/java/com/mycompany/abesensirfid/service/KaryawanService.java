/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.mycompany.abesensirfid.service;

import com.mongodb.client.model.Filters;
import com.mycompany.abesensirfid.dao.GenericDAO;
import com.mycompany.abesensirfid.gui.panel.KaryawanPanel;
import com.mycompany.abesensirfid.object.Karyawan;
import com.mycompany.abesensirfid.util.EncryptionUtils;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import org.bson.conversions.Bson;

/**
 * Service Layer Pengelolaan Logika CRUD Entitas Karyawan
 * @author mnish
 */
public class KaryawanService {

    private final GenericDAO<Karyawan> DAO;

    public KaryawanService() {
        this.DAO = new GenericDAO<>("karyawan", Karyawan.class);
    }

    /**
     * 1. CREATE: Fungsi untuk menyimpan data karyawan baru ke MongoDB
     */
    public void tambahKaryawan(Karyawan karyawanBaru) {
        DAO.save(karyawanBaru); 
    }

    public void tambahKaryawan(String uidRfid, String idKaryawan, String namaLengkap, String departemen) {
        Karyawan karyawanBaru = new Karyawan(uidRfid, idKaryawan, namaLengkap, departemen);
        DAO.save(karyawanBaru); 
    }

    /**
     * 2. READ (All Debug): Fungsi untuk mengambil semua data karyawan ke console log
     */
    public void tampilkanDaftarKaryawan() {
        List<Karyawan> daftar = DAO.findAll();
        System.out.println("--- Daftar Karyawan ---");
        for (Karyawan k : daftar) {
            System.out.println(k.toString()); 
        }
    }

    /**
     * 2. READ (GUI Render): Fungsi untuk mengambil data dan merender komponen Card ke Grid Panel UI
     */
    public void tampilKaryawan(JPanel panelTarget, String key) {
        List<Karyawan> daftarKaryawan;
        if (key.isEmpty()) {
            daftarKaryawan = DAO.findAll();
        } else {
            daftarKaryawan = cariKaryawan(key);
        }
        
        panelTarget.removeAll();
        panelTarget.setLayout(new BorderLayout());
        panelTarget.setBackground(new Color(68, 114, 196));

        JPanel gridPanel = new JPanel(new GridLayout(0, 3, 10, 10));
        gridPanel.setOpaque(false); 
        gridPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); 

        try {
            for (Karyawan k : daftarKaryawan) {
                JPanel cardPanel = new JPanel(new GridLayout(4, 1, 0, 0));
                cardPanel.setBackground(new Color(237, 125, 49)); 

                cardPanel.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(Color.MAGENTA, 1, true),
                        BorderFactory.createEmptyBorder(15, 15, 15, 15)
                ));

                JLabel lblNama = new JLabel("Nama: " + k.getNamaLengkap());
                lblNama.setForeground(Color.WHITE);

                // Mendekripsi ciphertext ID Karyawan agar tampil teks bersih riil di Card Komponen UI
                String plainId = EncryptionUtils.decrypt(k.getIdKaryawan());
                JLabel lblIDK = new JLabel("ID Karyawan: " + plainId); 
                lblIDK.setForeground(Color.WHITE);

                JLabel lblDept = new JLabel("Departmen: " + k.getDepartemen());
                lblDept.setForeground(Color.WHITE);

                JPanel controlPanel = new JPanel(new GridLayout(1, 2, 20, 15));
                controlPanel.setBackground(new Color(237, 125, 49));

                JButton tombolEdit = new JButton("Edit");
                tombolEdit.setBackground(Color.ORANGE);
                tombolEdit.setCursor(new Cursor(Cursor.HAND_CURSOR));
                
                // ➔ PERBAIKAN UTAMA: Hubungkan jembatan data aslinya (Plain Text) ke KaryawanPanel
                tombolEdit.addActionListener((ActionEvent e) -> {
                    KaryawanPanel panelForm = (KaryawanPanel) javax.swing.SwingUtilities.getAncestorOfClass(
                            KaryawanPanel.class, panelTarget
                    );
                    if (panelForm != null) {
                        panelForm.siapkanModeEdit(k, plainId);
                    }
                });

                JButton tombolDelete = new JButton("Delete");
                tombolDelete.setBackground(Color.RED);
                tombolDelete.setForeground(Color.WHITE);
                tombolDelete.setCursor(new Cursor(Cursor.HAND_CURSOR));
                tombolDelete.addActionListener((ActionEvent e) -> {
                    Object[] options = {"Ya, Hapus", "Batal"};
                    int choice = JOptionPane.showOptionDialog(
                            null, 
                            "Apakah Anda ingin menghapus data "+k.getNamaLengkap()+"?", 
                            "Konfirmasi Penghapusan", 
                            JOptionPane.YES_NO_OPTION, 
                            JOptionPane.QUESTION_MESSAGE, 
                            null, 
                            options, 
                            options[0] 
                    );

                    if (choice == JOptionPane.YES_OPTION) {
                        hapusKaryawan(k.getIdKaryawan());
                    }
                });

                controlPanel.add(tombolEdit);
                controlPanel.add(tombolDelete);

                cardPanel.add(lblNama);
                cardPanel.add(lblIDK);
                cardPanel.add(lblDept);
                cardPanel.add(controlPanel);

                gridPanel.add(cardPanel);
            }

            panelTarget.add(gridPanel, BorderLayout.NORTH);
            panelTarget.revalidate();
            panelTarget.repaint();
        } catch (Exception e) {
            System.out.println("Error rendering cards: " + e.getMessage());
        }
    }

    /**
     * 3. READ (One/Search): Mencari data karyawan dengan kriteria Regex (Case-Insensitive)
     */
    public List<Karyawan> cariKaryawan(String key) {
        List<Bson> filters = new ArrayList<>();
        for (Field field : Karyawan.class.getDeclaredFields()) {
            if (field.getName().equals("uidRfid")) {
                continue;
            }
            filters.add(Filters.regex(field.getName(), key, "i"));
        }
        return DAO.findMany(Filters.or(filters));
    }
    
    public Karyawan findByUid(String hashedUid) {
        Bson filter = Filters.eq("uidRfid", hashedUid);
        return DAO.findOne(filter);
    }

    /**
     * 4. UPDATE: Memperbarui data dokumen karyawan di MongoDB berdasarkan filter kriteria kuncinya
     */
    public void updateKaryawan(Karyawan newK) {
        // ➔ PERBAIKAN FILTER UPDATE: Menggunakan uidRfid (Hashed) sebagai filter pencarian utama yang bersifat unik
        Bson filter = Filters.eq("uidRfid", newK.getUidRfid());
        Karyawan k = DAO.findOne(filter);
        if (k != null) {
            DAO.update(filter, newK);
            KaryawanPanel.showData("");
            JOptionPane.showMessageDialog(null, "Data karyawan berhasil diperbarui!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Gagal memperbarui, data dokumen tidak ditemukan!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * 5. DELETE: Menghapus data dokumen karyawan berdasarkan ID Karyawan terenkripsi
     */
    public void hapusKaryawan(String idK) {
        Bson filter = Filters.eq("idKaryawan", idK);
        DAO.delete(filter); 
        KaryawanPanel.showData("");
        JOptionPane.showMessageDialog(null, "Data karyawan berhasil dihapus.", "Sukses", JOptionPane.INFORMATION_MESSAGE);
    }

    public long getTotalKaryawan() {
        if (DAO != null) {
            return DAO.findAll().size(); 
        }
        return 0;
    }
}