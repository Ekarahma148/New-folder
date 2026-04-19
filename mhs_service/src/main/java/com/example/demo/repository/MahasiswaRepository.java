package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.MahasiswaEntity;

import jakarta.transaction.Transactional;

@Repository
public interface MahasiswaRepository extends JpaRepository<MahasiswaEntity, String> {
 @Query(value = "SELECT * FROM tbl_mahasiswa WHERE nim = ?1", nativeQuery = true)   
 MahasiswaEntity getMahasiswaByNim(String nim);

 @Transactional
    @Modifying
    @Query(value = "DELETE FROM tbl_mahasiswa WHERE nim = ?1", nativeQuery = true)
    void deleteMahasiswaByNim(String nim);
}
