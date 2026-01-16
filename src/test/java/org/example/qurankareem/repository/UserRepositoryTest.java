package org.example.qurankareem.repository;

import org.example.qurankareem.entity.Surah;
import org.example.qurankareem.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.junit.jupiter.api.Assertions.*;


@DataJpaTest
class UserRepositoryTest {

    @Autowired
    UserRepository userRepository;

    @Test
    void newTest() {

        userRepository.save(new User());

        System.out.println(userRepository.findAll());

    }
}