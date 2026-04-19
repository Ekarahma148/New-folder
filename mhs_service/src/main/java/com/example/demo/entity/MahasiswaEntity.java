package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tbl_mahasiswa")
public class MahasiswaEntity {
    @Id
    private String nim;
    private String namaMhs;
    private Integer jurusanId;
    
    public String getNim() {
        return nim;
    }
    public void setNim(String nim) {
        this.nim = nim;
    }
    public String getNamaMhs() {
        return namaMhs;
    }
    public void setNamaMhs(String namaMhs) {
        this.namaMhs = namaMhs;
    }
    public Integer getJurusanId() {
        return jurusanId;
    }
    public void setJurusanId(Integer jurusanId) {
        this.jurusanId = jurusanId;
    }
    
}
