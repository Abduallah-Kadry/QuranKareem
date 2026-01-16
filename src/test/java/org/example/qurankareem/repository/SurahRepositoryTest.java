package org.example.qurankareem.repository;

import jakarta.persistence.EntityManager;
import org.example.qurankareem.entity.Surah;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;


@DataJpaTest
@ActiveProfiles("test")
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)  // ← Add this!
class SurahRepositoryTest {

    @Autowired
    SurahRepository surahRepository;

    Surah savedSurah;

    @Autowired
    EntityManager entityManager;

    @BeforeEach
    void setUp() {
        Surah mockSurahObject = new Surah(1, "الفاتحة", "Al_fatihah", "The Opener", "Mecca");
        savedSurah = surahRepository.save(mockSurahObject);
    }

    @AfterEach
    void tearDown() {
        surahRepository.deleteAllInBatch();
        // reset auto increment
        entityManager.createNativeQuery("ALTER TABLE surahs AUTO_INCREMENT = 1").executeUpdate();
    }

    @Test
    void getSurah() {

        Optional<Surah> byId = surahRepository.findById(1L);
        surahRepository.findAll();
        assertTrue(byId.isPresent());
        assertEquals(savedSurah.getId(), byId.get().getId());
        assertEquals(savedSurah.getNameAr(), byId.get().getNameAr());
    }


    @Test
    void whenSaveSurah_thenSurahIsSaved() {
        // Given
        Surah surah = new Surah(1, "البقرة", "Al-Baqarah", "The Cow", "Meccan");

        // When
        Surah savedSurah = surahRepository.save(surah);

        // Then
        assertNotNull(savedSurah.getId());
        assertEquals("Al-Baqarah", savedSurah.getNameEn());
        assertEquals(2, surahRepository.count());
    }

}