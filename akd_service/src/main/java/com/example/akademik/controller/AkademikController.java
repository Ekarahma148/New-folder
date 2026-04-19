package com.example.akademik.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.reactive.function.client.WebClient;

import com.example.akademik.payload.req.JurusanPayloadReq;
import com.example.akademik.payload.res.JurusanPayloadRes;
import com.example.akademik.payload.res.MahasiswaPayloadRes;
import com.example.akademik.service.JurusanService;
import com.example.akademik.service.MataKuliahService;

@Controller
@RequestMapping("/akademik")


public class AkademikController {
	@Autowired
    JurusanService jurusanService;
    @Autowired
    MataKuliahService mataKuliahService;
	private final WebClient webClient = WebClient.builder().baseUrl("http://localhost:8080").build();
	
	@GetMapping("/getMahasiswa")
	public ResponseEntity getMahasiswa(@RequestParam("nim") String nim) {
        try {
        	// Baris dibawah berfungsi untuk call API di mhs_service (lempar Parameter)
        	MahasiswaPayloadRes result = webClient.get()
        			.uri("/mahasiswa/getMahasiswaByParam?nim={nim}", nim)
        			.retrieve()
        			.bodyToMono(MahasiswaPayloadRes.class)
        			.block();

        	//Cara return alternatif, tanpa property tambahan
        	return new ResponseEntity(result, HttpStatus.OK);
        } catch (Exception e) {
        	System.out.println("Pesan error: " + e.getMessage());
        	System.out.println("Penyebab error: " + e.getCause());
        	if (e.getCause() != null && e.getCause().toString().contains("Connection refused")) {
        		return new ResponseEntity("Koneksi ke service gagal", HttpStatus.SERVICE_UNAVAILABLE);
        	}
            return new ResponseEntity("Gagal karena lain hal", HttpStatus.NOT_FOUND);
        }
    }
    @GetMapping("/getJurusan")
    public ResponseEntity getJurusan(@RequestBody JurusanPayloadReq payload) {
        try {
            List<JurusanPayloadRes> result = jurusanService.getDataJurusan(payload);
            return new ResponseEntity(result, HttpStatus.OK);
        } catch (Exception e) {
            
            return new ResponseEntity(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @PostMapping("/insertJurusan")
    public ResponseEntity insertJurusan(@RequestBody JurusanPayloadReq payload) {
        try {
            jurusanService.insertDataJurusan(payload);
            return new ResponseEntity("Data jurusan berhasil disimpan", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @PutMapping("/updateJurusan")
    public ResponseEntity updateJurusan(@RequestBody JurusanPayloadReq payload) {
        try {
            jurusanService.updateDataJurusan(payload);
            return new ResponseEntity("Data jurusan berhasil diupdate", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @DeleteMapping("/deleteJurusan")
    public ResponseEntity deleteJurusan(@RequestBody JurusanPayloadReq payload) {
        try {
            jurusanService.deleteDataJurusan(payload);
            return new ResponseEntity("Data jurusan berhasil dihapus", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @DeleteMapping("/deleteJurusanByQuery")
    public ResponseEntity deleteJurusanByQuery(@RequestParam("id") String id) {
        try {
            jurusanService.deleteDataJurusanByQuery(id);
            return new ResponseEntity("Data jurusan berhasil dihapus", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
