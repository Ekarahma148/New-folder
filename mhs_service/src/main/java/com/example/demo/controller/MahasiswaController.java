package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.reactive.function.client.WebClient;

import com.example.demo.payload.req.MahasiswaPayloadReq;
import com.example.demo.payload.res.MahasiswaPayloadRes;
import com.example.demo.service.MahasiswaService;
import com.example.demo.utility.Message;

@Controller
@RequestMapping("/mahasiswa")
public class MahasiswaController {
	
	@Autowired
	MahasiswaService mahasiswaService;
	
	@GetMapping("/getMahasiswa")
    public ResponseEntity getMahasiswa(@RequestBody MahasiswaPayloadReq payload) {
        try {
        	MahasiswaPayloadRes result = mahasiswaService.getDataMahasiswa(payload);

        	return new Message().getData("Success", result, 200);
        	//Cara return alternatif, tanpa property tambahan
        	//return new ResponseEntity(result, HttpStatus.OK);
        } catch (Exception e) {
        	System.out.println("Terjadi error: " + e.getMessage());
            return new Message().error("Terjadi error: " + e.getMessage(), 500);
        }
    }
	
	@GetMapping("/getMahasiswaByParam")
    public ResponseEntity getMahasiswaByParam(@RequestParam("nim") String nim) {
        try {
        	MahasiswaPayloadReq payload = new MahasiswaPayloadReq();
        	payload.setNimReq(nim);
        	MahasiswaPayloadRes result = mahasiswaService.getDataMahasiswa(payload);

        	return new ResponseEntity(result, HttpStatus.OK);
//        	return new Message().getData("Success", result, 200);
        } catch (Exception e) {
        	System.out.println("Terjadi error: " + e.getMessage());
            return new Message().error("Terjadi error: " + e.getMessage(), 500);
        }
    }
}
