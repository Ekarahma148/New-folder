package com.example.akademik.service;

import java.util.List;

import com.example.akademik.payload.req.JurusanPayloadReq;
import com.example.akademik.payload.res.JurusanPayloadRes;

public interface JurusanService {
public List<JurusanPayloadRes>getDataJurusan(JurusanPayloadReq payload)throws Exception;
public void insertDataJurusan (JurusanPayloadReq payload)throws Exception;
public void updateDataJurusan (JurusanPayloadReq payload)throws Exception;
public void deleteDataJurusan (JurusanPayloadReq payload)throws Exception;
public void deleteDataJurusanByQuery (String id)throws Exception;
    
}
