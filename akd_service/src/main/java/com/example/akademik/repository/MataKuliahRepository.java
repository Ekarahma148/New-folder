package com.example.akademik.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.akademik.entity.MataKuliahEntity;

import jakarta.transaction.Transactional;

@Repository
public interface MataKuliahRepository extends JpaRepository<MataKuliahEntity, Integer> {
    @Query(value = "select * from tbl_mata_kuliah where id_mata_kuliah = ?1", nativeQuery = true)
    MataKuliahEntity getMataKuliahById(Integer idMataKuliah);

    @Transactional
    @Modifying
    @Query(value = "delete from tbl_mata_kuliah where id_mata_kuliah = ?1", nativeQuery = true)
    void deleteMataKuliahById(Integer idMataKuliah);
    
}
