package org.example.qurankareem.repository;

import org.example.qurankareem.entity.Ayah;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;


import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@ActiveProfiles("test")
class AyahRepositoryTest {

    @Autowired
    private AyahRepository ayahRepository;

    @Autowired
    private TestEntityManager entityManager;

    private Ayah savedAyah;

    @BeforeEach
    void setUp() {
        // Create and save a test Ayah
        Ayah ayah = new Ayah();
        ayah.setNumber(1);
        ayah.setText("بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ");
        ayah.setNumberInSurah(1);
        ayah.setPage(1);
        ayah.setSurahId(1);
        ayah.setJuzId(1);
        ayah.setHizbId(1);
        ayah.setSajda(false);
        savedAyah = ayahRepository.save(ayah);

    }

    @AfterEach
    void tearDown() {
        ayahRepository.deleteAllInBatch();
    }

    @Test
    @DisplayName("Test save Ayah - Success")
    void whenSaveAyah_thenReturnSavedAyah() {
        // Given
        Ayah newAyah = new Ayah();
        newAyah.setNumber(2);
        newAyah.setText("الْحَمْدُ لِلَّهِ رَبِّ الْعَالَمِينَ");
        newAyah.setNumberInSurah(2);
        newAyah.setPage(1);
        newAyah.setSurahId(1);
        newAyah.setJuzId(1);
        newAyah.setHizbId(1);
        newAyah.setSajda(false);

        // When
        Ayah result = ayahRepository.save(newAyah);

        // Then
        assertNotNull(result.getId());
        assertEquals(newAyah.getText(), result.getText());
        assertEquals(newAyah.getSurahId(), result.getSurahId());
    }

    @Test
    @DisplayName("Test find Ayah by ID - Success")
    void whenFindById_thenReturnAyah() {
        // When
        Optional<Ayah> foundAyah = ayahRepository.findById(savedAyah.getId());

        // Then
        assertTrue(foundAyah.isPresent());
        assertEquals(savedAyah.getId(), foundAyah.get().getId());
        assertEquals(savedAyah.getText(), foundAyah.get().getText());
    }

    @Test
    @DisplayName("Test find all Ayahs - Success")
    void whenFindAll_thenReturnAyahList() {
        // When
        List<Ayah> ayahs = ayahRepository.findAll();
        // Then
        assertFalse(ayahs.isEmpty());
        assertEquals(1, ayahs.size());
    }

    @Test
    @DisplayName("Test update Ayah - Success")
    void whenUpdateAyah_thenReturnUpdatedAyah() {
        // Given
        String updatedText = "Updated Ayah Text";
        savedAyah.setText(updatedText);

        // When
        Ayah updatedAyah = ayahRepository.save(savedAyah);

        // Then
        assertNotNull(updatedAyah);
        assertEquals(updatedText, updatedAyah.getText());
        assertEquals(savedAyah.getId(), updatedAyah.getId());
    }

    @Test
    @DisplayName("Test delete Ayah - Success")
    void whenDeleteAyah_thenRemoveAyah() {
        // When
        ayahRepository.deleteById(savedAyah.getId());

        // Then
        Optional<Ayah> deletedAyah = ayahRepository.findById(savedAyah.getId());
        assertFalse(deletedAyah.isPresent());
    }

    @Test
    @DisplayName("Test find Ayahs by Surah ID - Success")
    void whenFindBySurahId_thenReturnAyahs() {
        // Given
        Pageable pageable = PageRequest.of(0, 10);

        // When
        Page<Ayah> ayahs = ayahRepository.findBySurahId(1, pageable);

        // Then
        assertFalse(ayahs.isEmpty());
        assertEquals(1, ayahs.getTotalElements());
        assertEquals(1, ayahs.getContent().get(0).getSurahId());
    }

    @Test
    @DisplayName("Test find non-existent Ayah - Not Found")
    void whenFindByInvalidId_thenReturnEmpty() {
        // When
        Optional<Ayah> foundAyah = ayahRepository.findById(9999L);

        // Then
        assertFalse(foundAyah.isPresent());
    }


}