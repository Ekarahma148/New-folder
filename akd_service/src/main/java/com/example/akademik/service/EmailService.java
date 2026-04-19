package com.example.akademik.service;

import com.example.akademik.payload.req.EmailPayloadReq;

public interface EmailService {
public void sendEmail(EmailPayloadReq payload)throws Exception;
public void schedulerEmail();
}