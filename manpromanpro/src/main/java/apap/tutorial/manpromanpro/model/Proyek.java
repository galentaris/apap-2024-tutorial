package apap.tutorial.manpromanpro.model;

import java.util.Date;
import java.util.UUID;

public class Proyek {
    UUID id;
    String nama;
    Date tanggalMulai;
    Date tanggalSelesai;
    String status;
    String developer;

    public Proyek(UUID id, String nama, Date tanggalMulai, Date tanggalSelesai, String status, String developer) {
        this.id = id;
        this.nama = nama;
        this.tanggalMulai = tanggalMulai;
        this.tanggalSelesai = tanggalSelesai;
        this.status = status;
        this.developer = developer;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public Date getTanggalMulai() {
        return tanggalMulai;
    }

    public void setTanggalMulai(Date tanggalMulai) {
        this.tanggalMulai = tanggalMulai;
    }

    public Date getTanggalSelesai() {
        return tanggalSelesai;
    }
    
    public void setTanggalSelesai(Date tanggalSelesai) {
        this.tanggalSelesai = tanggalSelesai;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public String getDeveloper() {
        return developer;
    }
    
    public void setDeveloper(String developer) {
        this.developer = developer;
    }
    
    public boolean compareDate(Date tanggalMulai, Date tanggalSelesai) {
        int comparison = tanggalMulai.compareTo(tanggalSelesai);

        //Saat tanggalMulai lebih dari tanggalSelesai
        if (comparison > 0) {
            return true;
        }

        return false;
    }

}
