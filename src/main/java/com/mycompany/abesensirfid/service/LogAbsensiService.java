package com.mycompany.abesensirfid.service;

import com.mycompany.abesensirfid.dao.GenericDAO;
import com.mycompany.abesensirfid.object.LogAbsensi;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Service untuk menjembatani penyimpanan log absensi ke MongoDB via GenericDAO
 * @author mnish
 */
public class LogAbsensiService {
    // Inisialisasi DAO untuk koleksi "attendance_logs"
    private final GenericDAO<LogAbsensi> logDAO = new GenericDAO<>("attendance_logs", LogAbsensi.class);
    
    /**
     * Menyimpan log absensi lengkap ke MongoDB
     */
    public void simpanLog(String hashedUid, String namaKaryawan, String idKaryawan, String departemen, String statusShift, String status) {
        
        // Membuat objek LogAbsensi baru sesuai urutan konstruktor lengkap
        LogAbsensi log = new LogAbsensi(
            UUID.randomUUID().toString(), 
            hashedUid, 
            namaKaryawan,
            idKaryawan,
            departemen,
            statusShift, 
            LocalDateTime.now(), 
            status 
        );
        
        logDAO.save(log); // Menyimpan objek POJO secara bersih ke MongoDB
    }
}