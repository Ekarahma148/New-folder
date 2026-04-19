package com.example.demo.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.MahasiswaEntity;
import com.example.demo.payload.req.MahasiswaPayloadReq;
import com.example.demo.payload.res.MahasiswaPayloadRes;
import com.example.demo.repository.MahasiswaRepository;
import com.example.demo.service.MahasiswaService;

@Service
public class MahasiswaServiceImpl implements MahasiswaService {

    @Autowired
    MahasiswaRepository mahasiswaRepository;

    @Override
    public MahasiswaPayloadRes getDataMahasiswa(MahasiswaPayloadReq payload) throws Exception {

        MahasiswaPayloadRes res = new MahasiswaPayloadRes();

        try {
            MahasiswaEntity ent =
                    mahasiswaRepository.getMahasiswaByNim(payload.getNimReq());

            if (ent == null) {
                throw new Exception(
                        "Data mahasiswa dengan NIM tersebut tidak ditemukan");
            } else {
                res.setNimRes(ent.getNim());
                res.setNamaMhsRes(ent.getNamaMhs());
                res.setJurusanIdRes(ent.getJurusanId());
            }

        } catch (Exception e) {
            throw e;
        }

        return res;
    }
}
