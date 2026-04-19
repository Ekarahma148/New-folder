package com.example.demo.service;

import com.example.demo.payload.req.MahasiswaPayloadReq;
import com.example.demo.payload.res.MahasiswaPayloadRes;

public interface MahasiswaService {
    public MahasiswaPayloadRes getDataMahasiswa(MahasiswaPayloadReq payload) throws Exception;
}
