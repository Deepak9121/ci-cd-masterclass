package com.substring.learning.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/welcome")
public class WelcomeController {

    @GetMapping("project")
    public ResponseEntity<String> welcome(){
        return ResponseEntity.ok("Welcome to the project");
    }

    @GetMapping("/deepak")
    public String result(){
        return "Deepak is good boy";
    }
}
