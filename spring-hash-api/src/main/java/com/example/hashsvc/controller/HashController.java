package com.example.hashsvc.controller;

import com.example.hashsvc.service.HashService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.Body;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/hash")
public class HashController {

    private final HashService hashService;

    @Autowired
    public HashController(HashService hashService) {
        this.hashService = hashService;
    }

    @PostMapping
    public ResponseEntity<String> generateHash(@Body String input) {
        String hash = hashService.generateHash(input);
        return ResponseEntity.ok(hash);
    }
}