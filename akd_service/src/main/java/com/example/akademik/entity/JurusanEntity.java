package com.example.akademik.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table (name="tbl_jurusan")
public class JurusanEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idJurusan;
    private String namaJurusan;
    private String deskripsiJurusan;
    private String daftarMatkul;
    
    public Integer getIdJurusan() {
        return idJurusan;
    }
    public void setIdJurusan(Integer idJurusan) {
        this.idJurusan = idJurusan;
    }
    public String getNamaJurusan() {
        return namaJurusan;
    }
    public void setNamaJurusan(String namaJurusan) {
        this.namaJurusan = namaJurusan;
    }
    public String getDeskripsiJurusan() {
        return deskripsiJurusan;
    }
    public void setDeskripsiJurusan(String deskripsiJurusan) {
        this.deskripsiJurusan = deskripsiJurusan;
    }
    public String getDaftarMatkul() {
        return daftarMatkul;
    }
    public void setDaftarMatkul(String daftarMatkul) {
        this.daftarMatkul = daftarMatkul;
    }
}
