package com.example.finpulsebankingsystem.controller;

import com.example.finpulsebankingsystem.dto.LoginRequest;
import com.example.finpulsebankingsystem.dto.LoginResponse;
import com.example.finpulsebankingsystem.model.User;
import com.example.finpulsebankingsystem.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    private final AuthService service;

    // Constructor Injection
    public AuthController(AuthService service) {
        this.service = service;
    }

    // ✅ REGISTER API
    @PostMapping("/register")
    public String register(@RequestBody User user) {
        return service.register(user);
    }

    // ✅ LOGIN API
    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        return service.login(request);
    }
}
