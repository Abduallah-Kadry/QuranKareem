package org.example.qurankareem.service;

import org.example.qurankareem.entity.Ayah;
import org.example.qurankareem.repository.AyahRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class AyahService {

    @Autowired
    AyahRepository ayahRepository;


    public Page<Ayah> getAllAyasBySurahId(Integer surahId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Ayah> ayahs = ayahRepository.findBySurahId(surahId, pageable);

        return ayahs;
    }


}
