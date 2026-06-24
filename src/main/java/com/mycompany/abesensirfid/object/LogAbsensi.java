package com.mycompany.abesensirfid.object;

import java.time.LocalDateTime;

/**
 * Model objek LogAbsensi untuk pemetaan dokumen MongoDB
 * @author mnish
 */
public class LogAbsensi {
    private String id;
    private String uid_hash;
    private String nama_karyawan;
    private String id_karyawan;
    private String departemen;
    private String status_shift;
    private LocalDateTime timestamp;
    private String status;

    // Konstruktor Kosong (Wajib ada untuk deserialisasi POJO Driver MongoDB)
    public LogAbsensi() {}

    // Konstruktor Lengkap untuk instansiasi cepat di Service
    public LogAbsensi(String id, String uid_hash, String nama_karyawan, String id_karyawan, String departemen, String status_shift, LocalDateTime timestamp, String status) {
        this.id = id;
        this.uid_hash = uid_hash;
        this.nama_karyawan = nama_karyawan;
        this.id_karyawan = id_karyawan;
        this.departemen = departemen;
        this.status_shift = status_shift;
        this.timestamp = timestamp;
        this.status = status;
    }

    // --- Getter dan Setter ---
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUid_hash() { return uid_hash; }
    public void setUid_hash(String uid_hash) { this.uid_hash = uid_hash; }

    public String getNama_karyawan() { return nama_karyawan; }
    public void setNama_karyawan(String nama_karyawan) { this.nama_karyawan = nama_karyawan; }

    public String getId_karyawan() { return id_karyawan; }
    public void setId_karyawan(String id_karyawan) { this.id_karyawan = id_karyawan; }

    public String getDepartemen() { return departemen; }
    public void setDepartemen(String departemen) { this.departemen = departemen; }

    public String getStatus_shift() { return status_shift; }
    public void setStatus_shift(String status_shift) { this.status_shift = status_shift; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}