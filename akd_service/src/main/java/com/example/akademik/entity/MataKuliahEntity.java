package com.example.akademik.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;



@Entity
@Table(name="tbl_mata_kuliah")
public class MataKuliahEntity {
    @Id
    private Integer idMataKuliah;
    private String namaMataKuliah;
    private Integer sks;
    
    public Integer getIdMataKuliah() {
        return idMataKuliah;
    }
    public void setIdMataKuliah(Integer idMataKuliah) {
        this.idMataKuliah = idMataKuliah;
    }
    public String getNamaMataKuliah() {
        return namaMataKuliah;
    }
    public void setNamaMataKuliah(String namaMataKuliah) {
        this.namaMataKuliah = namaMataKuliah;
    }
    public Integer getSks() {
        return sks;
    }
    public void setSks(Integer sks) {
        this.sks = sks;
    }
}
