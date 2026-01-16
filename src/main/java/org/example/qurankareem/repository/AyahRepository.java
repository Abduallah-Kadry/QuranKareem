package org.example.qurankareem.repository;

import org.example.qurankareem.entity.Ayah;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface AyahRepository extends JpaRepository<Ayah, Long> {
    Page<Ayah> findBySurahId(Integer surahId, Pageable pageable);
}