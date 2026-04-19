package com.example.akademik.payload.res;
public class JurusanPayloadRes {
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