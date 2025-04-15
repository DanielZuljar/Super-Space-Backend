package com.superspace.super_space_api.controller;

import com.superspace.super_space_api.dto.ProfileDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody ProfileDTO profileDTO) {
        return ResponseEntity.ok().body(profileDTO.toString());
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody ProfileDTO profileDTO) {
        return ResponseEntity.ok().body(profileDTO.toString());
    }
}
