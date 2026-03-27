package com.practice_pipeline.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/welcome")
public class WelcomeController {
    @GetMapping("/hello")
    public String getWelcomeMessage(){
        return "<h1>Hello I cam from local system to github to jenkins and Docker</h1>";
    }
}
