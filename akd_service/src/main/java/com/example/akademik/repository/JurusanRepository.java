package com.example.akademik.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.akademik.entity.JurusanEntity;

import jakarta.transaction.Transactional;

@Repository
public interface JurusanRepository extends JpaRepository<JurusanEntity, Integer> {
    @Query(value = "select * from tbl_jurusan where id_jurusan = ?1", nativeQuery = true)
    JurusanEntity getJurusanById(Integer idJurusan);

    @Transactional
    @Modifying
    @Query(value = "delete from tbl_jurusan where id_jurusan = ?1", nativeQuery = true)
    void deleteJurusanById(Integer idJurusan);
}
