package com.example.finpulsebankingsystem.service;

import com.example.finpulsebankingsystem.dto.LoginRequest;
import com.example.finpulsebankingsystem.dto.LoginResponse;
import com.example.finpulsebankingsystem.model.User;
import com.example.finpulsebankingsystem.repository.UserRepository;
import com.example.finpulsebankingsystem.security.JwtUtil;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository repo;
    private final JwtUtil jwtUtil;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    // Constructor Injection
    public AuthService(UserRepository repo, JwtUtil jwtUtil) {
        this.repo = repo;
        this.jwtUtil = jwtUtil;
    }

    // ✅ REGISTER USER
    public String register(User user) {

        // Encrypt password before saving
        user.setPassword(encoder.encode(user.getPassword()));

        // Default role assigned
        user.setRole("CUSTOMER");

        // Save user in DB
        repo.saveUser(user);

        return "User Registered Successfully!";
    }

    // ✅ LOGIN USER + GENERATE JWT TOKEN
    public LoginResponse login(LoginRequest request) {

        // Fetch user from DB
        User dbUser = repo.findByUsername(request.getUsername());

        // Validate password
        if (!encoder.matches(request.getPassword(), dbUser.getPassword())) {
            throw new RuntimeException("Invalid Username or Password!");
        }

        // Generate JWT Token
        String token = jwtUtil.generateToken(dbUser.getUsername());

        // Return token + role
        return new LoginResponse(token, dbUser.getRole());
    }
}
