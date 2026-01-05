package org.example.qurankareem.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("${app.paths.api-base}")
@RestController
public class MainController {

    @GetMapping("/")
    public String helloApi() {
        return "Hello Api";
    }

}
