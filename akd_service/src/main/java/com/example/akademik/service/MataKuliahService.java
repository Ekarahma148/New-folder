package com.example.akademik.service;

import java.util.List;

import com.example.akademik.payload.req.MataKuliahPayloadReq;
import com.example.akademik.payload.res.MataKuliahPayloadRes;

public interface MataKuliahService {
public List<MataKuliahPayloadRes> getDataMataKuliah (MataKuliahPayloadReq payload) throws Exception;
public void insertDataMataKuliah(MataKuliahPayloadReq payload)throws Exception;
public void updateDataMataKuliah(MataKuliahPayloadReq payload)throws Exception;
public void deleteDataMataKuliah(MataKuliahPayloadReq payload)throws Exception;
}
