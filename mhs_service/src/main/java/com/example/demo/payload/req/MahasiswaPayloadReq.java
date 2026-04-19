package com.example.demo.payload.req;

public class MahasiswaPayloadReq {
     private String nimReq;
    private String namaMhsReq;
    private Integer jurusanIdReq;
    
    public String getNimReq() {
        return nimReq;
    }
    public void setNimReq(String nimReq) {
        this.nimReq = nimReq;
    }
    public String getNamaMhsReq() {
        return namaMhsReq;
    }
    public void setNamaMhsReq(String namaMhsReq) {
        this.namaMhsReq = namaMhsReq;
    }
    public Integer getJurusanIdReq() {
        return jurusanIdReq;
    }
    public void setJurusanIdReq(Integer jurusanIdReq) {
        this.jurusanIdReq = jurusanIdReq;
    }
}
