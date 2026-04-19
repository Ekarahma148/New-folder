package com.example.akademik.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.akademik.entity.JurusanEntity;
import com.example.akademik.payload.req.JurusanPayloadReq;
import com.example.akademik.payload.res.JurusanPayloadRes;
import com.example.akademik.repository.JurusanRepository;
import com.example.akademik.service.JurusanService;

@Service
public class JurusanServiceImpl implements JurusanService {

    @Autowired
    private JurusanRepository jurusanRepository;

    @Override
    public List<JurusanPayloadRes> getDataJurusan(JurusanPayloadReq payload) throws Exception {

        List<JurusanPayloadRes> result = new ArrayList<>();

        try {
            List<JurusanEntity> listJurusanEntity = jurusanRepository.findAll();

            for (JurusanEntity jurusanEntity : listJurusanEntity) {
                JurusanPayloadRes jurusanPayloadRes = new JurusanPayloadRes();
                jurusanPayloadRes.setIdJurusan(jurusanEntity.getIdJurusan());
                jurusanPayloadRes.setNamaJurusan(jurusanEntity.getNamaJurusan());
                jurusanPayloadRes.setDeskripsiJurusan(jurusanEntity.getDeskripsiJurusan());
                jurusanPayloadRes.setDaftarMatkul(jurusanEntity.getDaftarMatkul());
                result.add(jurusanPayloadRes);
            }

        } catch (Exception e) {
            throw new Exception("Terjadi error: " + e.getMessage());
        }

        return result;
    }

    @Override
    public void insertDataJurusan(JurusanPayloadReq payload) throws Exception {

        try {
            JurusanEntity newEntity = new JurusanEntity();
            newEntity.setNamaJurusan(payload.getNamaJurusan());
            newEntity.setDeskripsiJurusan(payload.getDeskripsiJurusan());
            newEntity.setDaftarMatkul(payload.getDaftarMatkul());
            jurusanRepository.save(newEntity);

        } catch (Exception e) {
            throw new Exception("Terjadi error: " + e.getMessage());
        }
    }

    @Override
    public void updateDataJurusan(JurusanPayloadReq payload) throws Exception {

        try {
            JurusanEntity oldEntity = jurusanRepository
                    .findById(payload.getIdJurusan())
                    .orElse(null);

            if (oldEntity == null) {
                throw new Exception("Data tidak ditemukan");
            }

            oldEntity.setNamaJurusan(payload.getNamaJurusan());
            oldEntity.setDeskripsiJurusan(payload.getDeskripsiJurusan());
            oldEntity.setDaftarMatkul(payload.getDaftarMatkul());

            jurusanRepository.save(oldEntity);

        } catch (Exception e) {
            throw new Exception("Terjadi error: " + e.getMessage());
        }
    }

    @Override
    public void deleteDataJurusan(JurusanPayloadReq payload) throws Exception {

        try {
            JurusanEntity oldEntity = jurusanRepository
                    .findById(payload.getIdJurusan())
                    .orElse(null);

            if (oldEntity == null) {
                throw new Exception("Data tidak ditemukan");
            }

            jurusanRepository.delete(oldEntity);

        } catch (Exception e) {
            throw new Exception("Terjadi error: " + e.getMessage());
        }
    }

    @Override
    public void deleteDataJurusanByQuery(String id) throws Exception {

        try {
            jurusanRepository.deleteById(Integer.valueOf(id));

        } catch (Exception e) {
            throw new Exception("Terjadi error: " + e.getMessage());
        }
    }
}