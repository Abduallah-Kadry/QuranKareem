package org.example.qurankareem.repository;


import org.example.qurankareem.entity.Surah;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface SurahRepository extends JpaRepository<Surah, Long> {
}
