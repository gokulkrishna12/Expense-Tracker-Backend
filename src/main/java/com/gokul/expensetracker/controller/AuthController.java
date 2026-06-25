package com.gokul.expensetracker.controller;

import com.gokul.expensetracker.dto.AuthResponse;
import com.gokul.expensetracker.dto.LoginRequest;
import com.gokul.expensetracker.dto.RegisterRequest;
import com.gokul.expensetracker.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public String register(
            @RequestBody RegisterRequest request
    ) {

        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(
            @RequestBody LoginRequest request
    ) {

        return authService.login(request);
    }
}