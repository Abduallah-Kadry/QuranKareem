package org.example.qurankareem;

import org.example.qurankareem.entity.Surah;
import org.example.qurankareem.repository.SurahRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.core.env.Environment;

@SpringBootApplication
public class QuranKareemApplication {

    public static void main(String[] args) {
        SpringApplication.run(QuranKareemApplication.class, args);
    }


}
