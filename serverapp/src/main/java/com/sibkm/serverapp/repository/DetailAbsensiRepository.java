package com.sibkm.serverapp.repository;

import com.sibkm.serverapp.entity.DetailAbsensi;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DetailAbsensiRepository extends JpaRepository<DetailAbsensi, Long> {
    // List<DetailAbsensi> findByUserId(Long id_user); // Metode untuk mengambil
    // DetailAbsensi berdasarkan id_user
}
