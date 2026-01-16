package org.example.qurankareem.controller;


import org.example.qurankareem.service.AyahService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("${app.paths.api-base}")
@RestController
public class MainController {

    @Autowired
    AyahService ayahService;

    @GetMapping("/")
    public String helloApi() {

        return "Hello Api";
    }

}
